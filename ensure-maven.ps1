# Dot-source this script so PATH updates apply to your session:
#   . .\ensure-maven.ps1
#
# Order: use project-local Maven in .tools if present; else use mvn on PATH; else download Maven.

$ErrorActionPreference = "Stop"
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12

$version = "3.9.9"
$destRoot = Join-Path $PSScriptRoot ".tools"
$mavenHome = Join-Path $destRoot "apache-maven-$version"
$mvnCmd = Join-Path $mavenHome "bin\mvn.cmd"
$mavenBin = Join-Path $mavenHome "bin"

function Prepend-MavenBin {
    param([string]$Bin)
    if ($Bin -and (Test-Path (Join-Path $Bin "mvn.cmd"))) {
        $env:PATH = "$Bin;$env:PATH"
    }
}

if (Test-Path $mvnCmd) {
    Prepend-MavenBin $mavenBin
    return
}

if (Get-Command mvn -ErrorAction SilentlyContinue) {
    return
}

New-Item -ItemType Directory -Path $destRoot -Force | Out-Null
$zipUrl = "https://archive.apache.org/dist/maven/maven-3/$version/binaries/apache-maven-$version-bin.zip"
$zipFile = Join-Path $destRoot "apache-maven-$version-bin.zip"

Write-Host "Maven not found. Downloading Apache Maven $version to .tools (one-time)..." -ForegroundColor Yellow
try {
    Invoke-WebRequest -Uri $zipUrl -OutFile $zipFile -UseBasicParsing
} catch {
    throw "Download failed ($zipUrl). Install Maven manually or check your network: $($_.Exception.Message)"
}

Expand-Archive -LiteralPath $zipFile -DestinationPath $destRoot -Force
Remove-Item -LiteralPath $zipFile -Force

if (-not (Test-Path $mvnCmd)) {
    throw "Maven install incomplete; expected: $mvnCmd"
}

Prepend-MavenBin $mavenBin
Write-Host "Maven ready: $mvnCmd" -ForegroundColor Green
