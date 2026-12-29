# Compiles and runs C++ SDK examples against the header-only bindings in
# packages/cpp and the osb-native shared library in target/<profile>.
#
# Usage (from the repository root):
#   .\examples\cpp\build.ps1 storyboard/simple_storyboard
#   .\examples\cpp\build.ps1 -All
#   .\examples\cpp\build.ps1 libraries/core -NoRun
#   .\examples\cpp\build.ps1 -List
#   .\examples\cpp\build.ps1 -All -Release   # release native library
param(
    [Parameter(Position = 0)]
    [string[]]$Example = @(),
    [switch]$All,
    [switch]$List,
    [switch]$NoRun,
    [switch]$NoBenchmarks,
    [switch]$Clean,
    [switch]$Release
)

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
$out = if ($env:OSBTK_CPP_OUT) { $env:OSBTK_CPP_OUT } else { Join-Path $PSScriptRoot "build" }
$categories = if ($NoBenchmarks) {
    @("storyboard", "runtime", "libraries", "operations")
} else {
    @("storyboard", "runtime", "libraries", "operations", "benchmark")
}

if ($Clean) {
    if (Test-Path $out) { Remove-Item -Recurse -Force $out }
    Write-Host "cleaned $out"
    if (-not $All -and $Example.Count -eq 0) { exit 0 }
}

$catalog = @()
foreach ($category in $categories) {
    $directory = Join-Path $PSScriptRoot $category
    if (-not (Test-Path $directory)) { continue }
    foreach ($file in Get-ChildItem -Path $directory -Filter *.cpp | Sort-Object Name) {
        $catalog += [pscustomobject]@{
            Category = $category
            Name     = $file.BaseName
            Relative = "$category/$($file.BaseName)"
            Source   = $file.FullName
        }
    }
}

if ($List) {
    foreach ($item in $catalog) { Write-Host $item.Relative }
    exit 0
}

if ($All) {
    $selected = $catalog
} elseif ($Example.Count -gt 0) {
    $selected = @()
    foreach ($requested in $Example) {
        $key = $requested -replace '\\', '/' -replace '\.cpp$', ''
        $found = @($catalog | Where-Object {
            $_.Relative -eq $key -or $_.Name -eq $key -or "$($_.Category)/$($_.Name)" -eq $key
        })
        if ($found.Count -eq 0) {
            throw "Example not found: $requested (use -List to see available examples)"
        }
        $selected += $found
    }
} else {
    Write-Host "Usage: .\examples\cpp\build.ps1 <category/example> [-NoRun] | -All | -List"
    Write-Host "Available examples:"
    foreach ($item in $catalog) { Write-Host "  $($item.Relative)" }
    exit 1
}

New-Item -ItemType Directory -Force $out | Out-Null

$cargoProfile = if ($Release) { "release" } else { "debug" }
$onWindows = $IsWindows -or $env:OS -eq "Windows_NT"
$nativeNames = if ($onWindows) { @("osb_native.dll") } elseif ($IsMacOS) { @("libosb_native.dylib") } else { @("libosb_native.so") }
$nativeLibrary = $null
foreach ($name in $nativeNames) {
    $candidate = Join-Path $root "target\$cargoProfile\$name"
    if (Test-Path $candidate) { $nativeLibrary = $candidate; break }
}
if ($env:OSBTK_NATIVE_LIB) { $nativeLibrary = $env:OSBTK_NATIVE_LIB }
if (-not $nativeLibrary) {
    $cargoArgs = @("build", "-p", "osb-native")
    if ($Release) { $cargoArgs += "--release" }
    Push-Location $root
    try { cargo @cargoArgs } finally { Pop-Location }
    foreach ($name in $nativeNames) {
        $candidate = Join-Path $root "target\$cargoProfile\$name"
        if (Test-Path $candidate) { $nativeLibrary = $candidate; break }
    }
}
if ($nativeLibrary) { $env:OSBTK_NATIVE_LIB = $nativeLibrary }

if ($onWindows) {
    $vswhere = "${env:ProgramFiles(x86)}\Microsoft Visual Studio\Installer\vswhere.exe"
    $vs = & $vswhere -latest -products * -requires Microsoft.VisualStudio.Component.VC.Tools.x86.x64 -property installationPath
    if (-not $vs) { throw "MSVC (VC.Tools.x86.x64) not found via vswhere" }
    $devcmd = Join-Path $vs "Common7\Tools\VsDevCmd.bat"
    # No vctip.exe telemetry process outlives the build.
    $env:VSCMD_SKIP_SENDTELEMETRY = "1"
    # VsDevCmd.bat runs vswhere from PATH and warns when it is not there.
    $env:PATH = "$(Split-Path $vswhere);$env:PATH"
}

$includeBinding = if ($env:OSBTK_CPP_INCLUDE) { $env:OSBTK_CPP_INCLUDE } else { Join-Path $root "packages\cpp" }
$includeExamples = $PSScriptRoot
$failed = 0

foreach ($item in $selected) {
    $exeName = "$($item.Category)_$($item.Name)"
    $exe = if ($onWindows) { Join-Path $out "$exeName.exe" } else { Join-Path $out $exeName }
    $obj = Join-Path $out "$exeName.obj"
    Write-Host "==> building $($item.Relative)"
    $compileCode = 0
    if ($onWindows) {
        $command = "call `"$devcmd`" -arch=x64 -no_logo >nul && cl /nologo /std:c++17 /EHsc /O2 /I `"$includeBinding`" /I `"$includeExamples`" `"$($item.Source)`" /Fo:`"$obj`" /Fe:`"$exe`""
        cmd /c $command
        $compileCode = $LASTEXITCODE
    } else {
        c++ -std=c++17 -O2 -I "$includeBinding" -I "$includeExamples" "$($item.Source)" -o "$exe"
        $compileCode = $LASTEXITCODE
    }
    if ($compileCode -ne 0) {
        Write-Host "FAILED to build $($item.Relative)"
        $failed += 1
        continue
    }
    if (-not $NoRun) {
        Write-Host "==> running $($item.Relative)"
        Push-Location $root
        try {
            & $exe
            if ($LASTEXITCODE -ne 0) {
                Write-Host "FAILED to run $($item.Relative) (exit $LASTEXITCODE)"
                $failed += 1
            }
        } finally { Pop-Location }
    }
}

if ($failed -gt 0) {
    throw "$failed example(s) failed"
}

Stop-BuildTelemetry
