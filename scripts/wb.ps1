# Uso no PowerShell 7. Requer JDK 21. A mudança de ambiente se limita ao processo.
$ErrorActionPreference = 'Stop'
$oldOpts = $env:JAVA_TOOL_OPTIONS
$oldCache = $env:GRADLE_USER_HOME
Push-Location (Split-Path -Parent $PSScriptRoot)
try {
    if (-not $env:JAVA_HOME -or -not (Test-Path -LiteralPath "$env:JAVA_HOME\bin\javac.exe")) {
        throw 'Defina JAVA_HOME para a pasta de um JDK 21 completo.'
    }
    $env:JAVA_TOOL_OPTIONS = "$oldOpts -Djdk.net.unixdomain.tmpdir=.".Trim()
    if (-not $env:GRADLE_USER_HOME) { $env:GRADLE_USER_HOME = Join-Path (Get-Location) '.gradle-home' }
    & .\gradlew.bat --console=plain @args
    $rc = $LASTEXITCODE
} finally {
    $env:JAVA_TOOL_OPTIONS = $oldOpts
    $env:GRADLE_USER_HOME = $oldCache
    Pop-Location
}
exit $rc
