// Live (2D) storyboard effects for the Angelic Layer pipeline.

import {
  type Generator,
  type HitObject,
  type Layer,
  OsbEasing,
  OsbOrigin,
} from '@tochii/osb-sdk-js';

import type { ParticleOptions } from './beatmap';
import {
  BITMAP,
  COLOR,
  type Color,
  HEIGHT,
  INT_BEAT,
  WIDTH,
  AUDIO_DURATION,
  BEAT,
  clamp,
  deg,
  hslToRgb,
  inScreenBounds,
  lerp,
  rgbToHsl,
  ri,
  rnd,
  seedRng,
  type Vec2,
} from './core';

/** Authors the main background, overlays, smoke, god rays and flares. */
export async function authorMain(generator: Generator): Promise<void> {
  seedRng(0);
  const layer = (name: string, osbLayer: 'Background' | 'Foreground' | 'Overlay') =>
    generator.getLayer(name, osbLayer);

  const mainLayer = await layer('main', 'Background');
  const centered = await mainLayer.createSprite('centered.jpg', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await centered.fade(0, 0);

  const introStart = 885;
  const introStart2 = 26340;
  const introEnd = 59067;
  const outroStart = 291795;
  const outroEnd = 320885;
  const kiaiStart = 204522;
  const kiaiEnd = 233613;
  const kiaiEnd2 = 262704;
  const fadeTime = 200;
  const smokeCount = 100;
  const smokeSize = 0.5;
  const godraysWidth = 640;
  const godraysAngle = 10;
  const vignetteOpacity = 0.5;

  const background = async (start: number, end: number, opacity = 1, fadeOut = true) => {
    const sprite = await (
      await layer('bg', 'Background')
    ).createSprite('sb/bg.jpg', OsbOrigin.Centre, {
      x: 320,
      y: 240,
    });
    const scale = HEIGHT / 1080;
    const realFadeTime = fadeOut ? fadeTime : 0;
    await sprite.fade(start, opacity);
    await sprite.fade(end, end + realFadeTime, opacity, 0);
    await sprite.scale(start, scale);
  };
  const girl = async (
    start: number,
    end: number,
    opacity = 1,
    fadeIn = 0,
    layerName = 'girl',
    fadeOut = true
  ) => {
    const sprite = await (
      await layer(layerName, layerName === 'girl' ? 'Foreground' : 'Background')
    ).createSprite('sb/girl_faded.png', OsbOrigin.BottomCentre, { x: 0, y: 0 });
    const scale = (HEIGHT / 901) * 0.88;
    const realFadeTime = fadeOut ? fadeTime : 0;
    await sprite.fade(start, start + fadeIn, 0, opacity);
    await sprite.fade(end, end + realFadeTime, opacity, 0);
    await sprite.scale(start, scale);
    await sprite.move(start, { x: 350, y: 480 });
  };
  const lightFlareCenter = async (
    start: number,
    end: number,
    opacity = 0.3,
    fadeIn = 0,
    scale = 1,
    flicker = false,
    flickerIntensity = 1.5,
    fadeOut = true
  ) => {
    const sprite = await (
      await layer('flare center', 'Foreground')
    ).createSprite('sb/flare1.jpg', OsbOrigin.Centre, { x: 0, y: 0 });
    const realFadeTime = fadeOut ? fadeTime : 0;
    await sprite.additive(start, end + realFadeTime);
    await sprite.rotate(start, end, 0, Math.PI * 2);
    if (flicker) {
      const flickerEnd = end - fadeTime > 319295 ? 319295 : end - fadeTime;
      for (let time = start; time < flickerEnd; time += INT_BEAT) {
        await sprite.fade(time, time + INT_BEAT, opacity, opacity / flickerIntensity);
      }
      await sprite.fade(end - fadeTime, end, opacity, 0);
    } else {
      await sprite.fade(start, start + fadeIn, 0, opacity);
      await sprite.fade(end, end + realFadeTime, opacity, 0);
    }
    await sprite.scale(start, scale);
    await sprite.move(start, { x: 320, y: 200 });
  };
  const lightFlareHighlight = async (start: number, end: number) => {
    const opacity = 0.8;
    const length = end - start;
    const loopCount = Math.max(1, Math.floor(length / BEAT));
    const sprite = await (
      await layer('flare highlight', 'Overlay')
    ).createSprite('sb/flare2.jpg', OsbOrigin.Centre, { x: 0, y: 0 });
    await sprite.additive(start, end);
    await sprite.startLoopGroup(start, loopCount);
    await sprite.fade(0, BEAT, opacity, opacity * 0.4);
    await sprite.endGroup();
    await sprite.scale(start, 1.5);
    await sprite.move(start, { x: 320, y: 450 });
  };
  const smoke = async (
    start: number,
    end: number,
    cloudCount: number,
    divider: number,
    scale: number,
    opacity = 1,
    layerName = 'smoke bottom'
  ) => {
    const duration = end - start;
    const target = await layer(layerName, layerName === 'smoke top' ? 'Overlay' : 'Background');
    for (let index = 0; index < cloudCount; index++) {
      const randomFade = rnd(0.05, 0.2) * opacity;
      const randomizeScale = rnd(0.8, 1.5);
      const randomStartTime = ri(start, start + Math.floor(duration / 2));
      const randomEndTime = ri(
        randomStartTime + 10000,
        randomStartTime + 10000 + Math.floor(duration / divider)
      );
      const sprite = await target.createSprite(`sb/smoke/s${ri(0, 8)}.png`, OsbOrigin.Centre, {
        x: 0,
        y: 0,
      });
      await sprite.additive(randomStartTime, randomEndTime);
      await sprite.color(randomStartTime, COLOR.smoke);
      await sprite.scale(randomStartTime, scale * randomizeScale);
      await sprite.fade(randomStartTime, randomStartTime + 2000, 0, randomFade);
      if (randomEndTime < end)
        await sprite.fade(randomEndTime - 2000, randomEndTime, randomFade, 0);
      else await sprite.fade(end, end + 1000, randomFade, 0);
      const y = ri(300, 500);
      await sprite.move(
        randomStartTime,
        randomEndTime,
        { x: ri(-107, 747), y },
        { x: ri(-107, 747), y }
      );
    }
  };
  const vignette = async (start: number, end: number, fadeInTime: number, fadeOutTime: number) => {
    const sprite = await (
      await layer('vignette', 'Overlay')
    ).createSprite('sb/vignette.png', OsbOrigin.Centre, { x: 320, y: 240 });
    await sprite.fade(start, start + fadeInTime, 0, vignetteOpacity);
    await sprite.fade(end - fadeOutTime, end, vignetteOpacity, 0);
    await sprite.scaleVec(start, { x: WIDTH / 1920, y: HEIGHT / 1080 });
  };
  const godRays = async (start: number, end: number, layerName: string) => {
    const lightCount = 4;
    const length = end - start;
    const duration = ri(8000, 16000);
    for (let index = 0; index < lightCount; index++) {
      const posX = Math.trunc(godraysWidth / lightCount);
      const posXOffset = Math.abs(854 - godraysWidth) / 2;
      const rotationStart = deg(90 + ri(-godraysAngle, godraysAngle));
      const rotationEnd = deg(90 + ri(-godraysAngle * 2, godraysAngle));
      const sprite = await (
        await layer(layerName, 'Foreground')
      ).createSprite('sb/godray.png', OsbOrigin.CentreLeft, {
        x: posXOffset + posX * index,
        y: -50,
      });
      await sprite.scaleVec(start, { x: 0.5 * 1.5, y: 1 * 1.5 });
      await sprite.additive(start, end);
      await sprite.fade(start, start + fadeTime, 0, 0.35);
      await sprite.fade(end - fadeTime, end, 0.35, 0);
      await sprite.color(start, COLOR.white);
      await sprite.startLoopGroup(start, Math.trunc(length / duration));
      await sprite.rotate(OsbEasing.InOutSine, 0, duration / 2, rotationStart, rotationEnd);
      await sprite.rotate(OsbEasing.InOutSine, duration / 2, duration, rotationEnd, rotationStart);
      await sprite.endGroup();
    }
  };

  await background(introStart, introEnd, 0.1, false);
  await background(kiaiStart, kiaiEnd2, 1);
  await background(outroStart, outroEnd, 0.1);
  await girl(introStart, introEnd, 0.3, 3000, 'girl intro', false);
  await girl(kiaiStart, kiaiEnd2);
  await girl(outroStart, outroEnd, 0.3);
  await lightFlareCenter(introStart, introEnd, 0.8, 3000, 0.5, false, 1.5, false);
  await lightFlareCenter(kiaiStart, kiaiEnd2);
  await lightFlareCenter(outroStart, outroEnd, 0.8, 0, 0.5, true);
  await lightFlareHighlight(kiaiStart, kiaiEnd);
  await smoke(introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, 'smoke top');
  await smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize * 2);
  await smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1, 'smoke top');
  await godRays(kiaiStart, kiaiEnd2, 'godrays');
  await vignette(kiaiStart, kiaiEnd2, INT_BEAT * 3, fadeTime);
  await vignette(outroStart, outroEnd, INT_BEAT * 2, fadeTime);
}

