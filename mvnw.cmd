@echo off
setlocal

set MVN_VERSION=3.9.9
set BASE_DIR=%~dp0
set DIST_DIR=%BASE_DIR%.mvn\wrapper\dists
set MVN_HOME=%DIST_DIR%\apache-maven-%MVN_VERSION%
set MVN_BIN=%MVN_HOME%\bin\mvn.cmd
set ARCHIVE=%DIST_DIR%\apache-maven-%MVN_VERSION%-bin.zip
set URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MVN_VERSION%/apache-maven-%MVN_VERSION%-bin.zip

if not exist "%MVN_BIN%" (
  if not exist "%DIST_DIR%" mkdir "%DIST_DIR%"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "Invoke-WebRequest -Uri '%URL%' -OutFile '%ARCHIVE%'; Expand-Archive -Path '%ARCHIVE%' -DestinationPath '%DIST_DIR%' -Force; Remove-Item '%ARCHIVE%'"
  if errorlevel 1 exit /b %errorlevel%
)

call "%MVN_BIN%" %*
if errorlevel 1 exit /b %errorlevel%
endlocal
