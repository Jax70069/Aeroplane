# Double-click or run: powershell -ExecutionPolicy Bypass -File create-zip.ps1
# Creates: ..\ecommerce-java-mvc.zip (next to this folder), excluding target\ and .git\

$ErrorActionPreference = "Stop"

$projRoot = "C:\Users\DELL\.cursor\projects\empty-window\ecommerce-java-mvc"
$zipOut   = "C:\Users\DELL\.cursor\projects\empty-window\ecommerce-java-mvc.zip"
$parent   = Split-Path -Parent $projRoot
$folder   = Split-Path -Leaf $projRoot

if (-not (Test-Path $projRoot)) {
    throw "Project folder not found: $projRoot"
}

if (Test-Path $zipOut) {
    Remove-Item -LiteralPath $zipOut -Force
}

Push-Location $parent
try {
    & tar -a -c -f $zipOut --exclude=target --exclude=.git $folder
    if ($LASTEXITCODE -ne 0) {
        throw "tar exited with code $LASTEXITCODE"
    }
} finally {
    Pop-Location
}

$i = Get-Item -LiteralPath $zipOut
Write-Host ("Created: {0}" -f $i.FullName)
Write-Host ("Size: {0} bytes" -f $i.Length)
