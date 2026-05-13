# Run Jetty (builds React into src/main/webapp during generate-resources).
# Requires network on first run (Node + npm). Skip frontend: mvn jetty:run -Dskip.npm=true
Set-Location $PSScriptRoot

. "$PSScriptRoot\ensure-maven.ps1"

Write-Host "Starting Jetty at http://localhost:8080/ (Ctrl+C to stop)" -ForegroundColor Cyan
mvn jetty:run
