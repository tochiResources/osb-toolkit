import { writeFileSync } from 'node:fs';
import { join } from 'node:path';

import { targets } from '../shared';
import {
    ancestorsOf,
    clientParent,
    inheritedOperationOwner,
    isGeneratorObjectGetter,
    isValueTag,
    osbClientResultInfo,
    optionFor,
    orderedProperties,
    ownOperations,
    readContract,
    refName,
    snake,
    runtimeValueTags,
    syntheticClientTags,
    tagConstants,
    valueModelName,
    valueRequestBinding,
    instantCommandFields,
} from './shared';
import type { Contract, Operation, OptionModel, OptionProperty, TagConstant } from './shared';

/** The handle-bound runtime tags; their clients borrow a `Runtime`. */
const rustRuntimeTags = [
    'Generator',
    'Layer',
    'Group',
    'EffectLayer',
    'Sprite',
    'Animation',
    'Sample',
] as const;

const rustKeywords = new Set([
    'as',
    'async',
    'await',
    'break',
    'const',
    'continue',
    'crate',
    'dyn',
    'else',
    'enum',
    'extern',
    'false',
    'fn',
    'for',
    'if',
    'impl',
    'in',
    'let',
    'loop',
    'match',
    'mod',
    'move',
    'mut',
    'pub',
    'ref',
    'return',
    'self',
    'Self',
    'static',
    'struct',
    'super',
    'trait',
    'true',
    'type',
    'unsafe',
    'use',
    'where',
    'while',
    'yield',
]);

function rustMethodName(name: string): string {
    const identifier = snake(name);
    return rustKeywords.has(identifier) ? `r#${identifier}` : identifier;
}

/** Every tag whose operations are all stateless, derived from the contract. */
function rustStatelessTags(contract: Contract): string[] {
    const tags = [...contract.operations]
        .filter(([, operations]) => operations.length > 0 && operations.every(op => !op.runtime))
        .map(([tag]) => tag);
    return [...new Set([...tags, ...syntheticClientTags])].sort();
}

function rustTypeName(property: OptionProperty): string {
    const inner =
        property.schema?.oneOf?.find((part: any) => part.type !== 'null') ?? property.schema;
    const types = Array.isArray(inner?.type)
        ? inner.type.filter((type: string) => type !== 'null')
        : [inner?.type];
    let base: string;
    if (inner?.$ref) {
        base = rustModelName(refName(inner)!);
    } else if (types.includes('array')) {
        base = `Vec<${rustTypeName({
            name: property.name,
            required: true,
            type: 'unknown',
            nullable: false,
            refs: [],
            schema: inner?.items ?? {},
        } as OptionProperty)}>`;
    } else {
        switch (types[0]) {
            case 'integer':
                base = 'i32';
                break;
            case 'number':
                base = 'f64';
                break;
            case 'boolean':
                base = 'bool';
                break;
            case 'string':
                base = 'String';
                break;
            default:
                base = 'serde_json::Value';
        }
    }
    return property.required ? base : `Option<${base}>`;
}

function rustModelName(type: string): string {
    if (type === 'unknown') return 'serde_json::Value';
    const canonical: Record<string, string> = {
        DOFSpriteInfo: 'DofSpriteInfo',
        LODSpriteInfo: 'LodSpriteInfo',
        Sprite3d: 'Node3d',
        Line3d: 'Node3d',
        Triangle3d: 'Node3d',
        Mesh3d: 'Node3d',
    };
    return `models::${canonical[type] ?? type}`;
}

function rustResultType(tag: string, op: Operation): string {
    const info = osbClientResultInfo(tag, op);
    if (info.kind === 'valueClient') return info.raw!;
    if (info.kind === 'sceneCameraClient') return 'serde_json::Value';
    if (info.kind === 'effectLayerClient') return 'models::EffectLayer';
    switch (info.kind) {
        case 'void':
            return '()';
        case 'bool':
            return 'bool';
        case 'int':
        case 'layer':
            return 'i32';
        case 'layerClient':
            return "Layer<'_>";
        case 'spriteClient':
            return "Sprite<'_>";
        case 'sprite':
            return "Sprite<'_>";
        case 'animation':
            return "Animation<'_>";
        case 'sample':
            return "Sample<'_>";
        case 'groupObject':
        case 'groupClient':
            return "Group<'_>";
        case 'audioClient':
            return "Audio<'_>";
        case 'float':
            return 'f64';
        case 'string':
            return 'String';
        case 'point':
            return 'models::OptionalPointResult';
        case 'unknown':
            return 'serde_json::Value';
        case 'modelArray':
            return `Vec<${rustModelName(info.raw ?? '')}>`;
        default:
            if (info.kind === 'model' && info.nullable)
                return `Option<${rustModelName(info.raw ?? '')}>`;
            if (!info.raw) return 'serde_json::Value';
            return info.array ? `Vec<${rustModelName(info.raw)}>` : rustModelName(info.raw);
    }
}

/** Generates the result-handling tail of a typed method body. */
function rustResultBody(
    tag: string,
    op: Operation,
    call: (type: string) => string,
    indent = '        '
): string {
    const info = osbClientResultInfo(tag, op);
    if (info.kind === 'valueClient') {
        const raw = info.raw!;
        const model = rustModelName(valueModelName(raw));
        return [`${indent}let value = ${call(model)}?;`, `${indent}Ok(${raw}::new(value))`].join(
            '\n'
        );
    }
    if (info.kind === 'void') {
        return [`${indent}let _ = ${call('serde_json::Value')}?;`, `${indent}Ok(())`].join('\n');
    }
    // A created group (or text) comes back as its layer handle, wrapped into a group client.
    if (info.kind === 'groupObject') {
        return [
            `${indent}let handle = ${call('models::LayerHandle')}?;`,
            `${indent}Ok(Group { sb: &mut *self.sb, handle })`,
        ].join('\n');
    }
    if (
        info.kind === 'raw' ||
        info.kind === 'point' ||
        info.kind === 'sceneCameraClient' ||
        info.kind === 'effectLayerClient' ||
        info.kind === 'spriteClient' ||
        info.kind === 'layerClient' ||
        info.kind === 'groupClient' ||
        info.kind === 'audioClient'
    ) {
        return `${indent}${call(rustResultType(tag, op))}`;
    }
    const resultType = rustResultType(tag, op);
    const property = info.property ?? 'value';
    return [
        `${indent}let value = ${call('serde_json::Value')}?;`,
        `${indent}let value = value.get("${property}").cloned().unwrap_or(serde_json::Value::Null);`,
        `${indent}Ok(serde_json::from_value::<${resultType}>(value)?)`,
    ].join('\n');
}

/** Builds the JSON request for an operation bound to a runtime value client. */
function rustValueRequestBlock(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    contract: Contract,
    indent = '        '
): string {
    const binding = op.body ? valueRequestBinding(tag, op.body, contract) : undefined;
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const lines: string[] = [];
    if (hasOptions) {
        lines.push(`let options: ${option!.name} = options.into();`);
        lines.push('let mut request = match serde_json::to_value(options)? {');
        lines.push('    serde_json::Value::Object(object) => object,');
        lines.push('    _ => serde_json::Map::new(),');
        lines.push('};');
    } else {
        lines.push('let mut request = serde_json::Map::new();');
    }
    if (binding) {
        lines.push(`request.insert("${binding}".to_string(), serde_json::to_value(self)?);`);
    }
    lines.push(`request.insert("op".to_string(), json!("${tag}.${op.name}"));`);
    lines.push('let request = serde_json::Value::Object(request);');
    return lines.map(line => `${indent}${line}`).join('\n');
}

function rustValueTraitMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    contract: Contract
): string {
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const args = hasOptions ? `&self, options: impl Into<${option!.name}>` : '&self';
    const doc = op.description ? `    /// ${op.description.replace(/\s+/g, ' ').trim()}\n` : '';
    const request = rustValueRequestBlock(tag, op, option, contract, '        ');
    const result = rustResultBody(
        tag,
        op,
        type => `crate::client::call::<${type}>(request)`,
        '        '
    );
    return `${doc}    fn ${rustMethodName(op.name)}(${args}) -> Result<${rustResultType(
        tag,
        op
    )}, Error> {\n${request}\n${result}\n    }`;
}

function rustValueForwardMethod(
    tag: string,
    op: Operation,
    owner: string,
    option: OptionModel | undefined
): string {
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const args = hasOptions ? `&self, options: impl Into<${option!.name}>` : '&self';
    const callArgs = hasOptions ? 'self, options' : 'self';
    const doc = op.description ? `    /// ${op.description.replace(/\s+/g, ' ').trim()}\n` : '';
    return `${doc}    pub fn ${rustMethodName(op.name)}(${args}) -> Result<${rustResultType(
        owner,
        op
    )}, Error> {\n        <Self as ${owner}Ops>::${rustMethodName(op.name)}(${callArgs})\n    }`;
}

function rustValueDirectMethod(
    tag: string,
    op: Operation,
    option: OptionModel | undefined,
    contract: Contract
): string {
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const args = hasOptions ? `&self, options: impl Into<${option!.name}>` : '&self';
    const doc = op.description ? `    /// ${op.description.replace(/\s+/g, ' ').trim()}\n` : '';
    const request = rustValueRequestBlock(tag, op, option, contract, '        ');
    const result = rustResultBody(
        tag,
        op,
        type => `crate::client::call::<${type}>(request)`,
        '        '
    );
    return `${doc}    pub fn ${rustMethodName(op.name)}(${args}) -> Result<${rustResultType(
        tag,
        op
    )}, Error> {\n${request}\n${result}\n    }`;
}

