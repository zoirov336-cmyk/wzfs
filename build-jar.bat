@echo off
echo WZF_VISUAL 1.21.4 Fabric JAR yaratilmoqda...
where gradle >nul 2>nul
if %errorlevel% neq 0 (
  echo Gradle topilmadi! Java 21 + Gradle 8.11 o'rnating yoki GitHub Actions orqali 1 klikda .jar yig'ing.
  pause
  exit /b 1
)
call gradle build
echo Tayyor! build\libs\WZF_VISUAL-1.0.0.jar faylini .minecraft\mods papkasiga nusxalang.
pause