/** Authors the intro trademark logo, masks and orbiting particles. */
export async function authorTrademark(generator: Generator): Promise<void> {
  seedRng(0);
  const layer = await generator.getLayer('trademark', 'Background');
  const startTime = 0;
  const logoWidth = 258;
  const logoHeight = 120;
  const bg = await layer.createSprite('sb/trademark/p.png', OsbOrigin.Centre, { x: 320, y: 240 });
  const logo = await layer.createSprite('sb/trademark/tochi.png', OsbOrigin.Centre, {
    x: 0,
    y: 0,
  });
  const logo2 = await layer.createSprite('sb/trademark/tochi2.png', OsbOrigin.Centre, {
    x: 0,
    y: 0,
  });
  const mask = await layer.createSprite('sb/trademark/p.png', OsbOrigin.Centre, { x: 0, y: 0 });
  const mask2 = await layer.createSprite('sb/trademark/p.png', OsbOrigin.Centre, { x: 0, y: 0 });
  await layer.createSample('sb/trademark/voicetag2.ogg', startTime - 10000, 90);

  await bg.scaleVec(startTime - 10000, { x: WIDTH, y: HEIGHT });
  await bg.fade(startTime - 10000, startTime - 9000, 0, 1);
  await bg.fade(startTime - 800, startTime, 1, 0);
  const position = { x: 320, y: 240 };
  await logo2.move(startTime - 7200, position);
  await logo2.color(startTime - 7200, COLOR.black);
  await logo2.scale(OsbEasing.OutSine, startTime - 7200, startTime - 6300, 0.4, 0.5);
  await logo2.fade(startTime - 7200, startTime - 6800, 0, 0.4);
  await logo2.fade(startTime - 7200, startTime - 6300, 0.4, 0);
  await logo.move(startTime - 7200, position);
  await logo.scale(OsbEasing.OutBack, startTime - 7200, startTime - 6300, 0.6, 0.5);
  await logo.fade(startTime - 7200, startTime - 6300, 0, 1);
  await logo.fade(startTime - 1300, startTime - 800, 1, 0);

  const sTime = startTime - 9000;
  const stop = startTime - 7200;
  const particleLayer = await generator.getLayer('trademark particles', 'Background');
  for (let index = 0; index < 50; index++) {
    const sprite = await particleLayer.createSprite('sb/trademark/c.png', OsbOrigin.Centre, {
      x: 0,
      y: 0,
    });
    const radiusStart = ri(600, 854);
    const radiusEnd = ri(200, 400);
    const angle = rnd(0, Math.PI * 2);
    const startPos = {
      x: 320 + Math.cos(angle) * radiusStart,
      y: 240 + Math.sin(angle) * radiusStart,
    };
    const center = { x: 320 + Math.cos(angle), y: 240 + Math.sin(angle) };
    const endPos = {
      x: 320 + Math.cos(angle) * radiusEnd,
      y: 240 + Math.sin(angle) * radiusEnd,
    };
    const fade = rnd(0.2, 1);
    const scale = rnd(0.1, 0.5);
    const delay = ri(0, 2000);
    await sprite.scale(sTime - 1000, scale);
    await sprite.scale(sTime + delay, stop, scale, scale * rnd(1.5, 4));
    await sprite.scale(stop, scale);
    await sprite.color(sTime - 1000, COLOR.black);
    await sprite.move(OsbEasing.OutSine, sTime - 1000, sTime + delay, startPos, center);
    await sprite.move(OsbEasing.OutElastic, stop, stop + 2000, center, endPos);
    await sprite.fade(sTime - ri(500, 1000), sTime, 0, fade);
    await sprite.fade(startTime - 1300, startTime - 800, fade, 0);
    await mask.rotate(stop + 1400, deg(20));
    await mask.scaleVec(stop + 1400, { x: 30, y: logoHeight * 0.5 + 30 });
    await mask.move(
      OsbEasing.InOutExpo,
      stop + 1400,
      stop + 2900,
      { x: 320 + logoWidth / 2.7, y: 235 },
      { x: 320 - logoWidth / 2.7, y: 235 }
    );
    await mask2.rotate(stop + 2500, deg(100));
    await mask2.scaleVec(stop + 2500, { x: 30, y: logoWidth * 0.5 + 30 });
    await mask2.move(
      OsbEasing.InOutExpo,
      stop + 2500,
      stop + 4000,
      { x: 320, y: 235 - logoHeight * 0.5 },
      { x: 320, y: 235 + logoHeight * 0.5 }
    );
  }
}