function rustStoryboardVideoRequest(): string {
    return (
        'models::StoryboardVideoRequest {\n' +
        '            audio_bitrate: options.audio_bitrate.map(Some),\n' +
        '            audio_codec: options.audio_codec.map(Some),\n' +
        '            audio_path: options.audio_path.map(Some),\n' +
        '            backend: options.backend,\n' +
        '            beatmap: options.beatmap.map(|value| Some(Box::new(value))),\n' +
        '            codec: options.codec.map(Some),\n' +
        '            cpu_cores: options.cpu_cores,\n' +
        '            crf: options.crf.map(Some),\n' +
        '            embed_metadata: options.embed_metadata.map(Some),\n' +
        '            embed_thumbnail: options.embed_thumbnail.map(Some),\n' +
        '            end: options.end.map(Some),\n' +
        '            ffmpeg_path: options.ffmpeg_path.map(Some),\n' +
        '            ffprobe_path: options.ffprobe_path.map(Some),\n' +
        '            format: options.format.map(Some),\n' +
        '            fps: options.fps.map(Some),\n' +
        '            gameplay: options.gameplay.map(|value| Some(Box::new(value))),\n' +
        '            gameplay_opacity: options.gameplay_opacity.map(Some),\n' +
        '            gpu_adapter: options.gpu_adapter.map(Some),\n' +
        '            gpu_index: options.gpu_index.map(Some),\n' +
        '            hardware_acceleration: options.hardware_acceleration,\n' +
        '            height: options.height,\n' +
        '            hitobjects: options.hitobjects.map(Some),\n' +
        '            hitsounds: options.hitsounds.map(Some),\n' +
        '            jpeg_quality: options.jpeg_quality.map(Some),\n' +
        '            mapset_path: options.mapset_path.map(Some),\n' +
        '            max_cpu_cores: options.max_cpu_cores.map(Some),\n' +
        '            max_gpu_frames: options.max_gpu_frames.map(Some),\n' +
        '            max_gpu_vram_mb: options.max_gpu_vram_mb.map(Some),\n' +
        '            max_memory_mb: options.max_memory_mb.map(Some),\n' +
        '            mods: options.mods.map(Some),\n' +
        '            output: options.output,\n' +
        '            output_dir: options.output_dir.map(Some),\n' +
        '            pixel_format: options.pixel_format.map(Some),\n' +
        '            preset: options.preset.map(Some),\n' +
        '            replay_mode: options.replay_mode.map(Some),\n' +
        '            replay_path: options.replay_path.map(Some),\n' +
        '            resolution_x: options.resolution_x.map(Some),\n' +
        '            resolution_y: options.resolution_y.map(Some),\n' +
        '            resource_dir: options.resource_dir,\n' +
        '            segments: options.segments.map(Some),\n' +
        '            skin_hitsounds: options.skin_hitsounds.map(Some),\n' +
        '            skin_path: options.skin_path.map(Some),\n' +
        '            start: options.start.map(Some),\n' +
        '            storyboard_dim: options.storyboard_dim.map(Some),\n' +
        '            storyboard_opacity: options.storyboard_opacity.map(Some),\n' +
        '            text: options.text,\n' +
        '            time: options.time.map(Some),\n' +
        '            times: options.times.map(Some),\n' +
        '            thumbnail_path: options.thumbnail_path.map(Some),\n' +
        '            thumbnail_time: options.thumbnail_time.map(Some),\n' +
        '            video_bitrate: options.video_bitrate.map(Some),\n' +
        '            width: options.width,\n' +
        '        }'
    );
}

function rustBody(tag: string, op: Operation): string {
    const key = `${tag}.${op.name}`;
    switch (key) {
        case 'Engine.version':
            return 'crate::Client::version()';
        case 'Curve.length':
            return 'crate::Client::curve_length(options.curve)';
        case 'Curve.boundingBox':
            return 'crate::Client::curve_bounding_box(options.curve)';
        case 'Curve.point':
            return 'crate::Client::curve_point(\n            options.curve,\n            options.t,\n            options.by_arc_length.unwrap_or(false),\n        )';
        case 'Curve.tangent':
            return 'crate::Client::curve_tangent(options.curve, options.t)';
        case 'Curve.sample':
            return 'crate::Client::curve_sample(\n            options.curve,\n            options.count as usize,\n            options.by_arc_length.unwrap_or(false),\n        )';
        case 'Curve.simplify':
            return 'crate::Client::simplify(options.points, options.tolerance)';
        case 'Curve.normal':
            return 'crate::Client::curve_normal(options.curve, options.t)';
        case 'Curve.curvature':
            return 'crate::Client::curve_curvature(options.curve, options.t)';
        case 'Curve.distanceTo':
            return 'crate::Client::curve_distance_to(options.curve, options.point)';
        case 'Curve.offset':
            return 'crate::Client::curve_offset(options.curve, options.distance)';
        case 'Curve.arc':
            return 'crate::Client::curve_arc(\n            options.center,\n            options.radius,\n            options.start_angle,\n            options.sweep_angle,\n            options.count.unwrap_or(64).max(0) as usize,\n        )';
        case 'Curve.ellipse':
            return 'crate::Client::curve_ellipse(\n            options.center,\n            options.radius_x,\n            options.radius_y,\n            options.count.unwrap_or(64).max(0) as usize,\n        )';
        case 'Curve.lineIntersect':
            return 'crate::Client::line_intersect(options.a1, options.a2, options.b1, options.b2)';
        case 'Curve.fit':
            return 'crate::Client::curve_fit(options.points, options.tolerance)';
        case 'Curve.stroke':
            return 'crate::Client::curve_stroke(\n            options.points,\n            options.width,\n            options.closed.unwrap_or(false),\n        )';
        case 'Curve.boolean':
            return 'crate::Client::curve_boolean(options.subject, options.clip, options.operation)';
        case 'Easing.applyEasing':
            return 'crate::Client::apply_easing(options.easing, options.t)';
        case 'Easing.easingValue':
            return 'crate::Client::easing_value(options.t, options.easing.unwrap_or_default())';
        case 'Parsing.parseOsu':
            return 'crate::Client::parse_beatmap(&options.text)';
        case 'Parsing.parseOsb':
            return 'crate::Client::parse_osb(&options.text)';
        case 'IO.exportOsu':
            return 'crate::Client::export_osu(options.beatmap)';
        case 'IO.importOsz':
            return 'crate::Client::import_osz(&options.path, &options.output_dir)';
        case 'IO.exportOsz':
            return 'crate::Client::export_osz(&options.output, options.files)';
        case 'Easing.getOriginVector':
            return 'crate::Client::get_origin_vector(options.origin, options.width, options.height)';
        case 'Easing.inScreenBounds':
            return 'crate::Client::in_screen_bounds(\n            options.position,\n            options.size,\n            options.rotation,\n            options.origin,\n        )';
        case 'Audio.fft':
            return 'crate::Client::fft(\n            &options.path,\n            options.time.unwrap_or(0.0),\n            options.magnitudes.unwrap_or(64).max(0) as usize,\n        )';
        case 'Audio.getFft':
            return [
                'let sb = self.sb.as_mut().ok_or_else(|| {',
                '            Error::Bridge("Audio.getFft needs a runtime".to_string())',
                '        })?;',
                '        let mut request = json!({',
                '            "op": "Audio.getFft",',
                '            "time": options.time,',
                '            "magnitudes": options.magnitudes,',
                '        });',
                '        if let Some(cutoff) = options.cutoff { request["cutoff"] = json!(cutoff); }',
                '        if let Some(easing) = options.easing { request["easing"] = json!(easing); }',
                '        sb.exec(request)',
            ].join('\n');
        case 'Audio.audioDuration':
            return [
                'let sb = self.sb.as_mut().ok_or_else(|| {',
                '            Error::Bridge("Audio.audioDuration needs a runtime".to_string())',
                '        })?;',
                '        let result: models::AudioDurationResult = sb.exec(json!({',
                '            "op": "Audio.audioDuration"',
                '        }))?;',
                '        Ok(result.audio_duration)',
            ].join('\n');
        case 'Audio.getFftFrequency':
            return [
                'let sb = self.sb.as_mut().ok_or_else(|| {',
                '            Error::Bridge("Audio.getFftFrequency needs a runtime".to_string())',
                '        })?;',
                '        let mut request = json!({ "op": "Audio.getFftFrequency" });',
                '        if let Some(path) = options.path { request["path"] = json!(path); }',
                '        if let Some(custom) = options.custom_frequency { request["customFrequency"] = json!(custom); }',
                '        let result: models::ScalarResult = sb.exec(request)?;',
                '        Ok(result.value)',
            ].join('\n');
        case 'Diagnostics.diagnoseOsb':
            return 'crate::Client::diagnose_osb(&options.text)';
        case 'Diagnostics.diagnoseOsu':
            return 'crate::Client::diagnose_osu(&options.text)';
        case 'Optimize.optimizeOsb':
            return 'crate::Client::optimize_osb(&options.text, options.options)';
        case 'Optimize.optimizeOsu':
            return 'crate::Client::optimize_osu(&options.text)';
        case 'Image.info':
            return 'crate::Client::image_info(&options.path)';
        case 'Image.process':
            return 'crate::Client::image_process(&options.path, &options.output, options.options)';
        case 'ImageGen.renderShapes':
            return 'crate::Client::render_shapes(models::RenderShapesRequest {\n            background: options.background.map(|value| Some(Box::new(value))),\n            height: options.height,\n            output: options.output,\n            shapes: options.shapes,\n            supersample: options.supersample.map(Some),\n            width: options.width,\n        })';
        case 'ImageGen.packAtlas':
            return 'crate::Client::pack_atlas(models::AtlasRequest {\n            max_width: options.max_width,\n            output: options.output,\n            padding: options.padding.map(Some),\n            paths: options.paths,\n        })';
        case 'Media.info':
            return 'crate::Client::media_info_request(models::MediaInfoRequest {\n            ffprobe_path: options.ffprobe_path.map(Some),\n            path: options.path,\n        })';
        case 'Media.extractFrames':
            return 'crate::Client::extract_frames(models::ExtractFramesRequest {\n            count: options.count.map(Some),\n            end: options.end.map(Some),\n            ffmpeg_path: options.ffmpeg_path.map(Some),\n            fps: options.fps.map(Some),\n            height: options.height.map(Some),\n            input: options.input,\n            output_dir: options.output_dir,\n            pixel_format: options.pixel_format.map(Some),\n            start: options.start.map(Some),\n            width: options.width.map(Some),\n        })';
        case 'Media.encodeVideo':
            return 'crate::Client::encode_video(models::EncodeVideoRequest {\n            codec: options.codec.map(Some),\n            crf: options.crf.map(Some),\n            ffmpeg_path: options.ffmpeg_path.map(Some),\n            ffprobe_path: options.ffprobe_path.map(Some),\n            fps: options.fps,\n            input_pattern: options.input_pattern,\n            output: options.output,\n            pixel_format: options.pixel_format.map(Some),\n        })';
        case 'Media.exportStoryboardVideo':
            return `crate::Client::export_storyboard_video(${rustStoryboardVideoRequest()})`;
        case 'Media.exportStoryboardGIF':
            return `crate::Client::export_storyboard_gif(${rustStoryboardVideoRequest()})`;
        case 'Media.exportStoryboardFrames':
            return `crate::Client::export_storyboard_frames(${rustStoryboardVideoRequest()})`;
        case 'Media.extractAudio':
            return 'crate::Client::extract_audio_request(models::ExtractAudioRequest {\n            ffmpeg_path: options.ffmpeg_path.map(Some),\n            input: options.input,\n            output: options.output,\n        })';
        case 'Scene2d.createNode':
            return 'crate::Client::scene2d_create_node(models::Scene2dCreateNodeRequest {\n            layer: Some(options.layer),\n            layer_handle: None,\n            name: Some(options.name),\n        })';
        case 'Scene3d.createNode':
            return 'crate::Client::scene3d_create_node(models::Node3dCreateRequest { layer: options.layer.map(Some), layer_handle: None, name: options.name.map(Some) })';
        case 'Helpers.call':
            return 'helper("Helpers.call", options)';
        case 'Helpers.commands':
            return 'helper_command_list("Helpers.commands", options)';
        case 'Command.call':
            return 'helper_command_list("Command.call", options)';
        case 'Helpers.keyframes':
            return 'helper("Helpers.keyframes", options)';
        default:
            throw new Error(`osb_client (rust): no body for ${key}`);
    }
}

