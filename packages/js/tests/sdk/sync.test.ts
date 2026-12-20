import { describe, expect, it } from 'vitest';

import { ErrorCode, TochiResError } from '@tochii/errors';

import { Generator, OsbEasing, OsbOrigin, ResponseError, client } from '../../src/index';

describe('@tochii/osb-sdk-js synchronous client methods', () => {
  it('drives runtime storyboard clients synchronously', () => {
    const sb = new Generator();
    try {
      const layer = sb.getLayerSync('Foreground');
      const sprite = layer.createSpriteSync('sb/dot.png', OsbOrigin.Centre, {
        x: 320,
        y: 240,
      });
      sprite.moveSync(OsbEasing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 100, y: 0 });
      sprite.fadeSync(0, 1000, 0, 1);
      sprite.setAnchorSync({ x: 2, y: 4 });

      expect(sprite.positionXAtSync(500)).not.toBeInstanceOf(Promise);
      expect(sprite.commandStatsSync().commandCount).toBe(3);
      expect(sprite.anchorAtSync(0)).toEqual({ x: 2, y: 4 });
      expect(sprite.stateAtSync(500).position.x).toBeGreaterThan(0);
      const storyboard = sb.generateSync({});
      expect(storyboard.layers.length).toBeGreaterThan(0);
      expect(sprite.clearAllCommandsSync()).toBe(true);
    } finally {
      sb.dispose();
    }
  });

  it('drives stateless clients synchronously and keeps async-only media operations async', async () => {
    expect(client.engine.versionSync()).toBe(await client.engine.version());
    expect(client.vector2.addSync({ x: 1, y: 2 }, { x: 3, y: 4 })).toEqual({ x: 4, y: 6 });
    expect(client.media.toolsSync()).toBeTypeOf('object');
    expect((client.media as unknown as Record<string, unknown>).infoSync).toBeUndefined();
    expect(
      (client.media as unknown as Record<string, unknown>).exportStoryboardVideoSync
    ).toBeUndefined();
    const exported = client.io.exportOsbSync({
      text: 'osu file format v14\n\n[Events]\nSprite,Foreground,Centre,"sb/dot.png",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n',
      exportSettings: {
        useFloatForMove: false,
        useFloatForTime: false,
        numberPrecision: 1,
      },
    });
    expect(exported).toContain('M,0,0,100,11,20,30,41');
  });

  it('raises typed errors from synchronous bridge failures', () => {
    const sb = new Generator();
    try {
      const audio = sb.createAudioSync();
      let error: unknown;
      try {
        audio.fftSync({ path: 'does-not-exist.wav' });
      } catch (caught) {
        error = caught;
      }
      expect(error).toBeInstanceOf(TochiResError);
      expect(error).toBeInstanceOf(ResponseError);
      expect(error).toMatchObject({
        code: ErrorCode.ApiBadRequest,
        category: 'api',
        name: 'ResponseError',
      });
    } finally {
      sb.dispose();
    }
  });
});
