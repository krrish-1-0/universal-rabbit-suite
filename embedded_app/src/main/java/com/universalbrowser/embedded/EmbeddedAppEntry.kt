package com.universalbrowser.embedded

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

private data class QuickNote(
    val id: String,
    val text: String
)

private class QuickNotesStore(context: Context) {
    private val prefs = context.getSharedPreferences("embedded_app_notes", Context.MODE_PRIVATE)

    fun loadNotes(): List<QuickNote> {
        val raw = prefs.getString("notes", null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(QuickNote(obj.getString("id"), obj.getString("text")))
                }
            }
        }.getOrDefault(emptyList())
    }

    fun addNote(text: String): List<QuickNote> {
        val updated = listOf(QuickNote(UUID.randomUUID().toString(), text)) + loadNotes()
        save(updated)
        return updated
    }

    fun restoreNote(note: QuickNote): List<QuickNote> {
        val updated = listOf(note) + loadNotes().filterNot { it.id == note.id }
        save(updated)
        return updated
    }

    fun updateNote(id: String, newText: String): List<QuickNote> {
        val updated = loadNotes().map { if (it.id == id) it.copy(text = newText) else it }
        save(updated)
        return updated
    }

    fun deleteNote(id: String): List<QuickNote> {
        val updated = loadNotes().filterNot { it.id == id }
        save(updated)
        return updated
    }

    private fun save(notes: List<QuickNote>) {
        val arr = JSONArray()
        notes.forEach { note ->
            arr.put(JSONObject().put("id", note.id).put("text", note.text))
        }
        prefs.edit().putString("notes", arr.toString()).apply()
    }
}

private fun looksLikeWebUrl(text: String): Boolean {
    val t = text.trim()
    return t.startsWith("http://", ignoreCase = true) ||
        t.startsWith("https://", ignoreCase = true) ||
        (!t.contains(" ") && t.contains(".") && t.length > 4)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmbeddedAppRoot(
    onExitToBrowser: () -> Unit,
    onOpenUrlInBrowser: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val store = remember { QuickNotesStore(context) }
    val snackbarHostState = remember { SnackbarHostState() }
    var notes by remember { mutableStateOf(store.loadNotes()) }
    var draftText by remember { mutableStateOf("") }
    var editingNote by remember { mutableStateOf<QuickNote?>(null) }
    var editDraft by remember { mutableStateOf("") }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Quick Notes") },
                navigationIcon = {
                    IconButton(onClick = onExitToBrowser) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Keep quick links and snippets here. Notes stay on this device.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = draftText,
                    onValueChange = { draftText = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("New note or link") },
                    singleLine = true
                )
                IconButton(
                    onClick = {
                        val text = draftText.trim()
                        if (text.isNotEmpty()) {
                            notes = store.addNote(text)
                            draftText = ""
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Save note"
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            if (notes.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.NoteAlt,
                            contentDescription = null,
                            modifier = Modifier.size(44.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "No notes yet",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Add a note or paste a URL above to save it locally.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(notes, key = { it.id }) { note ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = note.text,
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium
                                )
                                if (looksLikeWebUrl(note.text)) {
                                    IconButton(onClick = { onOpenUrlInBrowser(note.text) }) {
                                        Icon(
                                            imageVector = Icons.Default.OpenInBrowser,
                                            contentDescription = "Open link in browser"
                                        )
                                    }
                                }
                                IconButton(
                                    onClick = {
                                        editingNote = note
                                        editDraft = note.text
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = "Edit note"
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        val deleted = note
                                        notes = store.deleteNote(deleted.id)
                                        scope.launch {
                                            val res = snackbarHostState.showSnackbar(
                                                message = "Note deleted",
                                                actionLabel = "Undo",
                                                duration = SnackbarDuration.Short
                                            )
                                            if (res == SnackbarResult.ActionPerformed) {
                                                notes = store.restoreNote(deleted)
                                            }
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Delete note"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    editingNote?.let { target ->
        AlertDialog(
            onDismissRequest = { editingNote = null },
            title = { Text("Edit note") },
            text = {
                OutlinedTextField(
                    value = editDraft,
                    onValueChange = { editDraft = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Note") }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val trimmed = editDraft.trim()
                        if (trimmed.isNotEmpty()) {
                            notes = store.updateNote(target.id, trimmed)
                        }
                        editingNote = null
                    }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingNote = null }) { Text("Cancel") }
            }
        )
    }
}
