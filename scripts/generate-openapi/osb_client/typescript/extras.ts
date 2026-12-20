import { commandValueNames } from '../shared';

export function tsSpriteExtras(sync = false): string {
  const point = '{ x: number; y: number }';
  const color = '{ r: number; g: number; b: number; a: number }';
  const suffix = sync ? 'Sync' : '';
  const asyncPrefix = sync ? '' : 'async ';
  const waited = sync ? '' : 'await ';
  const returns = (type: string) => (sync ? type : `Promise<${type}>`);
  const doc = (text: string) => {
    const lines = ['    /**', `     * ${text}`];
    if (sync) lines.push('     *', '     * Synchronous variant.');
    lines.push('     */');
    return `${lines.join('\n')}\n`;
  };
  const scalar = (name: string, kind: string): string => {
    const method = `${name}${suffix}`;
    const names = commandValueNames(name);
    const d = doc(`Adds a \`${kind}\` command with scalar start/end values.`);
    return `${d}    ${asyncPrefix}${method}(easing: CommandEasing, startTime: number, endTime: number, ${names.start}: number, ${names.end}: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(startTime: number, endTime: number, ${names.start}: number, ${names.end}: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(time: number, ${names.single}: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): ${returns('void')} {
        if (isCommandEasing(a)) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }`;
  };
  const vector = (name: string, kind: string): string => {
    const method = `${name}${suffix}`;
    const names = commandValueNames(name);
    const d = doc(`Adds a \`${kind}\` command with vector start/end values.`);
    return `${d}    ${asyncPrefix}${method}(easing: CommandEasing, startTime: number, endTime: number, ${names.start}: ${point}, ${names.end}: ${point}): ${returns('void')};
${d}    ${asyncPrefix}${method}(startTime: number, endTime: number, ${names.start}: ${point}, ${names.end}: ${point}): ${returns('void')};
${d}    ${asyncPrefix}${method}(time: number, ${names.single}: ${point}): ${returns('void')};
${d}    ${asyncPrefix}${method}(a: CommandEasing | number, b: number | ${point}, c?: number | ${point}, d?: ${point}, e?: ${point}): ${returns('void')} {
        if (isCommandEasing(a)) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as ${point} }, end: { kind: 'vector2', value: e as ${point} } });
        } else if (e !== undefined) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as ${point} }, end: { kind: 'vector2', value: d as ${point} } });
        } else {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as ${point} }, end: { kind: 'vector2', value: b as ${point} } });
        }
    }`;
  };
  const rgba = (name: string, kind: string): string => {
    const method = `${name}${suffix}`;
    const names = commandValueNames(name);
    const d = doc(`Adds a \`${kind}\` command with color start/end values.`);
    return `${d}    ${asyncPrefix}${method}(easing: CommandEasing, startTime: number, endTime: number, ${names.start}: ${color}, ${names.end}: ${color}): ${returns('void')};
${d}    ${asyncPrefix}${method}(startTime: number, endTime: number, ${names.start}: ${color}, ${names.end}: ${color}): ${returns('void')};
${d}    ${asyncPrefix}${method}(time: number, ${names.single}: ${color}): ${returns('void')};
${d}    ${asyncPrefix}${method}(a: CommandEasing | number, b: number | ${color}, c?: number | ${color}, d?: ${color}, e?: ${color}): ${returns('void')} {
        if (isCommandEasing(a)) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as ${color} }, end: { kind: 'color', value: e as ${color} } });
        } else if (e !== undefined) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as ${color} }, end: { kind: 'color', value: d as ${color} } });
        } else {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as ${color} }, end: { kind: 'color', value: b as ${color} } });
        }
    }`;
  };
  const parameter = (name: string, parameterKind: string): string => {
    const method = `${name}${suffix}`;
    const d = doc(`Adds a \`${parameterKind}\` parameter command.`);
    return `${d}    ${asyncPrefix}${method}(startTime: number, endTime: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(time: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(a: number, b?: number): ${returns('void')} {
        ${waited}this.command${suffix}({
            kind: 'parameter',
            parameter: '${parameterKind}' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }`;
  };
  const axisVector = (name: string, kind: string, axis: 'x' | 'y', otherValue: number): string => {
    const method = `${name}${suffix}`;
    const names = commandValueNames(name);
    const d = doc(`Adds a \`${kind}\` command on the ${axis.toUpperCase()} axis.`);
    const pointExpr = `(v: number) => ({ x: ${axis === 'x' ? 'v' : String(otherValue)}, y: ${axis === 'y' ? 'v' : String(otherValue)} })`;
    return `${d}    ${asyncPrefix}${method}(easing: CommandEasing, startTime: number, endTime: number, ${names.start}: number, ${names.end}: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(startTime: number, endTime: number, ${names.start}: number, ${names.end}: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(time: number, ${names.single}: number): ${returns('void')};
${d}    ${asyncPrefix}${method}(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): ${returns('void')} {
        const point = ${pointExpr};
        if (isCommandEasing(a)) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (e !== undefined) {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            ${waited}this.command${suffix}({ kind: '${kind}', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }`;
  };
  const simple = (
    name: string,
    params: string,
    summary: string,
    body: string,
    resultType: string
  ): string =>
    `${doc(summary)}    ${asyncPrefix}${name}${suffix}(${params}): ${returns(resultType)} {\n${body}\n    }`;
  const state = (property: string) =>
    `        return (${waited}this.stateAt${suffix}(time)).${property};`;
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
      'parameter',
      'easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType',
      'Adds a parameter command with an explicit parameter kind.',
      `        ${waited}this.command${suffix}({ kind: 'parameter', parameter, startTime, endTime, easing, start: { kind: 'scalar', value: 1 }, end: { kind: 'scalar', value: 1 } });`,
      'void'
    ),
    simple(
      'positionXAt',
      'time: number',
      'The sprite X position at `time`.',
      state('position.x'),
      'number'
    ),
    simple(
      'positionYAt',
      'time: number',
      'The sprite Y position at `time`.',
      state('position.y'),
      'number'
    ),
    simple('scaleXAt', 'time: number', 'The sprite X scale at `time`.', state('scale.x'), 'number'),
    simple('scaleYAt', 'time: number', 'The sprite Y scale at `time`.', state('scale.y'), 'number'),
    simple(
      'rotationXAt',
      'time: number',
      'The sprite rotation at `time` in radians.',
      state('rotation'),
      'number'
    ),
    simple(
      'rotationYAt',
      'time: number',
      'The sprite rotation at `time` in radians.',
      state('rotation'),
      'number'
    ),
    simple(
      'anchorXAt',
      'time: number',
      'The sprite X anchor offset at `time`.',
      state('anchor.x'),
      'number'
    ),
    simple(
      'anchorYAt',
      'time: number',
      'The sprite Y anchor offset at `time`.',
      state('anchor.y'),
      'number'
    ),
    simple(
      'positionAt',
      'time: number',
      'The sprite position at `time`.',
      state('position'),
      point
    ),
    simple('scaleAt', 'time: number', 'The sprite scale at `time`.', state('scale'), point),
    simple(
      'rotationAt',
      'time: number',
      'The sprite rotation at `time` in radians.',
      state('rotation'),
      'number'
    ),
    simple(
      'opacityAt',
      'time: number',
      'The sprite opacity at `time`.',
      state('opacity'),
      'number'
    ),
    simple('colorAt', 'time: number', 'The sprite color at `time`.', state('color'), color),
    simple(
      'additiveAt',
      'time: number',
      'Whether the sprite is additive at `time`.',
      state('additive'),
      'boolean'
    ),
    simple(
      'flipHAt',
      'time: number',
      'Whether the sprite is horizontally flipped at `time`.',
      state('flipH'),
      'boolean'
    ),
    simple(
      'flipVAt',
      'time: number',
      'Whether the sprite is vertically flipped at `time`.',
      state('flipV'),
      'boolean'
    ),
    simple(
      'anchorAt',
      'time: number',
      'The sprite origin anchor offset at `time`.',
      state('anchor'),
      point
    ),
    simple(
      'setAnchor',
      `anchor: ${point}`,
      'Sets the sprite origin anchor offset from time zero.',
      `        ${waited}this.anchor${suffix}(0, anchor);`,
      'void'
    ),
  ].join('\n\n');
}
