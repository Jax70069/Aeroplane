# Fix broken esbuild / incomplete node_modules (ERR_MODULE_NOT_FOUND on esbuild/lib/main.js).
# Run from this folder: powershell -ExecutionPolicy Bypass -File .\clean-install.ps1

$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot

$ignoreScripts = npm config get ignore-scripts 2>$null
if ($ignoreScripts -eq "true") {
    Write-Warning "Global npm ignore-scripts=true skips esbuild postinstall. This repo uses frontend/.npmrc with ignore-scripts=false — run npm from the frontend folder."
}

Write-Host "Removing node_modules and package-lock.json..." -ForegroundColor Cyan
if (Test-Path node_modules) { Remove-Item -Recurse -Force node_modules }
if (Test-Path package-lock.json) { Remove-Item -Force package-lock.json }

Write-Host "npm install..." -ForegroundColor Cyan
npm install
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

$mainJs = Join-Path $PSScriptRoot "node_modules\esbuild\lib\main.js"
if (-not (Test-Path $mainJs)) {
    Write-Host "esbuild still missing; running npm rebuild esbuild..." -ForegroundColor Yellow
    npm rebuild esbuild
}

Write-Host "npm run build..." -ForegroundColor Cyan
npm run build
exit $LASTEXITCODE
