import { readFileSync } from 'node:fs';
import { join, relative } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
  bindings,
  escapeRegExp,
  filesUnder,
  pascal,
  root,
  snakeCase,
  withSceneAncestors,
  SOURCE_SCAN_TIMEOUT,
} from './helpers';
describe('generated osbClient client coverage', { timeout: SOURCE_SCAN_TIMEOUT }, () => {
  const clientClassName = (tag: string) => (tag === 'Generator' ? 'Generator' : tag);

  it('exposes every OpenAPI operation in both osbClient TS and C# clients', () => {
    const spec = JSON.parse(readFileSync(join(bindings, 'openapi/osbtk.openapi.json'), 'utf8'));
    const tsRoot = join(root, 'packages/js/src/generated/client');
    const csRoot = join(bindings, 'csharp/tochiRes.osbTK/src/Client');
    const byTag = (dir: string, suffix: string, skip: string): Map<string, string[]> => {
      const map = new Map<string, string[]>();
      for (const file of filesUnder(dir).filter(
        file => file.endsWith(suffix) && !file.endsWith(skip)
      )) {
        const tag = relative(dir, file).split(/[\\/]/).pop()!.replace(suffix, '');
        map.set(tag, [...(map.get(tag) ?? []), file]);
      }
      return map;
    };
    const tsByTag = byTag(tsRoot, '.ts', 'index.ts');
    const csByTag = byTag(csRoot, '.cs', 'Options.cs');
    const missing: string[] = [];
    for (const item of Object.values<any>(spec.paths)) {
      const operation = item.post;
      if (!operation?.operationId) continue;
      const separator = operation.operationId.indexOf('.');
      const tag = operation.operationId.slice(0, separator);
      const name = operation.operationId.slice(separator + 1);
      const tsFiles = tsByTag.get(clientClassName(tag));
      const csFiles = csByTag.get(clientClassName(tag));
      if (!tsFiles) missing.push(`TS client missing tag ${tag} for ${operation.operationId}`);
      else {
        const tsSource = withSceneAncestors(tag, ancestor =>
          tsByTag
            .get(clientClassName(ancestor))
            ?.map(file => readFileSync(file, 'utf8'))
            .join('\n')
        );
        if (!new RegExp(`\\b(?:async\\s+)?${escapeRegExp(name)}\\s*\\(`).test(tsSource)) {
          missing.push(`TS ${tag}.${name} missing from ${relative(root, tsFiles[0])}`);
        }
      }
      if (!csFiles) missing.push(`C# client missing tag ${tag} for ${operation.operationId}`);
      else {
        const csSource = withSceneAncestors(tag, ancestor =>
          csByTag
            .get(clientClassName(ancestor))
            ?.map(file => readFileSync(file, 'utf8'))
            .join('\n')
        );
        if (
          !new RegExp(`\\bpublic\\b[^\\n]*\\b${escapeRegExp(pascal(name))}\\s*\\(`).test(csSource)
        ) {
          missing.push(`C# ${tag}.${name} missing from ${relative(root, csFiles[0])}`);
        }
      }
    }
    expect(missing).toEqual([]);
  });

  it('exposes every OpenAPI operation in Python, Go, Java and C++ osbClient clients', () => {
    const spec = JSON.parse(readFileSync(join(bindings, 'openapi/osbtk.openapi.json'), 'utf8'));
    const classesByFile = (
      dir: string,
      suffix: string,
      pattern: RegExp,
      stripBase = false
    ): Map<string, string> => {
      const map = new Map<string, string>();
      for (const file of filesUnder(dir).filter(file => file.endsWith(suffix))) {
        const source = readFileSync(file, 'utf8');
        for (const match of source.matchAll(pattern)) {
          const raw = match[1] ?? match[2];
          let tag = raw;
          if (stripBase && raw.endsWith('Base')) {
            const trimmed = raw.slice(0, -4);
            tag = trimmed.charAt(0).toUpperCase() + trimmed.slice(1);
          }
          map.set(tag, `${map.get(tag) ?? ''}\n${source}`);
        }
      }
      return map;
    };
    const pyByTag = classesByFile(
      join(bindings, 'python/osbtk/client'),
      '.py',
      /^class (\w+)(?:\(|:)/gm,
      true
    );
    const goByTag = classesByFile(
      join(bindings, 'go/osb/client'),
      '.go',
      /^type (\w+) struct/gm,
      true
    );
    const javaByTag = classesByFile(
      join(bindings, 'java/src/main/java/moe/tochi/osbtk/client'),
      '.java',
      /^public abstract class (\w+)|^public class (\w+)/gm
    );
    const javaExtraByTag = classesByFile(
      join(bindings, 'java/src/main/java/moe/tochi/osbtk/client'),
      '.java',
      /^public final class (\w+)/gm,
      true
    );
    const cppByTag = new Map<string, string>();
    const cppLines = filesUnder(join(bindings, 'cpp/osbtk/osb_client'))
      .filter(file => file.endsWith('.hpp'))
      .sort()
      .flatMap(file => readFileSync(file, 'utf8').split('\n'));
    let cppTag: string | null = null;
    let cppBuffer: string[] = [];
    for (const line of cppLines) {
      const match = /^class (\w+)/.exec(line);
      if (match) {
        cppTag = match[1];
        cppBuffer = [];
      }
      if (cppTag) cppBuffer.push(line);
      if (cppTag && line === '};') {
        const raw = cppTag;
        const tag = raw.endsWith('Base') ? raw.slice(0, -4) : raw;
        cppByTag.set(tag, `${cppByTag.get(tag) ?? ''}\n${cppBuffer.join('\n')}`);
        cppTag = null;
      }
    }
    const missing: string[] = [];
    for (const item of Object.values<any>(spec.paths)) {
      const operation = item.post;
      if (!operation?.operationId) continue;
      const separator = operation.operationId.indexOf('.');
      const tag = operation.operationId.slice(0, separator);
      const name = operation.operationId.slice(separator + 1);
      const pySource = withSceneAncestors(tag, ancestor => pyByTag.get(clientClassName(ancestor)));
      if (!pySource) missing.push(`Python client missing tag ${tag} for ${operation.operationId}`);
      else if (!new RegExp(`\\bdef ${escapeRegExp(snakeCase(name))}\\s*\\(`).test(pySource)) {
        missing.push(`Python ${tag}.${name} missing from osbClient client`);
      }
      const goSource = withSceneAncestors(tag, ancestor => goByTag.get(clientClassName(ancestor)));
      if (!goSource) missing.push(`Go client missing tag ${tag} for ${operation.operationId}`);
      else if (
        !new RegExp(`\\bfunc\\s+\\([^)]*\\)\\s+${escapeRegExp(pascal(name))}\\s*\\(`).test(goSource)
      ) {
        missing.push(`Go ${tag}.${name} missing from osbClient client`);
      }
      const javaSource = withSceneAncestors(tag, ancestor =>
        [
          javaByTag.get(clientClassName(ancestor)) ?? '',
          javaExtraByTag.get(clientClassName(ancestor)) ?? '',
        ].join('\n')
      );
      if (!javaSource) missing.push(`Java client missing tag ${tag} for ${operation.operationId}`);
      else if (
        !new RegExp(`\\bpublic\\b[^\\n]*\\b${escapeRegExp(name)}(?:Op)?\\s*\\(`).test(javaSource)
      ) {
        missing.push(`Java ${tag}.${name} missing from osbClient client`);
      }
      const cppSource = withSceneAncestors(tag, ancestor =>
        cppByTag.get(clientClassName(ancestor))
      );
      if (!cppSource) missing.push(`C++ client missing tag ${tag} for ${operation.operationId}`);
      else if (!new RegExp(`\\b${escapeRegExp(snakeCase(name))}_?\\s*\\(`).test(cppSource)) {
        missing.push(`C++ ${tag}.${name} missing from osbClient client`);
      }
    }
    expect(missing).toEqual([]);
  });
});
