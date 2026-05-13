@echo off
REM ShoppingCartCli imports com.example.ecommerce.model.* — compile ALL sources together.
REM From project root, use: run-cart-demo.ps1
REM Or double-click this file from anywhere.

setlocal
cd /d "%~dp0..\..\..\..\..\..\.."
if not exist "run-cart-demo.ps1" (
  echo ERROR: Could not find project root. Current: %CD%
  exit /b 1
)
powershell -NoProfile -ExecutionPolicy Bypass -File "%CD%\run-cart-demo.ps1"
endlocal