/** Authors the full-screen additive pixel pulses on the beat hits. */
export async function authorPulses(generator: Generator): Promise<void> {
  seedRng(0);
  const pulsesLayer = await generator.getLayer('pulses', 'Overlay');
  const foreground = await generator.getLayer('pulses foreground', 'Foreground');
  const scale = { x: WIDTH, y: HEIGHT };
  const pulseOut = async (
    layer: Layer,
    hits: number[],
    fadeTime: number,
    fade: number,
    color: Color,
    additive = true
  ) => {
    for (const hit of hits) {
      const sprite = await layer.createSprite('sb/pixel.png', OsbOrigin.Centre, {
        x: 320,
        y: 240,
      });
      if (color.r !== 1 || color.g !== 1 || color.b !== 1) await sprite.color(hit, color);
      if (additive) await sprite.additive(hit, hit + fadeTime);
      await sprite.fade(hit, hit + fadeTime, fade, 0);
      await sprite.scaleVec(hit, scale);
    }
  };
  const pulseIn = async (
    layer: Layer,
    hits: number[],
    fadeTime: number,
    fade: number,
    color: Color,
    additive = true
  ) => {
    for (const hit of hits) {
      const sprite = await layer.createSprite('sb/pixel.png', OsbOrigin.Centre, {
        x: 320,
        y: 240,
      });
      if (color.r !== 1 || color.g !== 1 || color.b !== 1) await sprite.color(hit, color);
      if (additive) await sprite.additive(hit - fadeTime, hit);
      await sprite.fade(hit - fadeTime, hit, 0, fade);
      await sprite.scaleVec(hit, scale);
    }
  };
  await pulseOut(
    pulsesLayer,
    [73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795],
    1000,
    0.35,
    COLOR.antiqueWhite
  );
  await pulseIn(pulsesLayer, [117249], 500, 0.35, COLOR.antiqueWhite);
  await pulseOut(pulsesLayer, [117249], 3000, 0.35, COLOR.antiqueWhite);
  await pulseOut(pulsesLayer, [175431], 5000, 0.15, COLOR.antiqueWhite);
  await pulseOut(pulsesLayer, [189976], 5000, 0.05, COLOR.antiqueWhite);
  await pulseIn(foreground, [59067], INT_BEAT * 4, 1, COLOR.white, false);
  await pulseOut(foreground, [59067], INT_BEAT * 4, 0.35, COLOR.antiqueWhite);
  await pulseIn(foreground, [204522], INT_BEAT * 4, 1, COLOR.white, false);
  await pulseOut(foreground, [204522], INT_BEAT * 3, 1, COLOR.white, false);
  await pulseOut(pulsesLayer, [204522], INT_BEAT * 3, 0.35, COLOR.antiqueWhite);
}

