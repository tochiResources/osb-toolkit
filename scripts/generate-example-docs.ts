/**
 * Generates the VitePress example pages in `docs/examples` from `examples/`.
 *
 * The output mirrors the examples tree: `examples/<language>/<category>/<file>`
 * becomes `docs/examples/<language>/<category>/<file>.md`, and each language's
 * `README.md` becomes that folder's `index.md`. A sidebar for every language is
 * written to `docs/examples/sidebar.json` (read by `docs/.vitepress/config.ts`).
 *
 * How an example becomes a page:
 *
 * - The comment header at the top of the file (or the Python docstring) is the
 *   page introduction. Text before the first `:` of its first sentence is the
 *   title; the README table's "What it shows" cell is used when there is none.
 *   Indented header lines (like the "Run from ..." command) become a shell block.
 * - In the body, a run of full-line comments that starts a statement group
 *   (after a blank line or an opening bracket) becomes Markdown prose and starts
 *   a new code block. Comments inside a statement group stay in the code.
 * - `// ## Heading` (`# ## Heading` in Python) in such a comment run becomes a
 *   section heading, so long examples get an outline.
 * - `// docs:hide` ... `// docs:show` hides setup code from the sections (the
 *   complete file is still shown at the end of the page).
 *
 * Run `yarn docs:examples` after changing an example; `--check` fails when the
 * committed pages are stale.
 */

import {
  existsSync,
  mkdirSync,
  readdirSync,
  readFileSync,
  rmSync,
  statSync,
  writeFileSync,
} from 'node:fs';
import { basename, dirname, extname, join, posix, relative } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = join(dirname(fileURLToPath(import.meta.url)), '..');
const examplesRoot = join(root, 'examples');
const outRoot = join(root, 'docs', 'examples');
const repoBlob = 'https://github.com/tochiResources/osb-toolkit/blob/dev';

interface Language {
  dir: string;
  title: string;
  fence: string;
  extensions: string[];
  comment: '//' | '#';
}

const languages: Language[] = [
  { dir: 'typescript', title: 'TypeScript', fence: 'ts', extensions: ['.ts'], comment: '//' },
  { dir: 'python', title: 'Python', fence: 'python', extensions: ['.py'], comment: '#' },
  { dir: 'csharp', title: 'C#', fence: 'csharp', extensions: ['.cs'], comment: '//' },
  { dir: 'java', title: 'Java', fence: 'java', extensions: ['.java'], comment: '//' },
  { dir: 'go', title: 'Go', fence: 'go', extensions: ['.go'], comment: '//' },
  { dir: 'rust', title: 'Rust', fence: 'rust', extensions: ['.rs'], comment: '//' },
  { dir: 'cpp', title: 'C++', fence: 'cpp', extensions: ['.cpp', '.hpp'], comment: '//' },
];

/** Example categories, in sidebar order. `shared` holds helpers, not examples. */
const categories = [
  { dir: 'storyboard', title: 'Storyboard' },
  { dir: 'runtime', title: 'Runtime' },
  { dir: 'libraries', title: 'Libraries' },
  { dir: 'benchmark', title: 'Benchmark' },
  { dir: 'operations', title: 'Operations' },
];

type Block = { kind: 'prose'; lines: string[] } | { kind: 'code'; lines: string[] };

interface SidebarItem {
  text: string;
  link?: string;
  collapsed?: boolean;
  items?: SidebarItem[];
}

const toPosix = (path: string) => path.split('\\').join('/');

function walk(dir: string): string[] {
  if (!existsSync(dir)) return [];
  return readdirSync(dir)
    .sort()
    .flatMap(name => {
      const path = join(dir, name);
      return statSync(path).isDirectory() ? walk(path) : [path];
    });
}

