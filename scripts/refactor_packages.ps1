$ErrorActionPreference = 'Stop'

$root = Join-Path $PSScriptRoot '..'
$srcPath = Join-Path $root 'app/src/main/java'

$files = Get-ChildItem -Recurse -Path $srcPath -Filter *.java
foreach ($f in $files) {
    $p = $f.FullName
    $c = Get-Content -LiteralPath $p -Raw

    $c = $c -replace '(^|\s)package\s+com\.kalyan786\.', '${1}package com.kolkataffplayResultAp.'
    $c = $c -replace 'import\s+com\.kalyan786\.', 'import com.kolkataffplayResultAp.'
    $c = $c -replace 'import\s+static\s+com\.kalyan786\.', 'import static com.kolkataffplayResultAp.'
    $c = $c -replace 'new\s+com\.kalyan786\.', 'new com.kolkataffplayResultAp.'
    $c = $c -replace 'com\.kalyan786\.R', 'com.kolkataffplayResultAp.R'

    Set-Content -LiteralPath $p -Value $c -Encoding UTF8
}

Write-Host "Refactor complete."


