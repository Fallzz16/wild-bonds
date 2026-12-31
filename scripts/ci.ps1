$ErrorActionPreference = 'Stop'
Push-Location (Split-Path -Parent $PSScriptRoot)
try {
    & "$PSScriptRoot\wb.ps1" clean build
    if ($LASTEXITCODE -ne 0) { throw 'Falha no build ou nos testes' }
    python scripts\verify.py
    if ($LASTEXITCODE -ne 0) { throw 'Falha ao conferir artefatos' }
} finally {
    Pop-Location
}