function rustRuntimeResultType(tag: string, op: Operation): string {
    if (tag === 'Generator' && op.name === 'beatmap') return 'Option<models::Beatmap>';
    if (tag === 'Generator' && op.name === 'controlPointAt') {
        return 'Option<models::ControlPoint>';
    }
    if (tag === 'Generator' && op.name === 'getLayer') return "Layer<'_>";
    if (tag === 'Generator' && op.name === 'getGroup') return "Group<'_>";
    if (tag === 'Generator' && op.name === 'createGroup') return "Group<'_>";
    if (tag === 'Generator' && op.name === 'createAudio') return "Audio<'_>";
    if (
        (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') &&
        osbClientResultInfo(tag, op).kind === 'sprite'
    ) {
        return "Sprite<'_>";
    }
    if (
        (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') &&
        osbClientResultInfo(tag, op).kind === 'animation'
    ) {
        return "Animation<'_>";
    }
    if (
        (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') &&
        osbClientResultInfo(tag, op).kind === 'sample'
    )
        return "Sample<'_>";
    if ((tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') && op.name === 'createGroup')
        return "Group<'_>";
    return rustResultType(tag, op);
}

function rustGeneratorLookupBody(tag: string, op: Operation): string {
    const lines = [
        '        let lookup = key.into_object_lookup();',
        '        let mut request = serde_json::Map::new();',
        '        match lookup {',
        '            crate::ObjectLookup::Index(index) => { request.insert("index".to_string(), json!(index)); }',
        '            crate::ObjectLookup::Name(name) => { request.insert("name".to_string(), json!(name)); }',
        '        }',
        `        request.insert("op".to_string(), json!("${tag}.${op.name}"));`,
        '        let request = serde_json::Value::Object(request);',
    ];
    if (op.name === 'getScene') {
        lines.push(
            '        let mut value = self.sb.exec::<serde_json::Value>(request)?;',
            '        if let Some(scene) = value.get("scene2d") { value = scene.clone(); }',
            '        let value = serde_json::from_value::<models::Scene2d>(value)?;',
            '        Ok(Scene2d::new(value))'
        );
        return lines.join('\n');
    }
    if (op.name === 'getGroup') {
        lines.push(
            '        let handle: models::LayerHandle = self.sb.exec(request)?;',
            '        Ok(Group { sb: &mut self.sb, handle })'
        );
        return lines.join('\n');
    }
    lines.push(rustResultBody(tag, op, type => `self.sb.exec::<${type}>(request)`, '        '));
    return lines.join('\n');
}

function rustGenericRuntimeBody(
    tag: string,
    op: Operation,
    option: OptionModel | undefined
): string {
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const lines: string[] = [];
    if (hasOptions) {
        lines.push(`let options: ${option!.name} = options.into();`);
        lines.push('let mut request = match serde_json::to_value(options)? {');
        lines.push('    serde_json::Value::Object(object) => object,');
        lines.push('    _ => serde_json::Map::new(),');
        lines.push('};');
    } else {
        lines.push('let mut request = serde_json::Map::new();');
    }
    if (tag === 'Sprite' || tag === 'Animation') {
        lines.push('request.insert("layer".to_string(), json!(self.handle.layer));');
        lines.push('request.insert("sprite".to_string(), json!(self.handle.sprite));');
    } else if (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') {
        const layerHandle =
            op.body === 'CreateSpriteRequest' ||
            op.body === 'CreateAnimationRequest' ||
            op.body === 'CreateSampleRequest';
        lines.push(
            `request.insert("${layerHandle ? 'layerHandle' : 'layer'}".to_string(), json!(self.handle.layer));`
        );
    } else if (tag === 'Sample' && op.name !== 'create') {
        lines.push('request.insert("layer".to_string(), json!(self.layer));');
        lines.push('request.insert("sample".to_string(), json!(self.sample));');
    }
    lines.push(`request.insert("op".to_string(), json!("${tag}.${op.name}"));`);
    lines.push('let request = serde_json::Value::Object(request);');
    lines.push(rustResultBody(tag, op, type => `self.sb.exec::<${type}>(request)`, '        '));
    return lines.map(line => `        ${line}`).join('\n');
}

function rustRuntimeBody(tag: string, op: Operation): string {
    if (tag === 'Generator' && isGeneratorObjectGetter(tag, op)) {
        return rustGeneratorLookupBody(tag, op);
    }
    const key = `${tag}.${op.name}`;
    switch (key) {
        case 'Generator.beatmap':
            return 'self.sb.exec(json!({ "op": "Generator.beatmap" }))';
        case 'Generator.controlPointAt':
            return 'self.sb.exec(json!({ "op": "Generator.controlPointAt", "time": options.time }))';
        case 'Generator.importOsb':
            return [
                'let mut request = json!({ "op": "Generator.importOsb", "path": options.path });',
                'if let Some(detect_loops) = options.detect_loops { request["detectLoops"] = json!(detect_loops); }',
                'let result: models::ImportOsbResult = self.sb.exec(request)?;',
                'Ok(result.sprite_count)',
            ].join('\n');
        case 'Generator.getLayer':
            return [
                'let mut request = json!({ "op": "Generator.getLayer" });',
                'if let Some(name) = options.name { request["name"] = json!(name); }',
                'if let Some(index) = options.index { request["index"] = json!(index); }',
                'if let Some(osb_layer) = options.osb_layer { request["osbLayer"] = json!(osb_layer); }',
                'let result: models::LayerHandle = self.sb.exec(request)?;',
                'Ok(Layer { sb: &mut self.sb, handle: result })',
            ].join('\n');
        case 'Generator.createGroup':
            return [
                'let mut request = json!({ "op": "Generator.createGroup" });',
                'if let Some(name) = options.name { request["name"] = json!(name); }',
                'if let Some(index) = options.index { request["index"] = json!(index); }',
                'if let Some(osb_layer) = options.osb_layer { request["osbLayer"] = json!(osb_layer); }',
                'let result: models::LayerHandle = self.sb.exec(request)?;',
                'Ok(Group { sb: &mut self.sb, handle: result })',
            ].join('\n');
        case 'Generator.createAudio':
            return [
                'let _: models::OkResult = self.sb.exec(json!({ "op": "Generator.createAudio" }))?;',
                'Ok(Audio { sb: Some(&mut self.sb) })',
            ].join('\n');
        case 'Generator.audioDuration':
            return [
                'let result: models::AudioDurationResult = self.sb.exec(json!({ "op": "Generator.audioDuration" }))?;',
                'Ok(result.audio_duration)',
            ].join('\n');
        case 'Generator.beginTransaction':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Generator.beginTransaction" }))?;\n        Ok(())';
        case 'Generator.commitTransaction':
            return 'let result: models::BoolResult = self.sb.exec(json!({ "op": "Generator.commitTransaction" }))?;\n        Ok(result.value)';
        case 'Generator.rollbackTransaction':
            return 'let result: models::BoolResult = self.sb.exec(json!({ "op": "Generator.rollbackTransaction" }))?;\n        Ok(result.value)';
        case 'Generator.getCamera':
        case 'Generator.getCamera2d':
        case 'Generator.getCamera3d':
        case 'Generator.getWorld':
        case 'Generator.getNode':
        case 'Generator.getNode2d':
        case 'Generator.getNode3d':
        case 'Generator.getScene':
            return [
                'let lookup = key.into_object_lookup();',
                `let mut request = json!({ "op": "Generator.${op.name}" });`,
                'match lookup { crate::ObjectLookup::Index(index) => request["index"] = json!(index), crate::ObjectLookup::Name(name) => request["name"] = json!(name) }',
                'self.sb.exec(request)',
            ].join('\n');
        case 'Generator.getGroup':
            return [
                'let lookup = key.into_object_lookup();',
                'let mut request = json!({ "op": "Generator.getGroup" });',
                'match lookup { crate::ObjectLookup::Index(index) => request["index"] = json!(index), crate::ObjectLookup::Name(name) => request["name"] = json!(name) }',
                'let handle: models::LayerHandle = self.sb.exec(request)?;',
                'Ok(Group { sb: &mut self.sb, handle })',
            ].join('\n');
        case 'Generator.loadBeatmap':
            return 'self.sb.exec(json!({ "op": "Generator.loadBeatmap", "text": options.text }))';
        case 'Generator.random':
            return 'let result: models::RandomResult = self.sb.exec(json!({ "op": "Generator.random", "max": options.max, "min": options.min }))?;\n        Ok(result.value)';
        case 'Generator.spriteCount':
            return 'let result: models::SpriteCountResult = self.sb.exec(json!({ "op": "Generator.spriteCount" }))?;\n        Ok(result.sprite_count)';
        case 'Generator.storyboard':
            return 'self.sb.exec(json!({ "op": "Generator.storyboard" }))';
        case 'Generator.timingPointAt':
            return 'self.sb.exec(json!({ "op": "Generator.timingPointAt", "time": options.time }))';
        case 'Layer.addIndex':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.addIndex", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(())';
        case 'Layer.changePosition':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;\n        Ok(())';
        case 'Layer.flush':
            return 'let result: models::GroupFlushResult = self.sb.exec(json!({ "op": "Layer.flush", "layer": self.handle.layer }))?;\n        Ok(result.removed)';
        case 'Layer.createAnimation':
            return [
                'let handle: models::Handle = self.sb.exec(json!({',
                '            "op": "Layer.createAnimation",',
                '            "layerHandle": self.handle.layer,',
                '            "path": options.path,',
                '            "frames": options.frames,',
                '            "frameDelay": options.frame_delay,',
                '            "loopType": options.loop_type,',
                '            "origin": options.origin,',
                '            "position": options.position,',
                '        }))?;',
                '        Ok(Animation { sprite: Sprite { sb: &mut *self.sb, handle } })',
            ].join('\n');
        case 'Layer.createSample':
            return [
                'let mut request = json!({',
                '            "op": "Layer.createSample",',
                '            "layerHandle": self.handle.layer,',
                '            "path": options.path,',
                '            "time": options.time,',
                '            "volume": options.volume.unwrap_or(100.0),',
                '        });',
                '        if let Some(layer) = options.layer { request["layer"] = json!(layer); }',
                '        let handle: models::SampleHandle = self.sb.exec(request)?;',
                '        Ok(Sample { sb: &mut *self.sb, layer: handle.layer, sample: handle.sample })',
            ].join('\n');
        case 'Layer.getSprite':
            return 'let handle: models::Handle = self.sb.exec(json!({ "op": "Layer.getSprite", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(Sprite { sb: &mut *self.sb, handle })';
        case 'Layer.getAnimation':
            return 'let handle: models::Handle = self.sb.exec(json!({ "op": "Layer.getAnimation", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(Animation { sprite: Sprite { sb: &mut *self.sb, handle } })';
        case 'Layer.getSample':
            return 'let handle: models::SampleHandle = self.sb.exec(json!({ "op": "Layer.getSample", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(Sample { sb: &mut *self.sb, layer: handle.layer, sample: handle.sample })';
        case 'Group.getSprite':
            return 'let handle: models::Handle = self.sb.exec(json!({ "op": "Group.getSprite", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(Sprite { sb: &mut *self.sb, handle })';
        case 'Group.getAnimation':
            return 'let handle: models::Handle = self.sb.exec(json!({ "op": "Group.getAnimation", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(Animation { sprite: Sprite { sb: &mut *self.sb, handle } })';
        case 'Group.getSample':
            return 'let handle: models::SampleHandle = self.sb.exec(json!({ "op": "Group.getSample", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(Sample { sb: &mut *self.sb, layer: handle.layer, sample: handle.sample })';
        case 'Layer.createGroup':
            return 'let handle: models::LayerHandle = self.sb.exec(json!({ "op": "Layer.createGroup", "layer": self.handle.layer }))?;\n        Ok(Group { sb: &mut *self.sb, handle })';
        case 'Layer.createSprite':
            return [
                'let mut request = json!({',
                '            "op": "Layer.createSprite",',
                '            "layerHandle": self.handle.layer,',
                '            "path": options.path,',
                '            "origin": options.origin,',
                '        });',
                '        if let Some(position) = options.position { request["position"] = json!(position); }',
                '        if let Some(layer) = options.layer { request["layer"] = json!(layer); }',
                '        let handle: models::Handle = self.sb.exec(request)?;',
                '        Ok(Sprite { sb: &mut *self.sb, handle })',
            ].join('\n');
        case 'Layer.discard':
            return 'let result: models::GroupDiscardResult = self.sb.exec(json!({ "op": "Layer.discard", "layer": self.handle.layer }))?;\n        Ok(result.layer_count)';
        case 'Layer.discardSprite':
            return 'let result: models::BoolResult = self.sb.exec(json!({ "op": "Layer.discardSprite", "layer": self.handle.layer, "sprite": sprite }))?;\n        Ok(result.value)';
        case 'Layer.indexes':
            return 'self.sb.exec(json!({ "op": "Layer.indexes", "layer": self.handle.layer }))';
        case 'Layer.moveToBottom':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.moveToBottom", "layer": self.handle.layer }))?;\n        Ok(())';
        case 'Layer.moveToTop':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.moveToTop", "layer": self.handle.layer }))?;\n        Ok(())';
        case 'Layer.reverseDepth':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;\n        Ok(())';
        case 'Group.addIndex':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Group.addIndex", "layer": self.handle.layer, "index": options.index }))?;\n        Ok(())';
        case 'Group.changePosition':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Group.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;\n        Ok(())';
        case 'Group.clearAllCommands':
            return [
                'let mut request = json!({ "op": "Group.clearAllCommands", "layer": self.handle.layer });',
                'if let Some(from_time) = options.from_time { request["fromTime"] = json!(from_time); }',
                'if let Some(to_time) = options.to_time { request["toTime"] = json!(to_time); }',
                'if let Some(clean_cut) = options.clean_cut { request["cleanCut"] = json!(clean_cut); }',
                'let result: models::BoolResult = self.sb.exec(request)?;',
                'Ok(result.value)',
            ].join('\n');
        case 'Group.clearCommands':
            return [
                'let mut request = json!({ "op": "Group.clearCommands", "layer": self.handle.layer, "kind": options.kind });',
                'if let Some(from_time) = options.from_time { request["fromTime"] = json!(from_time); }',
                'if let Some(to_time) = options.to_time { request["toTime"] = json!(to_time); }',
                'if let Some(clean_cut) = options.clean_cut { request["cleanCut"] = json!(clean_cut); }',
                'let result: models::BoolResult = self.sb.exec(request)?;',
                'Ok(result.value)',
            ].join('\n');
        case 'Group.flush':
            return 'let result: models::GroupFlushResult = self.sb.exec(json!({ "op": "Group.flush", "layer": self.handle.layer }))?;\n        Ok(result.removed)';
        case 'Group.command':
            return [
                'let mut request = json!({',
                '            "op": "Group.command",',
                '            "layer": self.handle.layer,',
                '            "kind": options.kind,',
                '            "startTime": options.start_time,',
                '            "endTime": options.end_time,',
                '            "easing": options.easing,',
                '        });',
                '        if let Some(start) = options.start { request["start"] = json!(start); }',
                '        if let Some(end) = options.end { request["end"] = json!(end); }',
                '        if let Some(parameter) = options.parameter { request["parameter"] = json!(parameter); }',
                '        let _: models::OkResult = self.sb.exec(request)?;',
                '        Ok(())',
            ].join('\n');
        case 'Group.commandStats':
            return 'self.sb.exec(json!({ "op": "Group.commandStats", "layer": self.handle.layer }))';
        case 'Group.commands':
            return 'self.sb.exec(json!({ "op": "Group.commands", "layer": self.handle.layer }))';
        case 'Group.createAnimation':
            return [
                'let handle: models::Handle = self.sb.exec(json!({',
                '            "op": "Group.createAnimation",',
                '            "layerHandle": self.handle.layer,',
                '            "path": options.path,',
                '            "frames": options.frames,',
                '            "frameDelay": options.frame_delay,',
                '            "loopType": options.loop_type,',
                '            "origin": options.origin,',
                '            "position": options.position,',
                '        }))?;',
                '        Ok(Animation { sprite: Sprite { sb: &mut *self.sb, handle } })',
            ].join('\n');
        case 'Group.createGroup':
            return 'let handle: models::LayerHandle = self.sb.exec(json!({ "op": "Group.createGroup", "layer": self.handle.layer }))?;\n        Ok(Group { sb: &mut *self.sb, handle })';
        case 'Group.createSample':
            return [
                'let handle: models::SampleHandle = self.sb.exec(json!({',
                '            "op": "Group.createSample",',
                '            "layerHandle": self.handle.layer,',
                '            "path": options.path,',
                '            "time": options.time,',
                '            "volume": options.volume.unwrap_or(100.0),',
                '        }))?;',
                '        Ok(Sample { sb: &mut *self.sb, layer: handle.layer, sample: handle.sample })',
            ].join('\n');
        case 'Group.createSprite':
            return [
                'let mut request = json!({',
                '            "op": "Group.createSprite",',
                '            "layerHandle": self.handle.layer,',
                '            "path": options.path,',
                '            "origin": options.origin,',
                '        });',
                '        if let Some(position) = options.position { request["position"] = json!(position); }',
                '        let handle: models::Handle = self.sb.exec(request)?;',
                '        Ok(Sprite { sb: &mut *self.sb, handle })',
            ].join('\n');
        case 'Group.discard':
            return 'let result: models::GroupDiscardResult = self.sb.exec(json!({ "op": "Group.discard", "layer": self.handle.layer }))?;\n        Ok(result.layer_count)';
        case 'Group.discardSprite':
            return 'let result: models::BoolResult = self.sb.exec(json!({ "op": "Group.discardSprite", "layer": self.handle.layer, "sprite": sprite }))?;\n        Ok(result.value)';
        case 'Group.indexes':
            return 'self.sb.exec(json!({ "op": "Group.indexes", "layer": self.handle.layer }))';
        case 'Group.inScreenBounds':
            return [
                'let mut request = json!({',
                '            "op": "Group.inScreenBounds",',
                '            "layer": self.handle.layer,',
                '            "time": options.time,',
                '            "size": options.size,',
                '        });',
                '        if let Some(bounds) = options.bounds { request["bounds"] = json!(bounds); }',
                '        if let Some(origin_offset) = options.origin_offset { request["originOffset"] = json!(origin_offset); }',
                '        let result: models::BoolResult = self.sb.exec(request)?;',
                '        Ok(result.value)',
            ].join('\n');
        case 'Group.isActive':
            return 'let result: models::BoolResult = self.sb.exec(json!({ "op": "Group.isActive", "layer": self.handle.layer, "time": options.time }))?;\n        Ok(result.value)';
        case 'Group.moveToBottom':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Group.moveToBottom", "layer": self.handle.layer }))?;\n        Ok(())';
        case 'Group.moveToTop':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Group.moveToTop", "layer": self.handle.layer }))?;\n        Ok(())';
        case 'Group.reverseDepth':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Group.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;\n        Ok(())';
        case 'Group.samples':
            return 'self.sb.exec(json!({ "op": "Group.samples", "layer": self.handle.layer }))';
        case 'Group.setInitialState':
            return [
                'let mut request = json!({ "op": "Group.setInitialState", "layer": self.handle.layer });',
                'if let Some(position) = options.position { request["position"] = json!(position); }',
                'if let Some(scale) = options.scale { request["scale"] = json!(scale); }',
                'if let Some(rotation) = options.rotation { request["rotation"] = json!(rotation); }',
                'if let Some(opacity) = options.opacity { request["opacity"] = json!(opacity); }',
                'if let Some(color) = options.color { request["color"] = json!(color); }',
                'if let Some(anchor) = options.anchor { request["anchor"] = json!(anchor); }',
                'if let Some(additive) = options.additive { request["additive"] = json!(additive); }',
                'if let Some(flip_h) = options.flip_h { request["flipH"] = json!(flip_h); }',
                'if let Some(flip_v) = options.flip_v { request["flipV"] = json!(flip_v); }',
                'self.sb.exec(request)',
            ].join('\n');
        case 'Group.sprites':
            return 'self.sb.exec(json!({ "op": "Group.sprites", "layer": self.handle.layer }))';
        case 'Group.stateAt':
            return 'self.sb.exec(json!({ "op": "Group.stateAt", "layer": self.handle.layer, "time": options.time }))';
        case 'Group.timeRange':
            return 'self.sb.exec(json!({ "op": "Group.timeRange", "layer": self.handle.layer }))';
        case 'Sprite.command':
            return [
                'let mut request = json!({',
                '            "op": "Sprite.command",',
                '            "kind": options.kind,',
                '            "layer": self.handle.layer,',
                '            "sprite": self.handle.sprite,',
                '            "startTime": options.start_time,',
                '            "endTime": options.end_time,',
                '            "easing": options.easing,',
                '        });',
                '        if let Some(start) = options.start { request["start"] = json!(start); }',
                '        if let Some(end) = options.end { request["end"] = json!(end); }',
                '        if let Some(parameter) = options.parameter { request["parameter"] = json!(parameter); }',
                '        let _: models::OkResult = self.sb.exec(request)?;',
                '        Ok(())',
            ].join('\n');
        case 'Sprite.endGroup':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.endGroup", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;\n        Ok(())';
        case 'Sprite.info':
            return 'self.sb.exec(json!({ "op": "Sprite.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))';
        case 'Sprite.startLoopGroup':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startLoopGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "startTime": options.start_time, "count": options.count }))?;\n        Ok(())';
        case 'Sprite.startTriggerGroup':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startTriggerGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "name": options.name, "startTime": options.start_time, "endTime": options.end_time, "group": options.group }))?;\n        Ok(())';
        case 'Sprite.stateAt':
            return 'self.sb.exec(json!({ "op": "Sprite.stateAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))';
        case 'Animation.endTime':
            return 'let result: models::ScalarResult = self.sb.exec(json!({ "op": "Animation.endTime", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;\n        Ok(result.value)';
        case 'Animation.frameAt':
            return 'self.sb.exec(json!({ "op": "Animation.frameAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))';
        case 'Animation.info':
            return 'self.sb.exec(json!({ "op": "Animation.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))';
        case 'Animation.loopDuration':
            return 'let result: models::ScalarResult = self.sb.exec(json!({ "op": "Animation.loopDuration", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;\n        Ok(result.value)';
        case 'Animation.texturePathAt':
            return 'let result: models::StringResult = self.sb.exec(json!({ "op": "Animation.texturePathAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))?;\n        Ok(result.value)';
        case 'Sample.create':
            return [
                'let mut request = json!({ "op": "Sample.create", "path": options.path, "time": options.time, "volume": options.volume.unwrap_or(100.0) });',
                'if let Some(layer) = options.layer { request["layer"] = json!(layer); }',
                'let handle: models::SampleHandle = self.sb.exec(request)?;',
                'Ok(Sample { sb: &mut *self.sb, layer: handle.layer, sample: handle.sample })',
            ].join('\n');
        case 'Sample.info':
            return 'self.sb.exec(json!({ "op": "Sample.info", "layer": self.layer, "sample": self.sample }))';
        case 'Sample.setExclude':
            return 'let _: models::OkResult = self.sb.exec(json!({ "op": "Sample.setExclude", "layer": self.layer, "sample": self.sample, "exclude": options.exclude }))?;\n        Ok(())';
        case 'Sample.writeOsb':
            return 'let _ = &options;\n        let result: models::StringResult = self.sb.exec(json!({ "op": "Sample.writeOsb", "layer": self.layer, "sample": self.sample }))?;\n        Ok(result.value)';
        default:
            throw new Error(`osb_client (rust): no runtime body for ${key}`);
    }
}

