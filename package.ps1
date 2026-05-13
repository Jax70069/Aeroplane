# Build WAR (target\ecommerce.war). Works without Maven on PATH.
#   powershell -ExecutionPolicy Bypass -File package.ps1

$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot

. "$PSScriptRoot\ensure-maven.ps1"

mvn -DskipTests package
Write-Host "Output: $(Join-Path $PSScriptRoot 'target\ecommerce.war')" -ForegroundColor Green
