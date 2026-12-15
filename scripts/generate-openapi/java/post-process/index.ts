export { protectTransport as protectJavaTransport } from './accessors';
export { emitJavaClient } from '../../osb_client';

import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';

/** Adds `CubicBezierEasing(x1, y1, x2, y2, amplify?)` constructors. */
export function addCubicBezierConstructors(modelDir: string): void {
  const path = join(modelDir, 'CubicBezierEasing.java');
  let text: string;
  try {
    text = readFileSync(path, 'utf8');
  } catch {
    return;
  }
  if (text.includes('public CubicBezierEasing(Double x1')) return;
  const marker = '  public CubicBezierEasing() {\n  }';
  if (!text.includes(marker)) return;
  const constructors = `  public CubicBezierEasing() {
  }

  /**
   * Creates a cubic-bezier easing from its control points.
   *
   * @param x1 The first control point's x coordinate.
   * @param y1 The first control point's y coordinate.
   * @param x2 The second control point's x coordinate.
   * @param y2 The second control point's y coordinate.
   */
  public CubicBezierEasing(Double x1, Double y1, Double x2, Double y2) {
    this(x1, y1, x2, y2, null);
  }

  /**
   * Creates a cubic-bezier easing from its control points and amplification.
   *
   * @param x1 The first control point's x coordinate.
   * @param y1 The first control point's y coordinate.
   * @param x2 The second control point's x coordinate.
   * @param y2 The second control point's y coordinate.
   * @param amplify The optional amplification scalar.
   */
  public CubicBezierEasing(Double x1, Double y1, Double x2, Double y2, Double amplify) {
    this.x1 = x1;
    this.y1 = y1;
    this.x2 = x2;
    this.y2 = y2;
    this.amplify = amplify;
  }`;
  text = text.replace(marker, constructors, 1);
  writeFileSync(path, text, 'utf8');
}