/**
 * Whether the Rust osb_client emitter has a typed body for an operation. The Rust
 * osb_client layer is completed in R5; until then unsupported new operations stay in
 * the raw generated client/models rather than breaking the whole SDK pipeline.
 */
function isRustOsbClientOp(tag: string, op: Operation, contract?: Contract): boolean {
    if (runtimeValueTags.has(tag)) return true;
    try {
        if ((rustRuntimeTags as readonly string[]).includes(tag)) {
            rustRuntimeBody(tag, op);
        } else {
            rustBody(tag, op);
        }
        return true;
    } catch {
        if ((rustRuntimeTags as readonly string[]).includes(tag)) {
            try {
                rustGenericRuntimeBody(tag, op, contract ? optionFor(contract, op) : undefined);
                return true;
            } catch {
                return false;
            }
        }
        return false;
    }
}

function rustFieldName(tag: string): string {
    return tag === 'Loop' ? 'r#loop' : snake(tag);
}

function rustStatelessBody(tag: string, op: Operation, option: OptionModel | undefined): string {
    try {
        return rustBody(tag, op);
    } catch {
        // Fall back to the generic JSON bridge for operations without a bespoke body.
    }
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const id = `${tag}.${op.name}`;
    const request = hasOptions
        ? `let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("${id}"));
        }`
        : `let request = json!({ "op": "${id}" });`;
    const info = osbClientResultInfo(tag, op);
    const resultType = rustResultType(tag, op);
    if (info.kind === 'void') {
        return `${request}
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())`;
    }
    if (
        info.kind === 'raw' ||
        info.kind === 'point' ||
        info.kind === 'spriteClient' ||
        info.kind === 'layerClient' ||
        info.kind === 'groupClient' ||
        info.kind === 'audioClient'
    ) {
        return `${request}
        crate::client::call::<${resultType}>(request)`;
    }
    const property = info.property ?? 'value';
    return `${request}
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value.get("${property}").cloned().unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<${resultType}>(value)?)`;
}

