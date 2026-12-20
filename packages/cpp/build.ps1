# Builds and runs the header-only C++ binding and SDK tests against the
# osb-native cdylib. Locates MSVC with vswhere (Windows) or falls back to a
# system C++ compiler.
$ErrorActionPreference = "Stop"
# MSVC's compiler starts vctip.exe (its telemetry), which lingers after the
# build: stop the ones this run started, on success or failure.
$started = Get-Date
function Stop-BuildTelemetry {
    Get-Process vctip -ErrorAction SilentlyContinue |
        Where-Object { $_.StartTime -ge $started } |
        Stop-Process -Force -ErrorAction SilentlyContinue
}
trap { Stop-BuildTelemetry; break }
$root = (Resolve-Path (Join-Path $PSScriptRoot "..\..")).Path
$out = Join-Path $PSScriptRoot "test\build"
New-Item -ItemType Directory -Force $out | Out-Null

$dll = Join-Path $root "target\release\osb_native.dll"
if (-not (Test-Path $dll)) {
    Push-Location $root
    try { cargo build -p osb-native --release } finally { Pop-Location }
}

$isWindows = $IsWindows -or $env:OS -eq "Windows_NT"
if ($isWindows) {
    $vswhere = "${env:ProgramFiles(x86)}\Microsoft Visual Studio\Installer\vswhere.exe"
    $vs = & $vswhere -latest -products * -requires Microsoft.VisualStudio.Component.VC.Tools.x86.x64 -property installationPath
    if (-not $vs) { throw "MSVC (VC.Tools.x86.x64) not found via vswhere" }
    $devcmd = Join-Path $vs "Common7\Tools\VsDevCmd.bat"
    # No vctip.exe telemetry process outlives the build.
    $env:VSCMD_SKIP_SENDTELEMETRY = "1"
    # VsDevCmd.bat runs vswhere from PATH and warns when it is not there.
    $env:PATH = "$(Split-Path $vswhere);$env:PATH"
}

foreach ($name in @("main", "sdk", "osb_client")) {
    $source = Join-Path $PSScriptRoot "test\$name.cpp"
    $exe = Join-Path $out "osbtk_cpp_$name.exe"
    if ($isWindows) {
        $command = "call `"$devcmd`" -arch=x64 -no_logo >nul && cl /nologo /std:c++17 /EHsc /I `"$PSScriptRoot`" `"$source`" /Fe:`"$exe`""
        cmd /c $command
    } else {
        c++ -std=c++17 -I "$PSScriptRoot" "$source" -o "$exe"
    }
    if ($LASTEXITCODE -ne 0) {
        throw "C++ test '$name' failed to compile with exit code $LASTEXITCODE"
    }
    Push-Location $root
    try {
        & $exe
        if ($LASTEXITCODE -ne 0) {
            throw "C++ test '$name' failed with exit code $LASTEXITCODE"
        }
    } finally { Pop-Location }
}

Stop-BuildTelemetry
