import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { GeneratorAPI } from '../../../api/storyboard/GeneratorAPI';
import { Generator as GeneratorBase } from '../../base/runtime/storyboard/Generator';
import { Animation2d, Animation2dImpl } from './Animation2d';
import { Animation3d, Animation3dImpl } from './Animation3d';
import { Audio, AudioImpl } from '../Audio';
import { Beatmap, BeatmapImpl } from '../beatmap/Beatmap';
import { Camera2d, Camera2dImpl } from '../scene/Camera2d';
import { Camera3d, Camera3dImpl } from '../scene/Camera3d';
import { ControlPoint, ControlPointImpl } from '../beatmap/ControlPoint';
import { Group, GroupImpl } from './Group';
import { Layer, LayerImpl } from './Layer';
import { Layer2d, Layer2dImpl } from './Layer2d';
import { Layer3d, Layer3dImpl } from './Layer3d';
import { Line2d, Line2dImpl } from './Line2d';
import { Line3d, Line3dImpl } from './Line3d';
import { Mesh2d, Mesh2dImpl } from './Mesh2d';
import { Mesh3d, Mesh3dImpl } from './Mesh3d';
import { Node2d, Node2dImpl } from './Node2d';
import { Node3d, Node3dImpl } from './Node3d';
import { Object2d, Object2dImpl } from './Object2d';
import { Object3d, Object3dImpl } from './Object3d';
import { Scene2d, Scene2dImpl } from '../scene/Scene2d';
import { Scene3d, Scene3dImpl } from '../scene/Scene3d';
import { Sprite, SpriteImpl } from './Sprite';
import { Sprite2d, Sprite2dImpl } from './Sprite2d';
import { Sprite3d, Sprite3dImpl } from './Sprite3d';
import { StoryboardObjectGenerator, StoryboardObjectGeneratorImpl } from './StoryboardObjectGenerator';
import { StoryboardObjectScene2d, StoryboardObjectScene2dImpl } from '../scene/StoryboardObjectScene2d';
import { StoryboardObjectScene3d, StoryboardObjectScene3dImpl } from '../scene/StoryboardObjectScene3d';
import { Triangle2d, Triangle2dImpl } from './Triangle2d';
import { Triangle3d, Triangle3dImpl } from './Triangle3d';
import { World, WorldImpl } from '../scene/World';
import { World2d, World2dImpl } from '../scene/World2d';
import { World3d, World3dImpl } from '../scene/World3d';
import type { GeneratorOptions } from '../../options';

/**
 * The osbClient `Generator` client.
 *
 * This is the only runtime client initialized explicitly. Remember to call `dispose()` after use to release its native runtime.
 */
export class Generator extends GeneratorBase implements Disposable {
    /** Creates a new `Generator` client with the default 640x480 resolution. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Generator` client with the given storyboard resolution. Remember to dispose it after use when initialized explicitly. */
    constructor(width: number, height?: number);
    /** Creates a new `Generator` client using the given options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Generator` client. Remember to dispose it after use when initialized explicitly. */
    constructor(optionsOrWidth?: GeneratorOptions | number, height = 480) {
        const options: GeneratorOptions =
            typeof optionsOrWidth === 'number'
                ? { width: optionsOrWidth, height }
                : (optionsOrWidth ?? {});
        const width = options.width ?? 640;
        const heightValue = options.height ?? 480;
        const resolved = resolveRuntimeConfiguration(options.configuration ?? undefined, width, heightValue, options.filesystem);
        super(resolved.configuration, new GeneratorAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Generator` instance.
     */
    static instanceOf(value: unknown): value is Generator {
        return value instanceof Generator;
    }
    protected createLayerClient(handle: number): Layer {
        return new LayerImpl(this.configuration, handle);
    }

    protected createGroupClient(handle: number): Group {
        return new GroupImpl(this.configuration, handle);
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new SpriteImpl(this.configuration, layer, sprite);
    }

    protected createAudioClient(): Audio {
        return new AudioImpl(this.configuration);
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Animation2d':
                return new Animation2dImpl(this.configuration, value as never);
            case 'Animation3d':
                return new Animation3dImpl(this.configuration, value as never);
            case 'Beatmap':
                return new BeatmapImpl(this.configuration, value as never);
            case 'Camera2d':
                return new Camera2dImpl(this.configuration, value as never);
            case 'Camera3d':
                return new Camera3dImpl(this.configuration, value as never);
            case 'ControlPoint':
                return new ControlPointImpl(this.configuration, value as never);
            case 'Layer2d':
                return new Layer2dImpl(this.configuration, value as never);
            case 'Layer3d':
                return new Layer3dImpl(this.configuration, value as never);
            case 'Line2d':
                return new Line2dImpl(this.configuration, value as never);
            case 'Line3d':
                return new Line3dImpl(this.configuration, value as never);
            case 'Mesh2d':
                return new Mesh2dImpl(this.configuration, value as never);
            case 'Mesh3d':
                return new Mesh3dImpl(this.configuration, value as never);
            case 'Node2d':
                return new Node2dImpl(this.configuration, value as never);
            case 'Node3d':
                return new Node3dImpl(this.configuration, value as never);
            case 'Object2d':
                return new Object2dImpl(this.configuration, value as never);
            case 'Object3d':
                return new Object3dImpl(this.configuration, value as never);
            case 'Scene2d':
                return new Scene2dImpl(this.configuration, value as never);
            case 'Scene3d':
                return new Scene3dImpl(this.configuration, value as never);
            case 'Sprite2d':
                return new Sprite2dImpl(this.configuration, value as never);
            case 'Sprite3d':
                return new Sprite3dImpl(this.configuration, value as never);
            case 'StoryboardObjectGenerator':
                return new StoryboardObjectGeneratorImpl(this.configuration, value as never);
            case 'StoryboardObjectScene2d':
                return new StoryboardObjectScene2dImpl(this.configuration, value as never);
            case 'StoryboardObjectScene3d':
                return new StoryboardObjectScene3dImpl(this.configuration, value as never);
            case 'Triangle2d':
                return new Triangle2dImpl(this.configuration, value as never);
            case 'Triangle3d':
                return new Triangle3dImpl(this.configuration, value as never);
            case 'World':
                return new WorldImpl(this.configuration, value as never);
            case 'World2d':
                return new World2dImpl(this.configuration, value as never);
            case 'World3d':
                return new World3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}
