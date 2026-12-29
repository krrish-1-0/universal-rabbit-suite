param(
    [Parameter(Mandatory = $true)][int]$VersionCode,
    [Parameter(Mandatory = $true)][string]$VersionName,
    [string]$Notes = "Bug fixes and improvements",
    [string]$ApkPath = "app\build\outputs\apk\debug\app-arm64-v8a-debug.apk",
    [string]$Abi = "arm64-v8a",
    [switch]$ForceUpdate
)

$ErrorActionPreference = "Stop"
$Repo = "krrish-1-0/universal-rabbit-suite"
$Tag = "v$VersionName"
$AssetName = "UniversalRabbitSuite-$Tag-$Abi-debug.apk"

if (-not (Test-Path $ApkPath)) {
    throw "APK not found at $ApkPath. Run .\build_apk.bat or 'gradle assembleDebug' first."
}

$FileInfo = Get-Item -Path $ApkPath
$Sha256 = (Get-FileHash -Path $ApkPath -Algorithm SHA256).Hash.ToLowerInvariant()
$ExpectedBytes = [int64]$FileInfo.Length

$TempApk = Join-Path $env:TEMP $AssetName
Copy-Item -Path $ApkPath -Destination $TempApk -Force

Write-Host "Uploading $AssetName ($ExpectedBytes bytes, SHA-256: $Sha256) to GitHub Release $Tag..."
gh release create $Tag "$TempApk" --repo $Repo --title "Universal Rabbit Suite $Tag" --notes "$Notes"

$ApkUrl = "https://github.com/$Repo/releases/download/$Tag/$AssetName"
$VersionJson = [ordered]@{
    latest_version = $VersionCode
    version_name   = $VersionName
    apk_url        = $ApkUrl
    sha256         = $Sha256
    expected_bytes = $ExpectedBytes
    apk_urls       = [ordered]@{ $Abi = $ApkUrl }
    apk_sha256     = [ordered]@{ $Abi = $Sha256 }
    apk_sizes      = [ordered]@{ $Abi = $ExpectedBytes }
    release_notes  = $Notes
    force_update   = [bool]$ForceUpdate
} | ConvertTo-Json -Depth 4

# Write UTF-8 WITHOUT BOM so Android org.json.JSONObject parses it cleanly
$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText((Join-Path (Get-Location) "version.json"), $VersionJson, $utf8NoBom)

Write-Host "Updated version.json (UTF-8 no BOM):"
Get-Content "version.json"

git add version.json
git commit -m "chore: update version.json to $Tag (build $VersionCode)"
git push origin main

Remove-Item -Path $TempApk -Force -ErrorAction SilentlyContinue
Write-Host "Done! Published $Tag (build $VersionCode) with SHA-256 verification metadata."
