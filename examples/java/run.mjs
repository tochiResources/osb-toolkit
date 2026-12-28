#!/usr/bin/env node
// Build and run the Java SDK examples against the existing Java binding build.
//
// Usage (from the repository root):
//   node examples/java/run.mjs storyboard/SimpleStoryboard.java
//   node examples/java/run.mjs --compile
//   node examples/java/run.mjs --run-all

import { spawnSync } from 'node:child_process';
import { existsSync, mkdirSync, readFileSync, readdirSync, statSync } from 'node:fs';
import { dirname, join, relative, resolve, sep } from 'node:path';
import { fileURLToPath } from 'node:url';

const here = dirname(fileURLToPath(import.meta.url));
const repoRoot = resolve(here, '..', '..');
const targetDir = join(here, 'target');
const classesDir = join(targetDir, 'classes');
const classpathFile = join(targetDir, 'classpath.txt');
const bindingJavaDir = join(repoRoot, 'packages', 'java');
const bindingClasses = join(bindingJavaDir, 'target', 'classes');
const mvn = process.platform === 'win32' ? 'mvn.cmd' : 'mvn';
const pathSeparator = process.platform === 'win32' ? ';' : ':';

function run(command, args, options = {}) {
    const result = spawnSync(command, args, {
        cwd: repoRoot,
        stdio: options.stdio ?? 'inherit',
        encoding: 'utf8',
        shell: options.shell ?? false,
    });
    if (result.error) throw result.error;
    if (result.status !== 0) {
        throw new Error(`${command} exited with status ${result.status}`);
    }
    return result;
}

function ensureBinding() {
    if (!existsSync(bindingClasses)) {
        console.log('Building Java binding classes...');
        run(mvn, ['-q', '-f', join(bindingJavaDir, 'pom.xml'), '-DskipTests', 'compile'], {
            shell: process.platform === 'win32',
        });
    }
}

function dependencyClasspath() {
    mkdirSync(targetDir, { recursive: true });
    if (!existsSync(classpathFile)) {
        console.log('Resolving Java binding dependency classpath...');
        run(
            mvn,
            [
                '-q',
                '-f',
                join(bindingJavaDir, 'pom.xml'),
                'dependency:build-classpath',
                `-Dmdep.outputFile=${classpathFile}`,
                '-DincludeScope=runtime',
            ],
            {
                stdio: ['ignore', 'ignore', 'inherit'],
                shell: process.platform === 'win32',
            }
        );
    }
    return readFileSync(classpathFile, 'utf8').trim();
}

function compileClasspath() {
    const built = process.env.OSBTK_JAVA_SDK_CLASSPATH;
    if (built) return built;
    return [bindingClasses, dependencyClasspath()].filter(Boolean).join(pathSeparator);
}

function listJavaFiles(dir) {
    const files = [];
    for (const entry of readdirSync(dir)) {
        if (entry === 'target') continue;
        const full = join(dir, entry);
        if (statSync(full).isDirectory()) {
            for (const child of listJavaFiles(full)) files.push(child);
        } else if (entry.endsWith('.java')) {
            files.push(full);
        }
    }
    return files;
}

function classNameFor(file) {
    const rel = relative(here, resolve(here, file)).slice(0, -'.java'.length);
    return rel.split(sep).join('.');
}

function compile(sources) {
    mkdirSync(classesDir, { recursive: true });
    run('javac', [
        '--release',
        '25',
        '-cp',
        compileClasspath(),
        '-sourcepath',
        here,
        '-d',
        classesDir,
        ...sources,
    ]);
}

function runClass(className) {
    run('java', [
        '--enable-native-access=ALL-UNNAMED',
        '-cp',
        [classesDir, compileClasspath()].join(pathSeparator),
        className,
    ]);
}

function main() {
    const arg = process.argv[2];
    if (!process.env.OSBTK_JAVA_SDK_CLASSPATH) {
        ensureBinding();
    }

    if (!arg || arg === '--help' || arg === '-h') {
        console.log(
            'Usage: node examples/java/run.mjs <category/Example.java> | --compile | --run-all'
        );
        return;
    }

    if (arg === '--compile') {
        const all = listJavaFiles(here);
        compile(all);
        console.log(`Compiled ${all.length} Java example files.`);
        return;
    }

    if (arg === '--run-all') {
        const all = listJavaFiles(here);
        const selected = all.filter(
            file => !relative(here, file).replaceAll('\\', '/').startsWith('benchmark/')
        );
        compile(selected);
        const examples = selected.filter(file => relative(here, file) !== 'Examples.java').sort();
        for (const file of examples) {
            const className = classNameFor(file);
            console.log(`\n=== ${className} ===`);
            runClass(className);
        }
        return;
    }

    const source = resolve(here, arg.endsWith('.java') ? arg : `${arg}.java`);
    if (!existsSync(source)) {
        console.error(`Example not found: ${arg}`);
        process.exit(1);
    }
    const helper = join(here, 'Examples.java');
    compile([helper, source]);
    runClass(classNameFor(source));
}

main();