/** Authors one looping 2D particle effect with visibility culling. */
export async function authorParticleEffect(
  generator: Generator,
  seed: number | null,
  start: number,
  end: number,
  options: ParticleOptions
): Promise<void> {
  if (seed !== null) seedRng(seed);
  end = Math.min(end, AUDIO_DURATION);
  start = Math.min(start, end);
  const duration = end - start;
  const loopCount = Math.max(1, Math.floor(duration / options.lifetime));
  const layer = await generator.getLayer(options.layerName, options.osbLayer);
  for (let index = 0; index < options.particleCount; index++) {
    const spawnAngle = rnd(0, Math.PI * 2);
    const spawnDistance = options.spawnSpread * Math.sqrt(rnd(0, 1));
    const speed = options.varyingSpeed ? options.speed * rnd(0.5, 1.5) : options.speed;
    const moveAngle = deg(options.angle + rnd(-options.angleSpread, options.angleSpread) * 0.5);
    const moveDistance = speed * options.lifetime * 0.001;
    const spriteRotation = moveAngle + deg(options.rotation);
    const startPosition = {
      x: options.spawnOrigin.x + Math.cos(spawnAngle) * spawnDistance,
      y: options.spawnOrigin.y + Math.sin(spawnAngle) * spawnDistance,
    };
    const endPositionReal = {
      x: startPosition.x + Math.cos(moveAngle) * moveDistance,
      y: startPosition.y + Math.sin(moveAngle) * moveDistance,
    };
    const endPosition = {
      x: endPositionReal.x,
      y: clamp(endPositionReal.y, options.cutoffAtY, 1000),
    };
    const loopDuration = duration / loopCount;
    const startTime = start + (index * loopDuration) / options.particleCount;
    const endTime = startTime + loopDuration * loopCount;
    let scale: Vec2;
    if (options.feather) {
      scale = {
        x: options.scale.x * rnd(0.5, 1.5),
        y: options.scale.y * rnd(0.5, 1.5),
      };
    } else {
      const shift = rnd(0.5, 1.2);
      scale = { x: options.scale.x * shift, y: options.scale.y * shift };
    }
    const featherIndex = options.feather ? ri(1, 4) : 0;
    const flipH = options.feather ? ri(0, 20) : 0;
    const path = options.feather ? `sb/feather/feather${featherIndex}.png` : options.path;
    const bitmap = BITMAP[path as keyof typeof BITMAP]!;
    if (
      !inScreenBounds(
        bitmap,
        startPosition,
        endPosition,
        spriteRotation,
        scale,
        options.origin,
        loopDuration
      )
    ) {
      continue;
    }
    let color = options.color;
    if (options.colorVariance > 0) {
      const variance = clamp(options.colorVariance, 0, 1);
      const [h, s, l] = rgbToHsl(color);
      const sMin = Math.max(0, s - variance * 0.5);
      const sMax = Math.min(sMin + variance, 1);
      const vMin = Math.max(0, l - variance * 0.5);
      const vMax = Math.min(vMin + variance, 1);
      color = hslToRgb(h, rnd(sMin, sMax), rnd(vMin, vMax), color.a);
    }
    const sprite = await layer.createSprite(path, options.origin, { x: 0, y: 0 });
    if (options.feather) {
      if (spriteRotation !== 0) {
        await sprite.rotate(
          startTime,
          endTime,
          rnd(-spriteRotation, spriteRotation),
          rnd(-spriteRotation, spriteRotation)
        );
      }
    } else if (spriteRotation !== 0) {
      await sprite.rotate(startTime, spriteRotation);
    }
    if (color.r !== 1 || color.g !== 1 || color.b !== 1) await sprite.color(startTime, color);
    if (scale.x !== 1 || scale.y !== 1) {
      if (scale.x !== scale.y) await sprite.scaleVec(startTime, scale);
      else await sprite.scale(startTime, scale.x);
    }
    if (options.additive) await sprite.additive(startTime, endTime);
    if (options.feather && flipH > 10) await sprite.flipH(startTime, endTime);
    await sprite.startLoopGroup(startTime, loopCount);
    await sprite.fade(OsbEasing.Out, 0, loopDuration * 0.2, 0, color.a);
    await sprite.fade(OsbEasing.In, loopDuration * 0.8, loopDuration, color.a, 0);
    await sprite.move(options.easing, 0, loopDuration, startPosition, endPosition);
    await sprite.endGroup();
  }
}