function rustMethod(tag: string, op: Operation, option: OptionModel | undefined): string {
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const args = hasOptions ? `, options: impl Into<${option!.name}>` : '';
    const conversion = hasOptions ? `        let options: ${option!.name} = options.into();\n` : '';
    const doc = op.description ? `    /// ${op.description.replace(/\s+/g, ' ').trim()}\n` : '';
    const allow = op.name === 'new' ? '    #[allow(clippy::new_ret_no_self)]\n' : '';
    return `${doc}${allow}    pub fn ${rustMethodName(op.name)}(${args ? args.slice(2) : ''}) -> Result<${rustResultType(
        tag,
        op
    )}, Error> {\n${conversion}        ${rustStatelessBody(tag, op, option)}\n    }`;
}

const rustSceneTags = new Set(Object.keys(clientParent).filter(tag => isValueTag(tag)));

function rustSceneOperations(contract: Contract, tag: string): { op: Operation; owner: string }[] {
    const result: { op: Operation; owner: string }[] = [];
    const seen = new Set<string>();
    const push = (op: Operation, owner: string) => {
        if (seen.has(op.name)) return;
        seen.add(op.name);
        result.push({ op, owner });
    };
    for (const op of contract.operations.get(tag) ?? []) {
        push(op, inheritedOperationOwner(contract, tag, op.name) ?? tag);
    }
    for (const ancestor of ancestorsOf(tag)) {
        for (const op of contract.operations.get(ancestor) ?? []) {
            push(op, inheritedOperationOwner(contract, ancestor, op.name) ?? ancestor);
        }
    }
    return result;
}

