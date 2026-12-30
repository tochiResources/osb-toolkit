/**
 * GitHub links for repository paths mentioned in generated documentation.
 */

const repoBase = 'https://github.com/tochiResources/osb-toolkit';

export const repoBlob = `${repoBase}/blob/dev`;
export const repoTree = `${repoBase}/tree/dev`;

const repoPathPattern =
    /(?:\.github|artifacts|crates|docs|examples|fixtures|packages|scripts|tests)\/[\w./@-]+/y;

/** Whether `path` looks like a repository path that can be linked. */
export function isRepoPath(path: string): boolean {
    return (
        /^(?:\.github|artifacts|crates|docs|examples|fixtures|packages|scripts|tests)\//.test(
            path
        ) && !/[<>{}*]/.test(path)
    );
}

/** GitHub URL for a repository path. */
export function repoUrl(path: string): string {
    return `${repoBlob}/${path.replace(/^\.\//, '')}`;
}

function matchRepoPathAt(text: string, index: number): string | undefined {
    if (index > 0 && /[\w./@-]/.test(text[index - 1]!)) return undefined;
    repoPathPattern.lastIndex = index;
    const match = repoPathPattern.exec(text);
    if (!match) return undefined;
    let path = match[0];
    while (/[.,;:]$/.test(path)) path = path.slice(0, -1);
    if (!isRepoPath(path)) return undefined;
    const next = text[index + path.length];
    if (next && /[<>{}*]/.test(next)) return undefined;
    return path;
}

/**
 * Turn inline-code or bare repository paths outside code fences and existing
 * Markdown links into GitHub repository links.
 */
export function linkifyRepoPaths(markdown: string): string {
    const lines = markdown.replace(/\r\n/g, '\n').split('\n');
    const out: string[] = [];
    let fence: string | undefined;
    for (const line of lines) {
        const marker = /^\s*(`{3,}|~{3,})/.exec(line);
        if (marker) {
            const token = marker[1]!;
            if (!fence) fence = token;
            else if (token[0] === fence[0] && token.length >= fence.length) fence = undefined;
            out.push(line);
            continue;
        }
        if (fence) {
            out.push(line);
            continue;
        }
        out.push(linkifyLine(line));
    }
    return out.join('\n');
}

function linkifyLine(line: string): string {
    let result = '';
    let index = 0;
    while (index < line.length) {
        // Leave existing Markdown links untouched.
        if (line[index] === '[') {
            const link = /^\[[^\]]*\]\([^)]*\)/.exec(line.slice(index));
            if (link) {
                result += link[0];
                index += link[0].length;
                continue;
            }
        }
        // Link a repository path inside an inline code span.
        if (line[index] === '`') {
            let end = index + 1;
            while (end < line.length && line[end] !== '`') end++;
            if (end < line.length) {
                const token = line.slice(index, end + 1);
                const inner = line.slice(index + 1, end).trim();
                if (!/\s/.test(inner) && isRepoPath(inner)) {
                    result += `[${token}](${repoUrl(inner)})`;
                    index = end + 1;
                    continue;
                }
            }
        }
        const path = matchRepoPathAt(line, index);
        if (path) {
            result += `[${path}](${repoUrl(path)})`;
            index += path.length;
            continue;
        }
        result += line[index]!;
        index++;
    }
    return result;
}
