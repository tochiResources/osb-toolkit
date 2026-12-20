import { readFileSync } from 'node:fs';
import { join, relative } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
  bindings,
  filesUnder,
  hasGoDocAbove,
  hasJavadocAbove,
  hasPythonDocString,
  hasTripleSlashDocAbove,
  hasTsDocAbove,
  hasXmlDocAbove,
  root,
  SOURCE_SCAN_TIMEOUT,
} from './helpers';
describe('generated osbClient TS/C# documentation', { timeout: SOURCE_SCAN_TIMEOUT }, () => {
  it('documents every public osbClient TypeScript client member and option', () => {
    const rootTs = join(root, 'packages/js/src/generated');
    const clientDir = join(rootTs, 'client');
    const clientFiles = filesUnder(clientDir).filter(
      file =>
        file.endsWith('.ts') &&
        /[\\/]client[\\/](base[\\/])?(runtime|core|libraries)[\\/][^\\/]+$/.test(file)
    );
    const missing: string[] = [];
    for (const file of clientFiles) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (
          /^\s*(export\s+)?class\s+\w+/.test(line) ||
          /^\s*constructor\s*\(/.test(line) ||
          /^\s*static\s+instanceOf\s*\(/.test(line) ||
          /^\s*async\s+\w+\s*\(/.test(line)
        ) {
          if (!hasTsDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
      });
    }
    const options = readFileSync(join(clientDir, 'options.ts'), 'utf8').split('\n');
    let inInterface = false;
    options.forEach((line, index) => {
      if (/^export interface \w+/.test(line)) {
        inInterface = true;
        if (!hasTsDocAbove(options, index)) {
          missing.push(`packages/js/src/generated/client/options.ts:${index + 1}: ${line.trim()}`);
        }
        return;
      }
      if (/^export function is\w+Options/.test(line)) {
        if (!hasTsDocAbove(options, index)) {
          missing.push(`packages/js/src/generated/client/options.ts:${index + 1}: ${line.trim()}`);
        }
        return;
      }
      if (inInterface && line.trim() === '}') {
        inInterface = false;
        return;
      }
      if (inInterface && /^\s{4}[A-Za-z_]\w*\??:/.test(line)) {
        if (!hasTsDocAbove(options, index)) {
          missing.push(`packages/js/src/generated/client/options.ts:${index + 1}: ${line.trim()}`);
        }
      }
    });
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient TypeScript model export', () => {
    const modelsDir = join(root, 'packages/js/src/generated/models');
    const missing: string[] = [];
    for (const file of filesUnder(modelsDir).filter(file => file.endsWith('.ts'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      let inInterface = false;
      lines.forEach((line, index) => {
        if (/^export (function|const|type|interface) /.test(line)) {
          if (!hasTsDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
        if (line.startsWith('export interface ')) inInterface = true;
        if (inInterface && line === '}') inInterface = false;
        if (inInterface && /^\s{4}[A-Za-z_]\w*\??:/.test(line) && !hasTsDocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient C# client member and option', () => {
    const clientRoot = join(bindings, 'csharp/tochiRes.osbTK/src/Client');
    const missing: string[] = [];
    for (const file of filesUnder(clientRoot).filter(file => file.endsWith('.cs'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (/^\s*(public|protected)\s+/.test(line) && !/\b(class|enum|interface)\b/.test(line)) {
          if (!hasXmlDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        } else if (/^\s*public\s+(sealed\s+)?class\b/.test(line)) {
          if (!hasXmlDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public generated C# model member', () => {
    const modelRoot = join(bindings, 'csharp/tochiRes.osbTK/src/Generated/Model');
    const missing: string[] = [];
    for (const file of filesUnder(modelRoot).filter(file => file.endsWith('.cs'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (/^\s*public\s+/.test(line) && !hasXmlDocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient Python client member, option and helper', () => {
    const clientRoot = join(bindings, 'python/osbtk/client');
    const missing: string[] = [];
    for (const file of filesUnder(clientRoot).filter(file => file.endsWith('.py'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      const isOptions = file.endsWith('options.py');
      let inDataclass = false;
      lines.forEach((line, index) => {
        if (/^\s*class\s+\w+/.test(line)) {
          if (!hasPythonDocString(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
          inDataclass = isOptions && (lines[index - 1]?.trim() ?? '') === '@dataclass';
          return;
        }
        if (/^\s*(?:async\s+)?def\s+\w+\s*\(/.test(line)) {
          if (!hasPythonDocString(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
          return;
        }
        if (isOptions && inDataclass && /^\s{4}[A-Za-z_]\w*\s*:/.test(line)) {
          const previous = lines[index - 1]?.trim() ?? '';
          if (!previous.startsWith('#') || !/[A-Za-z0-9]/.test(previous.slice(1))) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
        }
        if (isOptions && inDataclass && /^\S/.test(line)) inDataclass = false;
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient Go client member and option', () => {
    const roots = [join(bindings, 'go/osb/client'), join(bindings, 'go/osb/clientkit')];
    const missing: string[] = [];
    for (const dir of roots) {
      for (const file of filesUnder(dir).filter(
        file => file.endsWith('.go') && !file.endsWith('_test.go')
      )) {
        const lines = readFileSync(file, 'utf8').split('\n');
        let inStruct = false;
        lines.forEach((line, index) => {
          if (/^type\s+[A-Z]\w*\b/.test(line)) {
            if (!hasGoDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
            if (/struct\s*\{\s*$/.test(line)) inStruct = true;
            return;
          }
          if (/^func\s+(?:\([^)]*\)\s+)?[A-Z]\w*\s*\(/.test(line)) {
            if (!hasGoDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
            return;
          }
          if (inStruct) {
            if (line.startsWith('}')) {
              inStruct = false;
              return;
            }
            if (/^\t[A-Z]\w*\s+\S/.test(line) && !hasGoDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
          }
        });
      }
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient Java client member and option', () => {
    const clientRoot = join(bindings, 'java/src/main/java/moe/tochi/osbtk/client');
    const missing: string[] = [];
    for (const file of filesUnder(clientRoot).filter(file => file.endsWith('.java'))) {
      const lines = readFileSync(file, 'utf8').split('\n');
      lines.forEach((line, index) => {
        if (/^\s*(public|protected)\s+/.test(line) && !hasJavadocAbove(lines, index)) {
          missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
        }
      });
    }
    expect(missing).toEqual([]);
  });

  it('documents every public osbClient C++ client, option and model member', () => {
    const missing: string[] = [];
    const files = [
      join(bindings, 'cpp/osbtk_osb_client.hpp'),
      ...filesUnder(join(bindings, 'cpp/osbtk/osb_client'))
        .filter(file => file.endsWith('.hpp'))
        .sort(),
    ];
    for (const file of files) {
      const lines = readFileSync(file, 'utf8').split('\n');
      let inStruct = false;
      let inClass = false;
      let access: 'public' | 'protected' | 'private' = 'private';
      lines.forEach((line, index) => {
        const trimmed = line.trim();
        if (/^(struct|class)\s+\w+/.test(line)) {
          if (!hasTripleSlashDocAbove(lines, index)) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
          if (line.startsWith('struct ')) inStruct = true;
          else {
            inClass = true;
            access = 'private';
          }
          return;
        }
        if (inStruct) {
          if (line === '};') {
            inStruct = false;
            return;
          }
          if (
            (/^\s{4}[A-Z]\w*\s*\(/.test(line) || /^\s{4}[A-Za-z_][^();]*;/.test(line)) &&
            !trimmed.startsWith('///') &&
            !hasTripleSlashDocAbove(lines, index)
          ) {
            missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
          }
          return;
        }
        if (inClass) {
          if (line === '};') {
            inClass = false;
            return;
          }
          if (trimmed === 'public:') {
            access = 'public';
            return;
          }
          if (trimmed === 'protected:') {
            access = 'protected';
            return;
          }
          if (trimmed === 'private:') {
            access = 'private';
            return;
          }
          if (access === 'public' && /^\s{4}\S/.test(line) && trimmed !== '}') {
            if (trimmed.startsWith('///')) return;
            if (!hasTripleSlashDocAbove(lines, index)) {
              missing.push(`${relative(root, file)}:${index + 1}: ${line.trim()}`);
            }
          }
        }
      });
    }
    expect(missing).toEqual([]);
  });
});