function rustRuntimeMethod(tag: string, op: Operation, option: OptionModel | undefined): string {
    const hasOptions = (option?.properties.length ?? 0) > 0;
    const specialLookup = tag === 'Generator' && isGeneratorObjectGetter(tag, op);
    const specialHandle =
        (tag === 'Layer' || tag === 'Group' || tag === 'EffectLayer') &&
        op.body === 'HandleRequest';
    const usesOptions = hasOptions && !specialLookup && !specialHandle;
    const doc = op.description ? `    /// ${op.description.replace(/\s+/g, ' ').trim()}\n` : '';
    const args = specialLookup
        ? ', key: impl crate::IntoObjectLookup'
        : specialHandle
          ? ', sprite: i32'
          : usesOptions
            ? `, options: impl Into<${option!.name}>`
            : '';
    let body: string;
    try {
        body = rustRuntimeBody(tag, op);
    } catch {
        body = rustGenericRuntimeBody(tag, op, option);
    }
    const conversion =
        usesOptions && !body.includes(`let options: ${option!.name}`)
            ? `        let options: ${option!.name} = options.into();\n`
            : '';
    return `${doc}    pub fn ${rustMethodName(op.name)}(&mut self${args}) -> Result<${rustRuntimeResultType(
        tag,
        op
    )}, Error> {\n${conversion}        ${body}\n    }`;
}

function emitAudioClass(operations: Operation[], contract: Contract): string {
    const methods = operations
        .map(op => {
            const option = optionFor(contract, op);
            const hasOptions = (option?.properties.length ?? 0) > 0;
            const args = hasOptions ? `, options: impl Into<${option!.name}>` : '';
            const conversion = hasOptions
                ? `        let options: ${option!.name} = options.into();\n`
                : '';
            const doc = op.description
                ? `    /// ${op.description.replace(/\s+/g, ' ').trim()}\n`
                : '';
            const mutable =
                op.name === 'getFft' || op.name === 'getFftFrequency' || op.name === 'audioDuration'
                    ? '&mut self'
                    : '&self';
            return `${doc}    pub fn ${rustMethodName(op.name)}(${mutable}${args}) -> Result<${rustResultType(
                'Audio',
                op
            )}, Error> {\n${conversion}        ${rustBody('Audio', op)}\n    }`;
        })
        .join('\n\n');
    return `/// The osb_client \`Audio\` client. \`fft\` is stateless; \`get_fft\` and
/// \`audio_duration\` need a live runtime.
pub struct Audio<'a> {
    sb: Option<&'a mut crate::Runtime>,
}

impl<'a> Audio<'a> {
${methods}
}

impl crate::Disposable for Audio<'_> {
    fn dispose(self) {
        let _ = self;
    }
}`;
}

function emitRuntimeClass(tag: string, operations: Operation[], contract: Contract): string {
    const methods = operations
        .filter(op => isRustOsbClientOp(tag, op, contract))
        .map(op => rustRuntimeMethod(tag, op, optionFor(contract, op)))
        .join('\n\n');
    if (tag === 'Generator') {
        return `/// The osb_client \`Generator\` client owning a live storyboard runtime.
///
/// This is the only runtime client initialized explicitly. Remember to call
/// \`dispose\` or drop it after use to release its native runtime.
pub struct Generator {
    sb: crate::Runtime,
}

impl Default for Generator {
    fn default() -> Self {
        Self::new(GeneratorOptions::default())
    }
}

impl Generator {
    /// Creates a generator runtime with the given options or storyboard resolution.
    pub fn new(options: impl Into<GeneratorOptions>) -> Self {
        let options = options.into();
        crate::client::set_filesystem(options.context.filesystem);
        let width = options.context.width.unwrap_or(640.0);
        let height = options.context.height.unwrap_or(480.0);
        Generator {
            sb: crate::Runtime::new(width as f32, height as f32),
        }
    }

${methods}
}

impl crate::Disposable for Generator {
    fn dispose(self) {
        let _ = self;
    }
}

impl Drop for Generator {
    fn drop(&mut self) {
        let _ = &mut self.sb;
    }
}`;
    }
    if (tag === 'Sprite') {
        return `/// The osb_client \`Sprite\` client bound to a live runtime.
pub struct Sprite<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::Handle,
}

impl<'a> Sprite<'a> {
    /// The sprite's layer handle.
    pub fn layer(&self) -> i32 {
        self.handle.layer
    }

    /// The sprite's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.handle.sprite
    }

${methods}

${rustCommandExtras('Sprite')}
}

impl crate::Disposable for Sprite<'_> {
    fn dispose(self) {
        let _ = self;
    }
}`;
    }
    if (tag === 'Animation') {
        const spriteMethods = methods
            .replaceAll('self.handle', 'self.sprite.handle')
            .replaceAll('self.sb', 'self.sprite.sb');
        return `/// The osb_client \`Animation\` client bound to a live runtime.
pub struct Animation<'a> {
    sprite: Sprite<'a>,
}

impl<'a> Animation<'a> {
    /// The animation's layer handle.
    pub fn layer(&self) -> i32 {
        self.sprite.layer()
    }

    /// The animation's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.sprite.sprite()
    }

${spriteMethods}
}

impl<'a> std::ops::Deref for Animation<'a> {
    type Target = Sprite<'a>;
    fn deref(&self) -> &Self::Target {
        &self.sprite
    }
}

impl<'a> std::ops::DerefMut for Animation<'a> {
    fn deref_mut(&mut self) -> &mut Self::Target {
        &mut self.sprite
    }
}

impl crate::Disposable for Animation<'_> {
    fn dispose(self) {
        let _ = self;
    }
}`;
    }
    if (tag === 'Sample') {
        return `/// The osb_client \`Sample\` client bound to a live runtime.
pub struct Sample<'a> {
    sb: &'a mut crate::Runtime,
    layer: i32,
    sample: i32,
}

impl<'a> Sample<'a> {
    /// The sample's layer handle.
    pub fn layer(&self) -> i32 {
        self.layer
    }

    /// The sample's index within its layer.
    pub fn sample(&self) -> i32 {
        self.sample
    }

${methods}
}

impl crate::Disposable for Sample<'_> {
    fn dispose(self) {
        let _ = self;
    }
}`;
    }
    if (tag === 'EffectLayer') {
        const effectMethods = methods
            .replaceAll('self.handle', 'self.layer.handle')
            .replaceAll('self.sb', 'self.layer.sb');
        return `/// The osb_client \`EffectLayer\` client bound to a live runtime.
pub struct EffectLayer<'a> {
    layer: Layer<'a>,
}

impl<'a> EffectLayer<'a> {
    /// The effect layer's handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.layer.handle()
    }

${effectMethods}
}

impl<'a> std::ops::Deref for EffectLayer<'a> {
    type Target = Layer<'a>;
    fn deref(&self) -> &Self::Target {
        &self.layer
    }
}

impl<'a> std::ops::DerefMut for EffectLayer<'a> {
    fn deref_mut(&mut self) -> &mut Self::Target {
        &mut self.layer
    }
}

impl crate::Disposable for EffectLayer<'_> {
    fn dispose(self) {
        let _ = self;
    }
}`;
    }
    const label = tag === 'Group' ? 'group' : 'layer';
    return `/// The osb_client \`${tag}\` client bound to a live runtime.
pub struct ${tag}<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::LayerHandle,
}

impl<'a> ${tag}<'a> {
    /// The ${label}'s handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.handle.clone()
    }

${methods}${tag === 'Group' ? `\n\n${rustCommandExtras('Group')}` : ''}
}

impl crate::Disposable for ${tag}<'_> {
    fn dispose(self) {
        let _ = self;
    }
}`;
}

/**
 * Typed command helpers on the osb_client `Sprite` (and, through `Deref`,
 * `Animation`) and `Group` clients, matching the other SDKs' `fade`/`move`/...
 * helpers over the generic `command` op.
 */
