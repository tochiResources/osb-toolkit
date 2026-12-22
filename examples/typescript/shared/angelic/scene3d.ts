// 3D scene effects (abstract feathers, particle field and credits lyrics),
// authored as osbTK world/scene inputs and baked through the SDK helper.

import {
  type Generator,
  OsbLayer,
  OsbOrigin,
  createClient,
  type Storyboard,
  type StoryboardLayer,
} from '@tochii/osb-sdk-js';

import { glyphMetrics } from './beatmap';
import {
  BEAT,
  COLOR,
  Channel,
  HEIGHT,
  INT_BEAT,
  WIDTH,
  channel3,
  colorKeys,
  deg,
  lerp,
  positionKeys,
  rgba,
  ri,
  rnd,
  rndf,
  scalarKeys,
  seedRng,
  setHelperScalar,
  setHelperVector,
  vector2Keys,
  type Channel3,
} from './core';

const client = createClient();

export function combineStoryboards(parts: Storyboard[]): Storyboard {
  const order: StoryboardLayer['osbLayer'][] = [
    OsbLayer.Background,
    OsbLayer.Fail,
    OsbLayer.Pass,
    OsbLayer.Foreground,
    OsbLayer.Overlay,
  ];
  const layers: StoryboardLayer[] = order.map((osbLayer, index) => ({
    identifier: osbLayer,
    index,
    osbLayer,
    reverseDepth: false,
    samples: [],
    sprites: [],
  }));
  for (const part of parts) {
    for (const layer of part.layers) {
      const target = layers[order.indexOf(layer.osbLayer)]!;
      target.sprites.push(...layer.sprites);
      target.samples.push(...layer.samples);
    }
  }
  return { layers };
}

function makeSpriteNode(
  path: string,
  layer: 'Background' | 'Foreground' | 'Overlay',
  options: {
    additive?: boolean;
    rotationMode?: string;
    origin?: number;
    position?: Channel3;
    spriteScale?: Channel<number[]>;
    spriteRotation?: Channel<number>;
    color?: Channel<number[]>;
    opacity?: Channel<number>;
    children?: unknown[];
  }
): Record<string, unknown> {
  const node: Record<string, unknown> = {
    sprite: path,
    origin: options.origin ?? 4,
    layer,
    additive: options.additive ?? false,
    rotationMode: options.rotationMode ?? 'unitx',
    useDistanceFade: true,
  };
  if (options.position) node.position = positionKeys(options.position);
  if (options.spriteScale) node.spriteScale = vector2Keys(options.spriteScale);
  if (options.spriteRotation) node.spriteRotation = scalarKeys(options.spriteRotation);
  if (options.color) node.color = colorKeys(options.color);
  if (options.opacity) node.opacity = scalarKeys(options.opacity);
  if (options.children) node.children = options.children;
  return node;
}

async function bakeWorld(world: unknown): Promise<Storyboard> {
  return client.helpers.scene3d.bakeWorld(world);
}

function cameraWorld(
  nodes: unknown[],
  options: Record<string, unknown>,
  camera: Record<string, unknown>
) {
  return { nodes, camera, options };
}

function sceneOptions(
  startTime: number,
  endTime: number,
  timeStep: number,
  tolerance2d: number,
  tolerance1d: number
) {
  return {
    startTime,
    endTime,
    timeStep,
    adaptiveSampling: false,
    tolerance2d,
    tolerance1d,
    decimals: 4,
    multithreaded: true,
    depthSort: false,
  };
}

function setRotation(
  channel: Channel<number[]>,
  time: number,
  commandDuration: number,
  pitch: number,
  yaw: number,
  roll: number
) {
  // The source effect's pitch/yaw/roll order maps to [roll, yaw, pitch] in the
  // scene node's [x, y, z] Euler channels.
  setHelperVector(channel, time, commandDuration, [roll, yaw, pitch]);
}

