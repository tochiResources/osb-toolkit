import {
    clientSegments,
    modelSegments,
    relativeSpecifier,
    tagCategory,
    tagSection,
} from '../../layout';
import { targets } from '../../shared';
import {
    ancestorsOf,
    clear,
    clientName,
    commandValueNames,
    isValueTag,
    jsdoc,
    operationSummary,
    optionFor,
    optionsDescription,
    orderedProperties,
    osbClientResultInfo,
    overloadSets,
    ownOperations,
    parameterDescription,
    parentOf,
    readContract,
    restParamName,
    runtimeTags,
    runtimeValueTags,
    syntheticClientTags,
    tagConstants,
    valueModelName,
    valueRequestBinding,
} from '../shared';
import type { Contract, Operation, OptionModel, OptionProperty, TagConstant } from '../shared';
export function tsSpriteExtras(): string {
    const point = '{ x: number; y: number }';
    const color = '{ r: number; g: number; b: number; a: number }';
    const doc = (text: string) => `    /**\n     * ${text}\n     */\n`;
    const scalarRaw = (name: string, kind: string): string => {
        const d = doc(`Adds a \`${kind}\` command with scalar start/end values.`);
        return `${d}    ${name}(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): void;
${d}    ${name}(startTime: number, endTime: number, start: number, end: number): void;
${d}    ${name}(time: number, value: number): void;
${d}    ${name}(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: '${kind}', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }`;
    };
    const scalar = (name: string, kind: string) =>
        tsRenameCommandParams(scalarRaw(name, kind), name);
    const vectorRaw = (name: string, kind: string): string => {
        const d = doc(`Adds a \`${kind}\` command with vector start/end values.`);
        return `${d}    ${name}(easing: CommandEasing, startTime: number, endTime: number, start: ${point}, end: ${point}): void;
${d}    ${name}(startTime: number, endTime: number, start: ${point}, end: ${point}): void;
${d}    ${name}(time: number, value: ${point}): void;
${d}    ${name}(a: CommandEasing | number, b: number | ${point}, c?: number | ${point}, d?: ${point}, e?: ${point}): void {
        if (isCommandEasing(a)) {
            this.command({ kind: '${kind}', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as ${point} }, end: { kind: 'vector2', value: e as ${point} } });
        } else if (d !== undefined) {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as ${point} }, end: { kind: 'vector2', value: d as ${point} } });
        } else {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as ${point} }, end: { kind: 'vector2', value: b as ${point} } });
        }
    }`;
    };
    const vector = (name: string, kind: string) =>
        tsRenameCommandParams(vectorRaw(name, kind), name);
    const rgbaRaw = (name: string, kind: string): string => {
        const d = doc(`Adds a \`${kind}\` command with color start/end values.`);
        return `${d}    ${name}(easing: CommandEasing, startTime: number, endTime: number, start: ${color}, end: ${color}): void;
${d}    ${name}(startTime: number, endTime: number, start: ${color}, end: ${color}): void;
${d}    ${name}(time: number, value: ${color}): void;
${d}    ${name}(a: CommandEasing | number, b: number | ${color}, c?: number | ${color}, d?: ${color}, e?: ${color}): void {
        if (isCommandEasing(a)) {
            this.command({ kind: '${kind}', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as ${color} }, end: { kind: 'color', value: e as ${color} } });
        } else if (d !== undefined) {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as ${color} }, end: { kind: 'color', value: d as ${color} } });
        } else {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as ${color} }, end: { kind: 'color', value: b as ${color} } });
        }
    }`;
    };
    const rgba = (name: string, kind: string) => tsRenameCommandParams(rgbaRaw(name, kind), name);
    const parameter = (name: string, parameter: string): string => {
        const d = doc(`Adds a \`${parameter}\` parameter command.`);
        return `${d}    ${name}(startTime: number, endTime: number): void;
${d}    ${name}(time: number): void;
${d}    ${name}(a: number, b?: number): void {
        this.command({
            kind: 'parameter',
            parameter: '${parameter}' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }`;
    };
    const axisVectorRaw = (
        name: string,
        kind: string,
        axis: 'x' | 'y',
        otherValue: number
    ): string => {
        const d = doc(`Adds a \`${kind}\` command on the ${axis.toUpperCase()} axis.`);
        const pointExpr = `(v: number) => ({ x: ${axis === 'x' ? 'v' : String(otherValue)}, y: ${axis === 'y' ? 'v' : String(otherValue)} })`;
        return `${d}    ${name}(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): void;
${d}    ${name}(startTime: number, endTime: number, start: number, end: number): void;
${d}    ${name}(time: number, value: number): void;
${d}    ${name}(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        const point = ${pointExpr};
        if (isCommandEasing(a)) {
            this.command({ kind: '${kind}', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (d !== undefined) {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            this.command({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }`;
    };
    const axisVector = (name: string, kind: string, axis: 'x' | 'y', otherValue: number) =>
        tsRenameCommandParams(axisVectorRaw(name, kind, axis, otherValue), name);
    const simple = (signature: string, summary: string, body: string): string =>
        `${doc(summary)}    ${signature} {\n${body}\n    }`;
    return [
        scalar('moveX', 'moveX'),
        scalar('moveY', 'moveY'),
        scalar('scale', 'scale'),
        scalar('scaleX', 'scale'),
        scalar('scaleY', 'scale'),
        scalar('rotate', 'rotate'),
        scalar('rotateX', 'rotate'),
        scalar('rotateY', 'rotate'),
        scalar('fade', 'fade'),
        vector('move', 'move'),
        vector('scaleVec', 'scaleVec'),
        axisVector('anchorX', 'anchor', 'x', 0),
        axisVector('anchorY', 'anchor', 'y', 0),
        vector('anchor', 'anchor'),
        rgba('color', 'color'),
        rgba('colorHsb', 'colorHsb'),
        parameter('additive', 'Additive'),
        parameter('flipH', 'FlipHorizontal'),
        parameter('flipV', 'FlipVertical'),
        simple(
            'parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType): void',
            'Adds a parameter command with an explicit parameter kind.',
            "        this.command({ kind: 'parameter', parameter, startTime, endTime, easing, start: { kind: 'scalar', value: 1 }, end: { kind: 'scalar', value: 1 } });"
        ),
        simple(
            'positionXAt(time: number): number',
            'The sprite X position at `time`.',
            '        return (this.stateAt(time)).position.x;'
        ),
        simple(
            'positionYAt(time: number): number',
            'The sprite Y position at `time`.',
            '        return (this.stateAt(time)).position.y;'
        ),
        simple(
            'scaleXAt(time: number): number',
            'The sprite X scale at `time`.',
            '        return (this.stateAt(time)).scale.x;'
        ),
        simple(
            'scaleYAt(time: number): number',
            'The sprite Y scale at `time`.',
            '        return (this.stateAt(time)).scale.y;'
        ),
        simple(
            'rotationXAt(time: number): number',
            'The sprite rotation at `time` in radians.',
            '        return (this.stateAt(time)).rotation;'
        ),
        simple(
            'rotationYAt(time: number): number',
            'The sprite rotation at `time` in radians.',
            '        return (this.stateAt(time)).rotation;'
        ),
        simple(
            'anchorXAt(time: number): number',
            'The sprite X anchor offset at `time`.',
            '        return (this.stateAt(time)).anchor.x;'
        ),
        simple(
            'anchorYAt(time: number): number',
            'The sprite Y anchor offset at `time`.',
            '        return (this.stateAt(time)).anchor.y;'
        ),
        simple(
            `positionAt(time: number): ${point}`,
            'The sprite position at `time`.',
            '        return (this.stateAt(time)).position;'
        ),
        simple(
            `scaleAt(time: number): ${point}`,
            'The sprite scale at `time`.',
            '        return (this.stateAt(time)).scale;'
        ),
        simple(
            'rotationAt(time: number): number',
            'The sprite rotation at `time` in radians.',
            '        return (this.stateAt(time)).rotation;'
        ),
        simple(
            'opacityAt(time: number): number',
            'The sprite opacity at `time`.',
            '        return (this.stateAt(time)).opacity;'
        ),
        simple(
            `colorAt(time: number): ${color}`,
            'The sprite color at `time`.',
            '        return (this.stateAt(time)).color;'
        ),
        simple(
            'additiveAt(time: number): boolean',
            'Whether the sprite is additive at `time`.',
            '        return (this.stateAt(time)).additive;'
        ),
        simple(
            'flipHAt(time: number): boolean',
            'Whether the sprite is horizontally flipped at `time`.',
            '        return (this.stateAt(time)).flipH;'
        ),
        simple(
            'flipVAt(time: number): boolean',
            'Whether the sprite is vertically flipped at `time`.',
            '        return (this.stateAt(time)).flipV;'
        ),
        simple(
            `anchorAt(time: number): ${point}`,
            'The sprite origin anchor offset at `time`.',
            '        return (this.stateAt(time)).anchor;'
        ),
        simple(
            `setAnchor(anchor: ${point}): void`,
            'Sets the sprite origin anchor offset from time zero.',
            '        this.anchor(0, anchor);'
        ),
    ].join('\n\n');
}

/** Renames the value parameters of a sprite command helper's overload signatures. */
function tsRenameCommandParams(text: string, name: string): string {
    const names = commandValueNames(name);
    return text
        .split('\n')
        .map(line =>
            /^\s+\w+\((?!a: )/.test(line)
                ? line
                      .replace(/\bstart(?=: )/, names.start)
                      .replace(/\bend(?=: )/, names.end)
                      .replace(/\bvalue(?=: )/, names.single)
                : line
        )
        .join('\n');
}