function rustCommandExtras(target: 'Sprite' | 'Group'): string {
    const handle =
        target === 'Sprite'
            ? '"layer": self.handle.layer, "sprite": self.handle.sprite,'
            : '"layer": self.handle.layer,';
    const noun = target === 'Sprite' ? 'sprite' : 'group';
    const easing = 'easing: impl Into<models::EasingValue>';
    const valued = (name: string, kind: string, type: string, doc: string) => `    /// ${doc}
    pub fn ${name}(
        &mut self,
        ${easing},
        start_time: f64,
        end_time: f64,
        start: ${type},
        end: ${type},
    ) -> Result<(), Error> {
        self.push_command("${kind}", easing.into(), start_time, end_time, json!(start), json!(end), None)
    }`;
    const flag = (name: string, variant: string, doc: string) => `    /// ${doc}
    pub fn ${name}(&mut self, start_time: f64, end_time: f64) -> Result<(), Error> {
        self.parameter(models::OsbEasing::None, start_time, end_time, models::ParameterType::${variant})
    }`;
    return [
        valued('move_', 'move', 'models::Vector2', `Adds a move command to the ${noun}.`),
        valued('move_x', 'moveX', 'f64', `Adds a horizontal move command to the ${noun}.`),
        valued('move_y', 'moveY', 'f64', `Adds a vertical move command to the ${noun}.`),
        valued('scale', 'scale', 'f64', `Adds a uniform scale command to the ${noun}.`),
        valued(
            'scale_vec',
            'scaleVec',
            'models::Vector2',
            `Adds a per-axis scale command to the ${noun}.`
        ),
        valued('rotate', 'rotate', 'f64', `Adds a rotation command (radians) to the ${noun}.`),
        valued('fade', 'fade', 'f64', `Adds a fade (opacity) command to the ${noun}.`),
        valued('color', 'color', 'models::Color4', `Adds an RGB color command to the ${noun}.`),
        valued(
            'color_hsb',
            'colorHsb',
            'models::Color4',
            `Adds a hue/saturation/brightness color command to the ${noun}.`
        ),
        valued(
            'anchor',
            'anchor',
            'models::Vector2',
            `Adds an origin-offset (anchor) command to the ${noun}.`
        ),
        `    /// Adds a \`parameter\` command (additive blending or a flip) to the ${noun}.
    pub fn parameter(
        &mut self,
        ${easing},
        start_time: f64,
        end_time: f64,
        parameter: models::ParameterType,
    ) -> Result<(), Error> {
        self.push_command("parameter", easing.into(), start_time, end_time, json!(1.0), json!(1.0), Some(parameter))
    }`,
        flag(
            'additive',
            'Additive',
            `Makes the ${noun} additive between \`start_time\` and \`end_time\`.`
        ),
        flag(
            'flip_h',
            'FlipHorizontal',
            `Flips the ${noun} horizontally between \`start_time\` and \`end_time\`.`
        ),
        flag(
            'flip_v',
            'FlipVertical',
            `Flips the ${noun} vertically between \`start_time\` and \`end_time\`.`
        ),
        `    #[allow(clippy::too_many_arguments)]
    fn push_command(
        &mut self,
        kind: &str,
        easing: models::EasingValue,
        start_time: f64,
        end_time: f64,
        start: Value,
        end: Value,
        parameter: Option<models::ParameterType>,
    ) -> Result<(), Error> {
        let mut request = json!({
            "op": "${target}.command", ${handle}
            "kind": kind, "easing": easing, "startTime": start_time, "endTime": end_time,
            "start": start, "end": end,
        });
        if let Some(parameter) = parameter {
            request["parameter"] = json!(parameter);
        }
        let _: models::OkResult = self.sb.exec(request)?;
        Ok(())
    }`,
    ].join('\n\n');
}

function rustNumber(value: number): string {
    return Number.isInteger(value) ? `${value}.0` : String(value);
}

function rustConstantValue(constant: TagConstant): { type: string; value: string } {
    if (constant.kind === 'vector2') {
        return {
            type: 'models::Vector2',
            value: `models::Vector2 { x: ${rustNumber(constant.value.x)}, y: ${rustNumber(constant.value.y)} }`,
        };
    }
    if (constant.kind === 'box2') {
        const min = constant.value.min;
        const max = constant.value.max;
        return {
            type: 'models::Box2',
            value: `models::Box2 {\n        max: models::Vector2 { x: ${rustNumber(max.x)}, y: ${rustNumber(max.y)} },\n        min: models::Vector2 { x: ${rustNumber(min.x)}, y: ${rustNumber(min.y)} },\n    }`,
        };
    }
    if (constant.kind === 'number') {
        switch (constant.name) {
            case 'E':
                return { type: 'f64', value: 'std::f64::consts::E' };
            case 'PI':
                return { type: 'f64', value: 'std::f64::consts::PI' };
            case 'PI_OVER_2':
                return { type: 'f64', value: 'std::f64::consts::FRAC_PI_2' };
            case 'TWO_PI':
                return { type: 'f64', value: 'std::f64::consts::TAU' };
            default:
                break;
        }
    }
    return { type: 'f64', value: rustNumber(constant.value) };
}

function rustConstants(constants: TagConstant[]): string {
    return constants
        .map(constant => {
            const { type, value } = rustConstantValue(constant);
            const description =
                constant.description ?? `The ${constant.name} osu! storyboard convention value.`;
            const identifier = snake(constant.name).toUpperCase();
            return `    /// ${description}\n    pub const ${identifier}: ${type} = ${value};`;
        })
        .join('\n\n');
}