/** Authors the 3D abstract feather tunnel. */
export async function authorAbstract3D(generator: Generator): Promise<Storyboard> {
  seedRng(1);
  const backgroundLayer = await generator.getLayer('abstract feathers', 'Background');
  const bg = await backgroundLayer.createSprite('sb/pixel.png', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await bg.scaleVec(59067, { x: WIDTH, y: HEIGHT });
  await bg.color(59067, COLOR.beige);
  await bg.fade(117249, 117249 + 1500, 1, 0);
  const depthOverlay = await backgroundLayer.createSprite('sb/highlight.png', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await depthOverlay.scale(59067, 0.6);
  await depthOverlay.color(59067, COLOR.white);
  await depthOverlay.fade(59067, 59067 + 1500, 0, 1);
  await depthOverlay.fade(117249, 117249 + 50, 1, 0);

  const startTime = 59067;
  const endTime = 117249;
  const fadeTime = 100;
  const baseLength = 50;
  const depth = 5000;
  const feathersCount = 30;
  const duration = endTime - startTime;
  const parentPosition = channel3();
  const parentRotation = new Channel<number[]>([0, 0, 0]);
  parentPosition.z.add(startTime, -depth);
  parentPosition.z.add(endTime, depth);
  setRotation(parentRotation, startTime, 0, 0, deg(-5), deg(-5));
  setRotation(parentRotation, endTime, 0, 0, deg(5), deg(5));
  setRotation(parentRotation, 73613, 150, 0, deg(5), deg(10));
  setRotation(parentRotation, 88158, Math.trunc(BEAT * 16), 0, 0, deg(10));
  setRotation(parentRotation, 103158, 150, 0, deg(5), 0);
  setHelperScalar(parentPosition.z, 103158, 150, -1000);
  setRotation(parentRotation, 117022, 0, 0, 0, 0);
  parentPosition.z.add(117022, -1000);

  const children: unknown[] = [];
  for (let object = 0; object < 30; object++) {
    const delay = ri(0, Math.floor(duration / 2));
    const rand1 = { x: ri(-100, 0), y: ri(-200, 200) };
    const rand2 = { x: ri(0, 200), y: ri(-200, 200) };
    const rand3 = { x: ri(-200, -100), y: ri(-200, 200) };
    ri(1, 3);
    const length = ri(baseLength - 200, baseLength + 200);
    const startPosition = { x: ri(-300, 300), y: ri(-300, 300) };
    const startPositionZ = ri(-depth, depth);
    const finalFeatherCount = feathersCount + ri(-(feathersCount / 2), feathersCount / 2);
    for (let index = 0; index < finalFeatherCount; index++) {
      const path = `sb/feather/feather${ri(2, 4)}.png`;
      const sTime = delay + startTime + fadeTime * index;
      const colorNum = ri(0, 2);
      const position = channel3();
      const scale = new Channel<number[]>([0.6, 0.6]);
      const color = new Channel<number[]>([1, 1, 1, 1]);
      const opacity = new Channel(0);
      const rotation = new Channel(0);
      color.add(0, rgba(colorNum > 0 ? COLOR.feather1 : COLOR.black));
      opacity.add(sTime, 0);
      opacity.add(sTime + fadeTime, 1);
      position.z.add(sTime, startPositionZ + index * length);
      const delta = index / (feathersCount - 1);
      position.x.add(
        sTime,
        startPosition.x +
          (delta < 0.5 ? lerp(rand1.x, rand2.x, delta * 2) : lerp(rand2.x, rand3.x, delta * 2 - 1))
      );
      position.y.add(
        sTime,
        startPosition.y +
          (delta < 0.5 ? lerp(rand1.y, rand2.y, delta * 2) : lerp(rand2.y, rand3.y, delta * 2 - 1))
      );
      rotation.add(startTime, ri(-1, 1));
      rotation.add(endTime, ri(-1, 1));
      const startScale = index % 2 === 0 ? -rndf(0.05, 0.5) : rndf(0.05, 0.5);
      scale.add(startTime, [startScale, startScale]);
      const endScale = index % 2 === 0 ? -rndf(0.05, 0.5) : rndf(0.05, 0.5);
      scale.add(endTime, [endScale, endScale]);
      setHelperVector(scale, 73158, 0, [rndf(0.5, 2), rndf(0.5, 2)], 50 + 20 * index, false);
      setHelperVector(
        color,
        73158,
        0,
        [COLOR.royalBlue.r, COLOR.royalBlue.g, COLOR.royalBlue.b, 1],
        50 + 20 * index,
        false
      );
      if (index >= ri(0, finalFeatherCount)) {
        for (let time = startTime; time < endTime; time += INT_BEAT) {
          if (time >= 88158) continue;
          if (time >= 73045 && time < 73499) continue;
          const last = scale.valueAt(time - 10);
          setHelperVector(
            scale,
            time,
            0,
            [last[0]! + 0.03, last[1]! + 0.03],
            Math.trunc(BEAT / 8),
            false
          );
        }
      }
      children.push(
        makeSpriteNode(path, 'Background', {
          position,
          spriteScale: scale,
          spriteRotation: rotation,
          color,
          opacity,
        })
      );
    }
  }
  const group = {
    kind: 'group',
    layer: 'Background',
    childrenInheritLayer: true,
    position: positionKeys(parentPosition),
    rotation: parentRotation.entries().map(([time, value]) => ({ time, value })),
    children,
  };
  const camera = {
    position: [
      { time: startTime, value: [0, 0, 4000] },
      { time: endTime, value: [0, 0, 4000] },
    ],
    nearClip: [{ time: startTime, value: 1000 }],
    nearFade: [{ time: startTime, value: 3000 }],
    farFade: [{ time: startTime, value: 700000 }],
    farClip: [{ time: startTime, value: 800000 }],
    resolution: [1366, 768],
  };
  return bakeWorld(cameraWorld([group], sceneOptions(startTime, endTime, 500, 5, 0.001), camera));
}

/** Authors the 3D particle field and the floating credits lyrics. */
export async function authorParticles3D(generator: Generator): Promise<Storyboard[]> {
  seedRng(5);
  const startTime = 117249;
  const endTime = 204522;
  const depth = 50000;
  const count = 700;
  const layer = await generator.getLayer('particles 3d', 'Background');
  const bg = await layer.createSprite('sb/pixel.png', OsbOrigin.Centre, { x: 320, y: 240 });
  await bg.scaleVec(startTime, { x: WIDTH, y: HEIGHT });
  await bg.color(startTime, COLOR.black);
  await bg.fade(startTime, startTime + 150, 0, 1);
  await bg.fade(startTime + 150, endTime, 1, 1);
  const overlay = await layer.createSprite('sb/highlight.png', OsbOrigin.Centre, {
    x: 320,
    y: 240,
  });
  await overlay.scale(startTime, 1.2);
  await overlay.color(startTime, { r: 0.06653965, g: 0.07356328, b: 0.07689026, a: 1 });
  await overlay.fade(startTime, startTime + 1500, 0, 0.6);
  await overlay.fade(endTime, endTime + 500, 0.6, 0);

  const parentZ = new Channel(0);
  const parentY = new Channel(0);
  const parentRotation = new Channel<number[]>([0, 0, 0]);
  parentZ.add(startTime, -depth);
  parentZ.add(startTime + 10000, -depth + 50000);
  parentZ.add(146340 - 500, -depth + 50000);
  parentZ.add(146340, -depth + 10000);
  parentZ.add(175431, -depth + 20000);
  parentZ.add(175431 + (179067 - 175431), -(depth * 2));
  parentZ.add(endTime, depth * 10);
  parentY.add(startTime, 500);
  parentY.add(endTime, -500);
  parentRotation.add(startTime, [0, 0, deg(70)]);
  parentRotation.add(202704, [0, 0, 0]);
  parentRotation.add(endTime, [0, 0, deg(-170)]);
  const particleChildren: unknown[] = [];
  const lyricChildren: unknown[] = [];

  const particles = (
    start: number,
    initialDepthMin: number,
    initialDepthMax: number,
    particlesFadeIn: number,
    particleCount: number
  ) => {
    for (let index = 0; index < particleCount; index++) {
      const scaleValue = rnd(0.1, 0.6);
      const scale = new Channel<number[]>([scaleValue, scaleValue]);
      scale.add(189976, [scaleValue, scaleValue]);
      const endFactor = ri(2, 5);
      scale.add(endTime, [scaleValue * endFactor, scaleValue * endFactor]);
      const opacity = new Channel(0);
      opacity.add(start, 0);
      opacity.add(
        start + particlesFadeIn + ri(Math.floor(particlesFadeIn / 2), particlesFadeIn * 4),
        rnd(0.7, 1)
      );
      const position = channel3();
      position.x.add(start, ri(-3000, 3000));
      position.y.add(start, ri(-3000, 3000));
      position.z.add(start, ri(initialDepthMin, initialDepthMax));
      particleChildren.push(
        makeSpriteNode('sb/p2.png', 'Background', {
          additive: true,
          rotationMode: 'fixed',
          position,
          spriteScale: scale,
          opacity,
        })
      );
    }
  };
  particles(startTime, -depth, depth, 1000, count);
  particles(174976, depth, depth * 2, 200, count);
  particles(175431, -(depth * 2), depth, 2000, Math.trunc(count / 2));
  particles(184522, -(depth * 3), -(depth * 2), 2000, Math.trunc(count / 2));
  particles(189976, -(depth * 4), -(depth * 3), 2000, Math.trunc(count / 2));
  particles(186340, -(depth * 5), -(depth * 4), 2000, Math.trunc(count / 2));
  particles(188158, -(depth * 6), -(depth * 5), 1000, Math.trunc(count / 3));
  particles(189976, -(depth * 7), -(depth * 6), 500, Math.trunc(count / 3));
  particles(191795, -(depth * 8), -(depth * 7), 200, Math.trunc(count / 4));
  particles(193613, -(depth * 9), -(depth * 8), 100, Math.trunc(count / 4));
  particles(195431, -(depth * 10), -(depth * 9), 50, Math.trunc(count / 4));

  // Lyrics
  const sectionStart = 117249;
  const sectionEnd = 204522;
  const lyricsBeat = INT_BEAT;
  const metrics = glyphMetrics();
  const sentences = [
    { text: 'beatmap : lince cosmico', position: { x: 0, y: 0 } },
    { text: 'storyboard : tochiii', position: { x: 0, y: 100 } },
    { text: 'hitsounds : ttmnzk', position: { x: 0, y: 200 } },
  ];
  for (const sentence of sentences) {
    const controllerOpacity = new Channel(0);
    controllerOpacity.add(sectionStart, 0);
    controllerOpacity.add(sectionStart + 100, 1);
    controllerOpacity.add(sectionEnd - 100, 1);
    controllerOpacity.add(sectionEnd, 0);
    const controllerPosition = channel3();
    controllerPosition.x.add(sectionStart, -550);
    controllerPosition.y.add(sectionStart, -250);
    controllerPosition.z.add(sectionStart, -1000);
    const fontScale = 0.5;
    const letterSpacing = 4 * fontScale;
    let lineWidth = 0;
    for (const letter of sentence.text) {
      const metric = metrics[letter];
      if (!metric) continue;
      lineWidth += metric.advance * fontScale + letterSpacing;
    }
    let letterX = sentence.position.x - lineWidth * 0.5;
    const glyphs: unknown[] = [];
    let letterIndex = 0;
    for (const letter of sentence.text) {
      const metric = metrics[letter];
      if (!metric) {
        letterX += 20 * fontScale + letterSpacing;
        continue;
      }
      const initialX = letterX - (metric.advance * fontScale) / 2;
      const initialY = sentence.position.y + metric.offsetY * fontScale - 87 * fontScale * 0.5;
      const position = channel3();
      const scale = new Channel<number[]>([0.5, 0.5]);
      const rotation = new Channel(0);
      const opacity = new Channel(0);
      const color = new Channel<number[]>([1, 1, 1, 1]);
      position.x.add(sectionStart + 60, initialX);
      position.y.add(sectionStart + 60, initialY);
      scale.add(sectionStart + 60, [fontScale, fontScale]);
      opacity.add(sectionStart + 60 - 100, 0);
      opacity.add(sectionStart + 100 + 200 + 60, 1);
      const colonIndex = sentence.text.indexOf(':') - 1;
      color.add(sectionStart, rgba(letterIndex > colonIndex ? COLOR.lyricsMin : COLOR.lyricsMax));
      position.x.add(131795, initialX);
      position.x.add(160886, initialX + ri(-500, 500));
      position.y.add(131795, initialY);
      position.y.add(160886, initialY + ri(-500, 1000));
      position.z.add(sectionStart, -1000);
      position.z.add(131795, 0);
      position.z.add(160886, ri(30000, 45000));
      position.z.add(160886 + 1000, position.z.valueAt(160886));
      rotation.add(131795, 0);
      rotation.add(160886, ri(-720, 720));
      const pulseDelay = 13;
      const pulseDuration = 130;
      const pulseScale = [fontScale * 10, fontScale * 10];
      const pulse = (time: number) => {
        setHelperVector(scale, time, 0, pulseScale, pulseDuration, false);
        setHelperVector(color, time, 0, [1, 1, 1, 1], pulseDuration, false);
      };
      for (const base of [160886, 162022, 162476, 162704, 164522, 166340, 167476]) {
        pulse(base + pulseDelay);
      }
      for (let time = 168158; time < 174295; time += lyricsBeat) {
        pulse(time + pulseDelay);
      }
      glyphs.push(
        makeSpriteNode(metric.path, 'Background', {
          additive: true,
          origin: 4,
          position,
          spriteScale: scale,
          spriteRotation: rotation,
          color,
          opacity,
        })
      );
      letterIndex++;
      letterX += metric.advance * fontScale + letterSpacing;
    }
    lyricChildren.push({
      kind: 'group',
      layer: 'Background',
      childrenInheritLayer: true,
      opacity: scalarKeys(controllerOpacity),
      position: positionKeys(controllerPosition),
      rotation: [{ time: sectionStart, value: [0, 0, deg(-65)] }],
      children: glyphs,
    });
  }

  const parentPosition = positionKeys({ x: new Channel(0), y: parentY, z: parentZ });
  const parentRotationKeys = parentRotation.entries().map(([time, value]) => ({ time, value }));
  const camera = {
    position: [
      { time: startTime, value: [0, 0, 4000] },
      { time: endTime, value: [0, 0, 4000] },
    ],
    nearClip: [{ time: startTime, value: 500 }],
    nearFade: [{ time: startTime, value: 1000 }],
    farFade: [{ time: startTime, value: 249500 }],
    farClip: [{ time: startTime, value: 250000 }],
    resolution: [1366, 768],
  };
  const particleGroup = {
    kind: 'group',
    layer: 'Background',
    childrenInheritLayer: true,
    position: parentPosition,
    rotation: parentRotationKeys,
    children: particleChildren,
  };
  const particleStoryboard = await bakeWorld(
    cameraWorld([particleGroup], sceneOptions(startTime, endTime, 2000, 5, 0.001), camera)
  );
  const lyricGroup = {
    kind: 'group',
    layer: 'Background',
    childrenInheritLayer: true,
    position: parentPosition,
    rotation: parentRotationKeys,
    children: lyricChildren,
  };
  const lyricStoryboard = await bakeWorld(
    cameraWorld([lyricGroup], sceneOptions(startTime, endTime, 500, 0.5, 0.001), camera)
  );
  return [particleStoryboard, lyricStoryboard];
}
