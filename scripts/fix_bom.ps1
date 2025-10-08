$ErrorActionPreference = 'Stop'

$root = Join-Path $PSScriptRoot '..'
$srcPath = Join-Path $root 'app/src/main/java'

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)

$files = Get-ChildItem -Recurse -Path $srcPath -Filter *.java
foreach ($f in $files) {
    $p = $f.FullName
    $bytes = [System.IO.File]::ReadAllBytes($p)
    # Strip UTF-8 BOM if present
    if ($bytes.Length -ge 3 -and $bytes[0] -eq 0xEF -and $bytes[1] -eq 0xBB -and $bytes[2] -eq 0xBF) {
        $bytes = $bytes[3..($bytes.Length-1)]
    }
    $text = [System.Text.Encoding]::UTF8.GetString($bytes)
    # Also remove any stray U+FEFF characters inside the text
    $text = $text -replace "`uFEFF", ''
    [System.IO.File]::WriteAllText($p, $text, $utf8NoBom)
}

Write-Host "BOM removal complete."


