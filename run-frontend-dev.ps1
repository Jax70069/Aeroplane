# Hot-reload UI: backend must be on http://localhost:8080 (run run-dev.ps1 in another terminal).
Set-Location $PSScriptRoot\frontend
if (-not (Get-Command npm -ErrorAction SilentlyContinue)) {
    Write-Error "npm not found. Install Node.js LTS from https://nodejs.org/"
    exit 1
}
npm install
npm run dev
