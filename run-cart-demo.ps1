# Compile model classes + ShoppingCartCli and run it (plain javac/java, no Maven).
# Requires JDK on PATH (javac / java).
#
#   powershell -ExecutionPolicy Bypass -File .\run-cart-demo.ps1

$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot

$model = Join-Path $PSScriptRoot "src\main\java\com\example\ecommerce\model"
$sources = @(
    (Join-Path $model "Product.java"),
    (Join-Path $model "CartItem.java"),
    (Join-Path $model "ShoppingCart.java"),
    (Join-Path $PSScriptRoot "src\main\java\com\example\ecommerce\demo\ShoppingCartCli.java")
)

foreach ($f in $sources) {
    if (-not (Test-Path $f)) { throw "Missing source: $f" }
}

$out = Join-Path $PSScriptRoot "target\cart-demo-classes"
New-Item -ItemType Directory -Force -Path $out | Out-Null

Write-Host "Compiling..." -ForegroundColor Cyan
& javac -encoding UTF-8 -d $out $sources
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Write-Host "Running com.example.ecommerce.demo.ShoppingCartCli ..." -ForegroundColor Cyan
& java -cp $out com.example.ecommerce.demo.ShoppingCartCli