/** Authors the 2D phyllotaxis (golden-spiral) feather swirls. */
export async function authorPhyllotaxis(generator: Generator): Promise<void> {
  seedRng(2);
  const layer = await generator.getLayer('phyllotaxis', 'Background');
  const startTime = 262704;
  const endTime = 291795;
  const bg = await layer.createSprite('sb/pixel.png', OsbOrigin.Centre, { x: 320, y: 240 });
  await bg.scaleVec(startTime, { x: WIDTH, y: HEIGHT });
  await bg.fade(startTime, startTime + 150, 0, 1);
  await bg.fade(endTime, endTime + 1500, 1, 0);
  const overlay = await layer.createSprite('sb/highlight.png', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await overlay.scale(startTime, 0.6);
  await overlay.color(startTime, { r: 233 / 255, g: 233 / 255, b: 233 / 255, a: 1 });
  await overlay.fade(startTime, startTime + 1500, 0, 1);
  await overlay.fade(endTime, endTime + 50, 1, 0);
  const duration = endTime - startTime;
  const smoothness = 5000;
  for (let amount = 0; amount < 15; amount++) {
    const start = startTime + ri(0, Math.floor(duration / 6));
    const end = endTime - ri(0, Math.floor(duration / 6));
    const count = ri(40, 70);
    const angle = rnd(-5.0, 6.0);
    const spacing = ri(5, 20);
    const center = { x: ri(100, 600), y: ri(50, 430) };
    const points: { time: number; x: number; y: number }[][] = Array.from(
      { length: count },
      () => []
    );
    const oppositeAngle = angle <= 0;
    const angleStep = 0.000001;
    for (let index = 0; index < count; index++) {
      const radius = spacing * Math.sqrt(index);
      for (let t = start; t < end; t += smoothness) {
        const theta = index * (deg(angle) + angleStep * (start - t));
        const actual = oppositeAngle ? -theta : theta;
        points[index]!.push({
          time: t,
          x: radius * Math.cos(actual) + center.x,
          y: radius * Math.sin(actual) + center.y,
        });
      }
    }
    for (let index = 0; index < count; index++) {
      const sprite = await layer.createSprite(
        `sb/feather/feather${ri(2, 4)}.png`,
        OsbOrigin.Centre,
        { x: 0, y: 0 }
      );
      const timePerSprite = 10;
      await sprite.fade(start + timePerSprite * index - 200, start + timePerSprite * index, 0, 1);
      await sprite.fade(end - timePerSprite * index - 200, end - timePerSprite * index, 1, 0);
      const frames = points[index]!;
      for (let frame = 0; frame < frames.length - 1; frame++) {
        const a = frames[frame]!;
        const b = frames[frame + 1]!;
        await sprite.move(a.time, b.time, { x: a.x, y: a.y }, { x: b.x, y: b.y });
      }
      const scaleMultiplier = rnd(0.1, 1);
      const realScaling = rnd(0.03, 0.3);
      await sprite.scale(
        start + timePerSprite * index,
        start + timePerSprite * index + 200,
        0.03 * scaleMultiplier,
        realScaling * scaleMultiplier
      );
      const rotationAngle = rnd(0, 360);
      await sprite.rotate(start, end, deg(rotationAngle), deg(rotationAngle));
      const black = rnd(0, 0.25);
      await sprite.color(index, { r: black, g: black, b: black, a: 1 });
    }
  }
}

/** Authors the hit-object follow spotlights and section highlight sliders. */
export async function authorBeatmapEffects(
  generator: Generator,
  hitObjects: HitObject[]
): Promise<void> {
  const makeSpotlight = async (layerName: string, osbLayer: 'Background' | 'Foreground') => {
    seedRng(0);
    const layer = await generator.getLayer(layerName, osbLayer);
    const sliderPositionAt = (hit: HitObject, time: number) => {
      const duration = Math.max(1, hit.endTime - hit.startTime);
      const t = clamp((time - hit.startTime) / duration, 0, 1);
      return {
        x: lerp(hit.x, hit.endPosition.x, t),
        y: lerp(hit.y, hit.endPosition.y, t),
      };
    };
    return { layer, sliderPositionAt };
  };

  // HitobjectFollow
  {
    const { layer, sliderPositionAt } = await makeSpotlight('spotlights follow', 'Background');
    const follow = async (
      startTime: number,
      endTime: number,
      fadeOutThreshold: number,
      opacity = 0.8,
      flicker = 0.1,
      useColor = false,
      paths: string[] | null = null,
      fixedScale = 0,
      fadeTime = 0
    ) => {
      for (let index = 0; index < hitObjects.length; index++) {
        const hit = hitObjects[index]!;
        if (hit.startTime < startTime - 5 || endTime - 5 <= hit.startTime) continue;
        const fadeOutDisabled = hit.endTime < endTime - fadeOutThreshold;
        const next =
          !fadeOutDisabled || index === hitObjects.length - 1 ? null : hitObjects[index + 1]!;
        const realEnd = next ? next.startTime : hit.endTime + (fadeTime > 0 ? fadeTime : 500);
        const path = paths
          ? paths[ri(0, paths.length)]!
          : `sb/spotlight${ri(0, 3)}.png`.replaceAll('0', '');
        const sprite = await layer.createSprite(path, OsbOrigin.Centre, {
          x: hit.x,
          y: hit.y,
        });
        await sprite.scale(
          hit.startTime,
          fixedScale > 0 ? fixedScale : path.endsWith('spotlight.png') ? 4 : 2
        );
        await sprite.fade(
          OsbEasing.InSine,
          hit.startTime,
          realEnd,
          opacity,
          fadeOutDisabled ? opacity + flicker : 0
        );
        if (useColor) {
          await sprite.additive(hit.startTime, realEnd);
          await sprite.color(hit.startTime, hit.color);
        } else await sprite.color(hit.startTime, COLOR.black);
        await sprite.rotate(hit.startTime, deg(rnd(-70, 70)));
        if (hit.kind === 'Slider') {
          const timestep = BEAT / 8;
          let time = hit.startTime;
          for (;;) {
            let segmentEnd = time + timestep;
            const complete = hit.endTime - segmentEnd < 5;
            if (complete) segmentEnd = hit.endTime;
            const startPos = sliderPositionAt(hit, time);
            const endPos = sliderPositionAt(hit, segmentEnd);
            await sprite.move(time, segmentEnd, startPos, endPos);
            if (complete) break;
            time += timestep;
          }
        }
      }
    };
    await follow(75431, 77022, 250);
    await follow(79976, 80772, 150);
    await follow(82704, 84181, 250);
    await follow(86795, 88045, 250);
    await follow(91795, 92590, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(92704, 93499, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(93613, 94408, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(94522, 95317, 200, 0.8, 0.02, false);
    await follow(95431, 96795, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    const offset = 14545;
    await follow(91795 + offset, 92590 + offset, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(92704 + offset, 93499 + offset, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(93613 + offset, 94408 + offset, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(94522 + offset, 95317 + offset, 200, 0.8, 0.02, false);
    await follow(95431 + offset, 96795 + offset, 200, 0.8, 0.02, false, ['sb/spotlight.png'], 2);
    await follow(262704, 284522, 50, 0.8, 0.04, false, ['sb/spotlight.png'], 3, 150);
    await follow(284522, 285885, 200, 0.8, 0.02, false, ['sb/spotlight1.png', 'sb/spotlight2.png']);
    await follow(285885, 291795, 50, 0.8, 0.04, false, ['sb/spotlight.png'], 3, 150);
  }

  // HitObjectHighlight
  {
    const { layer, sliderPositionAt } = await makeSpotlight('spotlights highlight', 'Foreground');
    const sections: [number, number][] = [
      [233613, 236795],
      [237249, 240431],
      [240886, 244067],
      [244522, 247931],
      [248158, 251340],
      [251795, 254976],
      [255431, 258613],
      [259067, 262476],
    ];
    for (const [startTime, endTime] of sections) {
      const sprite = await layer.createSprite('sb/spotlight.png', OsbOrigin.Centre, {
        x: 0,
        y: 0,
      });
      await sprite.scale(startTime, 3);
      await sprite.fade(startTime, startTime + 200, 0, 0.9);
      await sprite.fade(endTime, endTime + 200, 0.9, 0);
      await sprite.color(startTime, COLOR.black);
      const positions = new Map<number, Vec2>();
      const valueAt = (time: number): Vec2 => {
        if (positions.size === 0) return { x: 0, y: 0 };
        const keys = [...positions.entries()].sort((a, b) => a[0] - b[0]);
        if (time <= keys[0]![0]) return keys[0]![1];
        if (time >= keys[keys.length - 1]![0]) return keys[keys.length - 1]![1];
        for (let index = 0; index < keys.length - 1; index++) {
          const [t0, p0] = keys[index]!;
          const [t1, p1] = keys[index + 1]!;
          if (time <= t1) {
            const t = t1 === t0 ? 0 : (time - t0) / (t1 - t0);
            return { x: lerp(p0.x, p1.x, t), y: lerp(p0.y, p1.y, t) };
          }
        }
        return keys[keys.length - 1]![1];
      };
      for (const hit of hitObjects) {
        if (startTime !== 0 || endTime !== 0) {
          if (hit.startTime < startTime - 5 || endTime - 5 <= hit.startTime) continue;
        }
        const offset = hit.stackOffset ?? { x: 0, y: 0 };
        if (hit.kind === 'Slider') {
          const timestep = BEAT / 16;
          let time = hit.startTime;
          for (;;) {
            let segmentEnd = time + timestep;
            const complete = hit.endTime - segmentEnd < 5;
            if (complete) segmentEnd = hit.endTime;
            positions.set(time, valueAt(time));
            const end = sliderPositionAt(hit, segmentEnd);
            positions.set(time, { x: end.x + offset.x, y: end.y + offset.y });
            if (complete) break;
            time += timestep;
          }
        } else {
          const pos = sliderPositionAt(hit, hit.startTime);
          positions.set(hit.startTime, { x: pos.x + offset.x, y: pos.y + offset.y });
        }
      }
      const keys = [...positions.entries()].sort((a, b) => a[0] - b[0]);
      for (let index = 0; index < keys.length - 1; index++) {
        const [ta, pa] = keys[index]!;
        const [tb, pb] = keys[index + 1]!;
        await sprite.move(ta, tb, pa, pb);
      }
    }
  }
}
