// Code-block folding: tall VitePress code blocks are collapsed by default with
// a fade-out overlay and a toggle, so pages stay scannable. The client scans
// the rendered content after each page update and leaves short blocks alone.
import { onContentUpdated } from 'vitepress';
import { onMounted } from 'vue';

const CODE_BLOCK_SELECTOR = '.vp-doc div[class*="language-"]';
const VISIBLE_LINES = 8;
const CHEVRON =
    '<svg class="osbtk-code-fold-chevron" viewBox="0 0 16 16" width="14" height="14" aria-hidden="true"><path d="m3.5 6.25 4.5 4.5 4.5-4.5" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"/></svg>';

function codeLineCount(pre: HTMLElement): number {
    const lines = pre.querySelectorAll('.line').length;
    if (lines > 0) return lines;
    return Math.max(1, (pre.textContent ?? '').replace(/\n$/, '').split('\n').length);
}

function enhanceCodeBlock(block: HTMLElement): void {
    if (block.dataset.osbtkCodeFold !== undefined) return;
    const pre = block.querySelector(':scope > pre');
    if (!(pre instanceof HTMLElement)) return;
    if (codeLineCount(pre) <= VISIBLE_LINES) return;

    block.dataset.osbtkCodeFold = 'true';
    block.classList.add('osbtk-code-foldable');

    const button = document.createElement('button');
    button.type = 'button';
    button.className = 'osbtk-code-fold-toggle';
    button.setAttribute('aria-expanded', 'false');
    button.innerHTML = `<span class="osbtk-code-fold-label">Show all</span>${CHEVRON}`;

    const label = button.querySelector<HTMLElement>('.osbtk-code-fold-label');
    button.addEventListener('click', () => {
        const expanded = block.classList.toggle('osbtk-code-expanded');
        button.setAttribute('aria-expanded', String(expanded));
        if (label) label.textContent = expanded ? 'Show less' : 'Show all';
    });

    block.append(button);
}

function enhanceCodeBlocks(): void {
    if (typeof document === 'undefined') return;
    for (const block of document.querySelectorAll<HTMLElement>(CODE_BLOCK_SELECTOR)) {
        enhanceCodeBlock(block);
    }
}

export function setupCodeBlockFolding(): void {
    if (typeof window === 'undefined') return;
    onContentUpdated(enhanceCodeBlocks);
    onMounted(() => requestAnimationFrame(enhanceCodeBlocks));
}