/** README table rows: example link (relative to the language folder) to its last cell. */
function readmeDescriptions(readme: string): Map<string, string> {
  const map = new Map<string, string>();
  for (const line of readme.split(/\r?\n/)) {
    const link = /^\|\s*\[`?[^\]`]+`?\]\(\.\/([^)]+)\)\s*\|/.exec(line);
    const cells = line
      .split('|')
      .map(cell => cell.trim())
      .filter(Boolean);
    if (link && cells.length >= 2) map.set(link[1]!, cells[cells.length - 1]!);
  }
  return map;
}

/** Whether a line is a full-line comment (not a directive like `#include` or `//go:build`). */
function commentText(line: string, language: Language): string | undefined {
  const trimmed = line.trim();
  if (language.comment === '#') {
    if (!trimmed.startsWith('#') || trimmed.startsWith('#!')) return undefined;
    return trimmed.replace(/^#\s?/, '');
  }
  if (!trimmed.startsWith('//') || /^\/\/(go:|\/|!)/.test(trimmed)) return undefined;
  return trimmed.replace(/^\/\/\s?/, '');
}

/** Split a file into its header comment and body lines. */
function splitHeader(source: string, language: Language): { header: string[]; body: string[] } {
  const lines = source.replace(/\r\n/g, '\n').split('\n');
  let index = 0;
  const skipDirectives = () => {
    while (
      index < lines.length &&
      (lines[index]!.trim() === '' || /^\/\/go:build|^#!/.test(lines[index]!.trim()))
    )
      index++;
  };
  skipDirectives();
  const header: string[] = [];
  if (language.dir === 'python' && /^("""|''')/.test(lines[index]?.trim() ?? '')) {
    const quote = lines[index]!.trim().slice(0, 3);
    const first = lines[index]!.trim().slice(3);
    if (first.endsWith(quote)) {
      header.push(first.slice(0, -3));
      index++;
    } else {
      header.push(first);
      index++;
      while (index < lines.length && !lines[index]!.includes(quote)) header.push(lines[index++]!);
      const last = (lines[index] ?? '').replace(quote, '');
      if (last.trim()) header.push(last);
      index++;
    }
  } else {
    while (index < lines.length) {
      const text = commentText(lines[index]!, language);
      if (text === undefined || /^\s/.test(lines[index]!)) break;
      header.push(lines[index]!.replace(language.comment === '#' ? /^#\s?/ : /^\/\/\s?/, ''));
      index++;
    }
  }
  return { header, body: lines.slice(index) };
}

/**
 * Escape prose for VitePress, which compiles Markdown as a Vue template: outside
 * inline code, `<` would open an element and `{{` an interpolation.
 */
function escapeProse(text: string): string {
  return text
    .split(/(`[^`]*`)/)
    .map((part, index) =>
      index % 2
        ? part
        : part.replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/\{\{/g, '&#123;&#123;')
    )
    .join('');
}

/** Prose lines to Markdown: paragraphs, headings and indented command blocks. */
function proseToMarkdown(lines: string[]): string {
  const out: string[] = [];
  let paragraph: string[] = [];
  let commands: string[] = [];
  const flushParagraph = () => {
    if (paragraph.length) out.push(escapeProse(paragraph.join(' ')), '');
    paragraph = [];
  };
  const flushCommands = () => {
    if (commands.length) out.push('```sh', ...commands, '```', '');
    commands = [];
  };
  for (const raw of lines) {
    const line = raw.replace(/\s+$/, '');
    if (/^\s{2,}\S/.test(line)) {
      flushParagraph();
      commands.push(line.trim());
      continue;
    }
    flushCommands();
    if (!line.trim()) {
      flushParagraph();
      continue;
    }
    const heading = /^(#{2,4})\s+(.+)$/.exec(line.trim());
    if (heading) {
      flushParagraph();
      out.push(`${heading[1]} ${escapeProse(heading[2]!)}`, '');
      continue;
    }
    paragraph.push(line.trim());
  }
  flushParagraph();
  flushCommands();
  return out.join('\n').trim();
}

const isCloser = (line: string) => /^[\s)}\];,]*$/.test(line) && line.trim() !== '';

function dedent(lines: string[]): string[] {
  const indents = lines
    .filter(line => line.trim() && !isCloser(line))
    .map(line => /^\s*/.exec(line)![0].length);
  const min = indents.length ? Math.min(...indents) : 0;
  // Closers of scopes opened in an earlier block sit left of this block's code: drop them.
  const kept = lines.filter(line => !(isCloser(line) && /^\s*/.exec(line)![0].length < min));
  return kept.map(line =>
    line.trim() ? line.slice(Math.min(min, /^\s*/.exec(line)![0].length)) : ''
  );
}

function trimBlank(lines: string[]): string[] {
  let start = 0;
  let end = lines.length;
  while (start < end && !lines[start]!.trim()) start++;
  while (end > start && !lines[end - 1]!.trim()) end--;
  return lines.slice(start, end);
}

/** Split the body into prose and code blocks. */
function splitBody(body: string[], language: Language): Block[] {
  const blocks: Block[] = [];
  let code: string[] = [];
  let hidden = false;
  const flushCode = () => {
    const lines = trimBlank(dedent(trimBlank(code)));
    if (lines.length && lines.some(line => !isCloser(line))) blocks.push({ kind: 'code', lines });
    code = [];
  };
  let previous = '';
  for (let index = 0; index < body.length; index++) {
    const line = body[index]!;
    const text = commentText(line, language);
    if (text !== undefined && /^docs:(hide|show)$/.test(text.trim())) {
      flushCode();
      hidden = text.trim() === 'docs:hide';
      previous = '';
      continue;
    }
    if (hidden) continue;
    // Comments become page prose only where a new statement group can start,
    // never in the middle of an expression or argument list.
    const statementBoundary =
      /[{};]\s*$/.test(previous) || (language.dir === 'python' && /:\s*$/.test(previous));
    const startsGroup = previous.trim() === '' || statementBoundary;
    if (text !== undefined && startsGroup) {
      const run: string[] = [];
      let end = index;
      while (end < body.length && commentText(body[end]!, language) !== undefined) {
        run.push(commentText(body[end]!, language)!);
        end++;
      }
      // Only a comment run that introduces code becomes prose.
      if (end < body.length && body[end]!.trim() !== '') {
        flushCode();
        blocks.push({ kind: 'prose', lines: run });
        index = end - 1;
        previous = body[end - 1]!;
        continue;
      }
    }
    code.push(line);
    previous = line;
  }
  flushCode();
  return blocks;
}

function humanize(name: string): string {
  const words = name
    .replace(/([a-z0-9])([A-Z])/g, '$1 $2')
    .replace(/[-_]+/g, ' ')
    .trim()
    .toLowerCase();
  return words.charAt(0).toUpperCase() + words.slice(1);
}

const upperFirst = (value: string) => value.charAt(0).toUpperCase() + value.slice(1);

const yamlString = (value: string) => JSON.stringify(value);

/** Plain text for frontmatter: no Markdown links or code ticks. */
const plain = (value: string) => value.replace(/\[([^\]]+)\]\([^)]+\)/g, '$1').replace(/`/g, '');

function renderExample(
  file: string,
  language: Language,
  described: Map<string, string>
): { title: string; page: string } {
  const source = readFileSync(file, 'utf8');
  const relativePath = toPosix(relative(examplesRoot, file));
  const inLanguage = toPosix(relative(join(examplesRoot, language.dir), file));
  const { header, body } = splitHeader(source, language);

  // The header's first paragraph summarizes the example: `Title: what it shows`.
  const blank = header.findIndex(line => !line.trim());
  const summaryLines = (blank < 0 ? header : header.slice(0, blank)).filter(
    line => !/^\s{2,}/.test(line)
  );
  const summary = summaryLines.map(line => line.trim()).join(' ');
  const introLines = header.slice(summaryLines.length);
  const colon = /^([^:`]{3,60}):\s+(.+)$/.exec(summary);
  const title = colon ? colon[1]!.trim() : humanize(basename(file, extname(file)));
  const fromReadme = described.get(inLanguage);
  const description = colon ? upperFirst(colon[2]!) : summary || fromReadme || title;
  const intro = proseToMarkdown(introLines);
  const parts: string[] = [
    '---',
    `title: ${yamlString(`${title} (${language.title})`)}`,
    `description: ${yamlString(plain(description))}`,
    'outline: deep',
    'editLink: false',
    '---',
    '',
    '<!-- Generated by scripts/generate-example-docs.ts from the example source. Do not edit. -->',
    '',
    `# ${title}`,
    '',
    escapeProse(description),
    '',
    `Source: [\`examples/${relativePath}\`](${repoBlob}/examples/${relativePath})`,
    '',
  ];
  if (intro) parts.push(intro, '');
  // The benchmark pages show this SDK's latest results (`yarn bench --write`).
  if (inLanguage.startsWith('benchmark/')) {
    parts.push('## Results', '', `<BenchmarkResults sdk="${language.dir}" />`, '');
  }
  const blocks = splitBody(body, language);
  // The whole file comes first, folded, for readers who want to copy it; the
  // walkthrough below explains it piece by piece. A page that is already one
  // code block needs no second copy.
  if (blocks.filter(block => block.kind === 'code').length > 1) {
    const fence = source.includes('```') ? '````' : '```';
    parts.push(
      '::: details Full source',
      '',
      fence + language.fence,
      source.replace(/\r\n/g, '\n').replace(/\n+$/, ''),
      fence,
      '',
      ':::',
      ''
    );
  }
  for (const block of blocks) {
    if (block.kind === 'prose') {
      const markdown = proseToMarkdown(block.lines);
      if (markdown) parts.push(markdown, '');
    } else {
      parts.push('```' + language.fence, ...block.lines, '```', '');
    }
  }
  return { title, page: parts.join('\n') };
}

/** A language README as the language's index page, with links into the generated pages. */
function renderIndex(language: Language, readme: string): string {
  const exampleFiles = new Set(
    walk(join(examplesRoot, language.dir)).map(file =>
      toPosix(relative(join(examplesRoot, language.dir), file))
    )
  );
  const body = readme
    .replace(/\r\n/g, '\n')
    .replace(/\]\((\.\/)?([^)#:]+?)(#[^)]*)?\)/g, (match, _dot, target: string, hash = '') => {
      if (/^(https?:|mailto:|\/)/.test(target)) return match;
      const normalized = posix.normalize(target);
      const isExample =
        exampleFiles.has(normalized) && categories.some(c => normalized.startsWith(`${c.dir}/`));
      if (isExample) return `](./${normalized.slice(0, -extname(normalized).length)}${hash})`;
      const repoPath = posix.normalize(posix.join('examples', language.dir, target));
      return `](${repoBlob}/${repoPath}${hash})`;
    });
  const firstHeading = /^#\s+(.+)$/m.exec(body)?.[1] ?? `${language.title} examples`;
  return [
    '---',
    `title: ${yamlString(firstHeading)}`,
    `description: ${yamlString(`Runnable osbTK examples for the ${language.title} SDK.`)}`,
    'editLink: false',
    '---',
    '',
    '<!-- Generated by scripts/generate-example-docs.ts from the example README. Do not edit. -->',
    '',
    body.trim(),
    '',
  ].join('\n');
}

function generate(): Map<string, string> {
  const files = new Map<string, string>();
  const sidebar: SidebarItem[] = [{ text: 'Overview', link: '/examples/' }];
  const overview: string[] = [];
  for (const language of languages) {
    const languageDir = join(examplesRoot, language.dir);
    const readmePath = join(languageDir, 'README.md');
    const readme = existsSync(readmePath)
      ? readFileSync(readmePath, 'utf8')
      : `# ${language.title} examples\n`;
    const described = readmeDescriptions(readme);
    files.set(posix.join(language.dir, 'index.md'), renderIndex(language, readme));
    const languageItems: SidebarItem[] = [{ text: 'Overview', link: `/examples/${language.dir}/` }];
    let count = 0;
    for (const category of categories) {
      const items: SidebarItem[] = [];
      for (const file of walk(join(languageDir, category.dir))) {
        if (!language.extensions.includes(extname(file))) continue;
        const { title, page } = renderExample(file, language, described);
        const inLanguage = toPosix(relative(languageDir, file));
        const pagePath = inLanguage.slice(0, -extname(inLanguage).length);
        files.set(posix.join(language.dir, `${pagePath}.md`), page);
        items.push({ text: title, link: `/examples/${language.dir}/${pagePath}` });
        count++;
      }
      if (items.length) languageItems.push({ text: category.title, collapsed: true, items });
    }
    sidebar.push({ text: language.title, collapsed: true, items: languageItems });
    overview.push(`| [${language.title}](./${language.dir}/) | ${count} |`);
  }
  files.set(
    'index.md',
    [
      '---',
      'title: Examples',
      'description: Runnable osbTK examples for every SDK.',
      'editLink: false',
      '---',
      '',
      '<!-- Generated by scripts/generate-example-docs.ts. Do not edit. -->',
      '',
      '# Examples',
      '',
      'Every SDK ships the same set of runnable examples under `examples/<language>`, grouped into',
      'storyboard walkthroughs, runtime clients, libraries and a tour of every operation. Each page',
      'below explains one example section by section and ends with its complete source.',
      '',
      '| SDK | Examples |',
      '| --- | --- |',
      ...overview,
      '',
    ].join('\n')
  );
  files.set('sidebar.json', `${JSON.stringify(sidebar, null, 2)}\n`);
  return files;
}

function main(): void {
  const check = process.argv.includes('--check');
  const files = generate();
  if (check) {
    const existing = new Set(walk(outRoot).map(file => toPosix(relative(outRoot, file))));
    const stale = [...files].filter(([path, content]) => {
      existing.delete(path);
      const target = join(outRoot, path);
      return !existsSync(target) || readFileSync(target, 'utf8') !== content;
    });
    if (stale.length || existing.size) {
      console.error(
        `docs/examples is stale (${stale.length} changed, ${existing.size} extra). Run \`yarn docs:examples\`.`
      );
      process.exit(1);
    }
    console.log(`docs/examples is up to date (${files.size} files).`);
    return;
  }
  rmSync(outRoot, { recursive: true, force: true });
  for (const [path, content] of files) {
    const target = join(outRoot, path);
    mkdirSync(dirname(target), { recursive: true });
    writeFileSync(target, content, 'utf8');
  }
  console.log(`docs/examples: wrote ${files.size} files.`);
}

main();
