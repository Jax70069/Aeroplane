@echo off
REM Do not use: javac ShoppingCart.java && java ShoppingCart
REM ShoppingCart needs Product + CartItem on the classpath, and has no main().
REM This script jumps to the project root and runs the cart CLI demo.

setlocal
cd /d "%~dp0..\..\..\..\..\..\.."
if not exist "run-cart-demo.ps1" (
  echo ERROR: Could not find project root from this script.
  echo Current dir: %CD%
  exit /b 1
)
powershell -NoProfile -ExecutionPolicy Bypass -File "%CD%\run-cart-demo.ps1"
endlocal