/** Writes the generated osb_client Rust clients and `<X>Options` types. */
export function emitRustOsbClient(): void {
    const contract = readContract();
    const statelessTags = rustStatelessTags(contract);
    const options = new Map<string, OptionModel>();
    for (const tag of new Set([
        ...statelessTags,
        'Audio',
        ...rustRuntimeTags,
        ...runtimeValueTags,
    ])) {
        for (const op of contract.operations.get(tag) ?? []) {
            if (
                !(statelessTags as readonly string[]).includes(tag) &&
                tag !== 'Audio' &&
                !isRustOsbClientOp(tag, op, contract)
            ) {
                continue;
            }
            const option = optionFor(contract, op);
            if (option && option.properties.length > 0) options.set(option.name, option);
        }
    }

    const generatorContext = contract.options.get('GeneratorContextRequest');
    if (generatorContext && generatorContext.properties.length > 0) {
        options.set(generatorContext.name, generatorContext);
    }

    const structs = [...options.values()]
        .sort((a, b) => a.name.localeCompare(b.name))
        .map(option => {
            const fields = orderedProperties(option)
                .map(property => {
                    const doc = property.description
                        ? `    /// ${property.description.replace(/\s+/g, ' ').trim()}\n`
                        : '';
                    const type = rustTypeName(property);
                    const skip = type.startsWith('Option<')
                        ? '    #[serde(skip_serializing_if = "Option::is_none")]\n'
                        : '';
                    return `${doc}${skip}    pub ${rustMethodName(property.name)}: ${type},`;
                })
                .join('\n');
            const doc = option.description
                ? `/// ${option.description.replace(/\s+/g, ' ').trim()}\n`
                : '';
            const required = orderedProperties(option).filter(property => property.required);
            // Instant-command fields (`endTime`, `end`) are set explicitly, so they do not
            // count as optional fields left to `Default`.
            const filled = new Set(instantCommandFields(option).map(([target]) => target));
            const hasOptional =
                option.properties.filter(
                    property => !property.required && !filled.has(property.name)
                ).length > 0;
            const params = required
                .map(property => `${rustMethodName(property.name)}: ${rustTypeName(property)}`)
                .join(', ');
            // Numbers and the math models are `Copy`; clone everything else.
            const copyType =
                /^(?:f64|f32|i32|i64|u32|usize|bool|models::(?:Vector[234]|Color4|Quaternion|Box2))$/;
            const instant = instantCommandFields(option)
                .map(([target, source]) => {
                    const sourceProperty = option.properties.find(
                        property => property.name === source
                    );
                    const copy = sourceProperty && copyType.test(rustTypeName(sourceProperty));
                    return `                ${rustMethodName(target)}: Some(${rustMethodName(source)}${copy ? '' : '.clone()'}),\n`;
                })
                .join('');
            const body =
                required.length === 0
                    ? '            Self::default()'
                    : `            Self {\n${instant}${required
                          .map(property => `                ${rustMethodName(property.name)},\n`)
                          .join(
                              ''
                          )}${hasOptional ? '                ..Self::default()\n' : ''}            }`;
            const constructor = `\n\nimpl ${option.name} {\n    /// Creates options with its required fields populated.\n    pub fn new(${params}) -> Self {\n${body}\n    }\n}`;
            const conversions: string[] = [];
            if (instant && required.length > 0) {
                const types = required.map(property => rustTypeName(property));
                const tuple = types.length === 1 ? `(${types[0]},)` : `(${types.join(', ')})`;
                const args = types.map((_, index) => `value.${index}`).join(', ');
                conversions.push(
                    `impl From<${tuple}> for ${option.name} {\n    fn from(value: ${tuple}) -> Self {\n        Self::new(${args})\n    }\n}`
                );
                if (types.length === 1) {
                    conversions.push(
                        `impl From<${types[0]}> for ${option.name} {\n    fn from(value: ${types[0]}) -> Self {\n        Self::new(value)\n    }\n}`
                    );
                }
            } else if (required.length === 1) {
                const property = required[0]!;
                const type = rustTypeName(property);
                const field = rustMethodName(property.name);
                const tail = hasOptional ? ', ..Self::default()' : '';
                conversions.push(
                    `impl From<${type}> for ${option.name} {\n    fn from(value: ${type}) -> Self {\n        Self { ${field}: value${tail} }\n    }\n}`
                );
                conversions.push(
                    `impl From<(${type},)> for ${option.name} {\n    fn from(value: (${type},)) -> Self {\n        Self { ${field}: value.0${tail} }\n    }\n}`
                );
            } else if (required.length > 1) {
                const types = required.map(property => rustTypeName(property)).join(', ');
                const names = required.map((_, index) => `value${index}`).join(', ');
                const destructure = required
                    .map(
                        (property, index) =>
                            `        let ${names.split(', ')[index]} = value.${index};`
                    )
                    .join('\n');
                const fieldsInit = required
                    .map(
                        (property, index) =>
                            `            ${rustMethodName(property.name)}: ${names.split(', ')[index]},`
                    )
                    .join('\n');
                conversions.push(
                    `impl From<(${types})> for ${option.name} {\n    fn from(value: (${types})) -> Self {\n${destructure}\n        Self {\n${fieldsInit}${hasOptional ? '            ..Self::default()\n' : ''}        }\n    }\n}`
                );
            }
            if (option.name === 'LayerHandleOptions') {
                conversions.push(
                    `impl From<&str> for LayerHandleOptions {\n    fn from(value: &str) -> Self {\n        Self { name: Some(value.to_string()), ..Self::default() }\n    }\n}`,
                    `impl From<String> for LayerHandleOptions {\n    fn from(value: String) -> Self {\n        Self { name: Some(value), ..Self::default() }\n    }\n}`,
                    `impl From<&String> for LayerHandleOptions {\n    fn from(value: &String) -> Self {\n        Self { name: Some(value.clone()), ..Self::default() }\n    }\n}`,
                    `impl From<usize> for LayerHandleOptions {\n    fn from(value: usize) -> Self {\n        Self { index: Some(value as i32), ..Self::default() }\n    }\n}`,
                    `impl From<i32> for LayerHandleOptions {\n    fn from(value: i32) -> Self {\n        Self { index: Some(value), ..Self::default() }\n    }\n}`,
                    `impl From<u32> for LayerHandleOptions {\n    fn from(value: u32) -> Self {\n        Self { index: Some(value as i32), ..Self::default() }\n    }\n}`,
                    `impl From<i64> for LayerHandleOptions {\n    fn from(value: i64) -> Self {\n        Self { index: Some(value as i32), ..Self::default() }\n    }\n}`
                );
            }
            const fromImpls = conversions.length > 0 ? `\n\n${conversions.join('\n\n')}` : '';
            return `${doc}#[derive(Clone, Debug, Default, Serialize)]\n#[serde(rename_all = "camelCase")]\npub struct ${option.name} {\n${fields}\n}${constructor}${fromImpls}`;
        })
        .join('\n\n');

    const sceneTraitDefs = [...rustSceneTags]
        .sort()
        .map(tag => {
            const parent = clientParent[tag] as string | undefined;
            const traitOps = ownOperations(contract, tag);
            const methods = traitOps
                .map(op => rustValueTraitMethod(tag, op, optionFor(contract, op), contract))
                .join('\n\n');
            return `/// The abstract \`${tag}\` scene-object operations shared by its subclasses.
pub trait ${tag}Ops${parent ? `: ${parent}Ops` : ': Sized + Serialize'} {${methods ? `\n${methods}\n` : ''}}`;
        })
        .join('\n\n');

    const valueClasses = [...runtimeValueTags]
        .sort()
        .map(tag => {
            const model = rustModelName(valueModelName(tag));
            const sceneClient = rustSceneTags.has(tag);
            const methods = sceneClient
                ? rustSceneOperations(contract, tag)
                      .map(({ op, owner }) =>
                          rustValueForwardMethod(tag, op, owner, optionFor(contract, op))
                      )
                      .join('\n\n')
                : (contract.operations.get(tag) ?? [])
                      .map(op => rustValueDirectMethod(tag, op, optionFor(contract, op), contract))
                      .join('\n\n');
            const traitImpls = sceneClient
                ? [...ancestorsOf(tag).reverse(), tag]
                      .map(name => `impl ${name}Ops for ${tag} {}`)
                      .join('\n')
                : '';
            return `/// The osb_client \`${tag}\` runtime value client. Initialize it directly or obtain it from the \`Generator\` factories.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(transparent)]
pub struct ${tag} {
    value: ${model},
}

impl ${tag} {
    /// Creates a client bound to the given wire value model.
    pub fn new(value: ${model}) -> Self {
        Self { value }
    }

    /// Returns the bound wire value model.
    pub fn value(&self) -> &${model} {
        &self.value
    }

    /// Consumes the client and returns its bound wire value model.
    pub fn into_value(self) -> ${model} {
        self.value
    }${methods ? `\n\n${methods}` : ''}
}

impl From<${model}> for ${tag} {
    fn from(value: ${model}) -> Self {
        Self::new(value)
    }
}

impl From<${tag}> for ${model} {
    fn from(value: ${tag}) -> Self {
        value.into_value()
    }
}${traitImpls ? `\n\n${traitImpls}` : ''}`;
        })
        .join('\n\n');

    const statelessClasses = [...statelessTags]
        .sort()
        .map(tag => {
            const methods = (contract.operations.get(tag) ?? [])
                .map(op => rustMethod(tag, op, optionFor(contract, op)))
                .join('\n\n');
            const constants = rustConstants(tagConstants(contract, tag));
            return `/// The stateless osb_client \`${tag}\` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct ${tag};

impl ${tag} {
${constants ? `${constants}\n\n` : ''}${methods}
}`;
        })
        .join('\n\n');

    const audioClass = emitAudioClass(contract.operations.get('Audio') ?? [], contract);
    const runtimeClasses = rustRuntimeTags
        .map(tag => emitRuntimeClass(tag, contract.operations.get(tag) ?? [], contract))
        .join('\n\n');
    const customStructs = `/// Global options for a Generator runtime.
#[derive(Clone, Debug, Default, Serialize)]
pub struct GeneratorOptions {
    /// The shared generator context options.
    #[serde(flatten)]
    pub context: GeneratorContextOptions,
    /// Optional transport configuration value.
    #[serde(skip)]
    pub configuration: Option<serde_json::Value>,
}

impl GeneratorOptions {
    /// Creates generator options with the given storyboard resolution.
    pub fn with_size(width: f64, height: f64) -> Self {
        let mut options = Self::default();
        options.context.width = Some(width);
        options.context.height = Some(height);
        options
    }
}

impl From<f64> for GeneratorOptions {
    fn from(width: f64) -> Self {
        Self::with_size(width, 480.0)
    }
}

impl From<(f64, f64)> for GeneratorOptions {
    fn from((width, height): (f64, f64)) -> Self {
        Self::with_size(width, height)
    }
}

impl From<GeneratorContextOptions> for GeneratorOptions {
    fn from(context: GeneratorContextOptions) -> Self {
        Self { context, configuration: None }
    }
}`;

    const clientTags = statelessTags;
    const composition = clientTags.map(tag => `    pub ${rustFieldName(tag)}: ${tag},`).join('\n');
    const initializers = clientTags
        .map(tag => `            ${rustFieldName(tag)}: ${tag},`)
        .join('\n');

    const text = `//! The osb_client high-level Rust clients: one class per contract tag with
//! \`<X>Options\` inputs, mirroring the generated osb_client clients in the other SDKs.
//!
//! The stateless classes wrap \`crate::Client\`; the superset [\`Generator\`] owns a
//! live runtime and exposes the handle-bound \`Layer\`, \`Group\`, \`Sprite\`,
//! \`Animation\` and \`Sample\` clients.

use serde::Serialize;
use serde_json::{json, Value};

use crate::error::Error;
use crate::models;

${structs}

${customStructs}

${sceneTraitDefs}

${valueClasses}

${statelessClasses}

${audioClass}

${runtimeClasses}

struct StoryboardRuntimeGuard {
    runtime: Option<Generator>,
    dispose: bool,
}

impl Drop for StoryboardRuntimeGuard {
    fn drop(&mut self) {
        if let Some(runtime) = self.runtime.take() {
            if self.dispose {
                drop(runtime);
            } else {
                std::mem::forget(runtime);
            }
        }
    }
}

/// Creates an osb_client generator, runs \`callback\` with it and drops the runtime
/// afterwards, including when the callback returns an error or panics.
pub fn create_storyboard<T, E, F>(callback: F) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    create_storyboard_with(crate::StoryboardOptions::default(), callback)
}

/// Creates an osb_client generator with \`options\`, runs \`callback\` with it and
/// drops the runtime afterwards unless \`options.dispose\` is false, including
/// when the callback returns an error or panics. Accepts \`StoryboardOptions\`, a
/// width, or a \`(width, height)\` tuple.
pub fn create_storyboard_with<T, E, F>(
    options: impl Into<crate::StoryboardOptions>,
    callback: F,
) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    let options = options.into();
    let mut guard = StoryboardRuntimeGuard {
        runtime: Some(Generator::new(GeneratorOptions::from(options.context))),
        dispose: options.dispose,
    };
    callback(guard.runtime.as_mut().expect("osb_client generator"))
}

fn helper(op: &str, options: HelperOptions) -> Result<Value, Error> {
    let result: models::HelperResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value.unwrap_or(Value::Null))
}

fn helper_command_list(
    op: &str,
    options: HelperOptions,
) -> Result<Vec<models::StoryboardCommand>, Error> {
    let result: models::CommandListResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value)
}

/// The composed stateless osb_client, mirroring the other SDKs' entry points.
pub struct Client {
${composition}
}

impl Default for Client {
    fn default() -> Self {
        Self::new()
    }
}

impl Client {
    pub fn new() -> Self {
        Client {
${initializers}
        }
    }
}
`;
    writeFileSync(join(targets.rust, '..', 'osb_client.rs'), text, 'utf8');
    console.log('openapi: generated Rust osb_client clients');
}
