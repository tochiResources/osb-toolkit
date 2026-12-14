package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.BeatmapNameRequest;
import moe.tochi.osbtk.model.BeatmapsResult;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.ControlPointsResult;
import moe.tochi.osbtk.model.GeneratorCameraCreateRequest;
import moe.tochi.osbtk.model.GeneratorNodeCreateRequest;
import moe.tochi.osbtk.model.GeneratorSegmentRequest;
import moe.tochi.osbtk.model.GeneratorSpriteCreateRequest;
import moe.tochi.osbtk.model.HitObjectsResult;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.LayerHandleRequest;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.RandomRequest;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.SceneCreateRequest;
import moe.tochi.osbtk.model.SceneGenerateRequest;
import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.SceneNodeValue;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.model.TimeRequest;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTickSpanRequest;
import moe.tochi.osbtk.model.TimingTicksResult;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
import moe.tochi.osbtk.client.BeatmapNameOptions;
import moe.tochi.osbtk.client.GeneratorCameraCreateOptions;
import moe.tochi.osbtk.client.GeneratorNodeCreateOptions;
import moe.tochi.osbtk.client.GeneratorSegmentOptions;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.LayerHandleOptions;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.RandomOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.SceneGenerateOptions;
import moe.tochi.osbtk.client.TextOptions;
import moe.tochi.osbtk.client.TimeOptions;
import moe.tochi.osbtk.client.TimingTickSpanOptions;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
import java.util.List;

/**
 * The clean `Generator` client.
 */
public final class Generator {
    private final GeneratorAPI api;

    public Generator(GeneratorAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Generator;
    }

    /**
     * Calls the Generator.beatmap bridge operation.
     *
     * @return The loaded beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap beatmap() throws ApiException {
        return api.beatmap();
    }

    /**
     * Calls the Generator.beatmapCount bridge operation.
     *
     * @return The number of loaded beatmaps
     */
    public double beatmapCount() throws ApiException {
        return api.beatmapCount().getValue();
    }

    /**
     * Calls the Generator.beatmaps bridge operation.
     *
     * @return The loaded beatmaps
     */
    public moe.tochi.osbtk.model.BeatmapsResult beatmaps() throws ApiException {
        return api.beatmaps();
    }

    /**
     * Calls the Generator.beginTransaction bridge operation.
     */
    public void beginTransaction() throws ApiException {
        api.beginTransaction();
    }

    /**
     * Calls the Generator.commitTransaction bridge operation.
     *
     * @return Whether a transaction was committed
     */
    public boolean commitTransaction() throws ApiException {
        return api.commitTransaction().getValue();
    }

    /**
     * A time query.
     *
     * @param time The time in milliseconds.
     *
     * @return The active control point, or null
     */
    public moe.tochi.osbtk.model.ControlPoint controlPointAt(Double time) throws ApiException {
        return controlPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * A time query.
     *
     * @param options A time query.
     *
     * @return The active control point, or null
     */
    public moe.tochi.osbtk.model.ControlPoint controlPointAt(TimeOptions options) throws ApiException {
        return api.controlPointAt(new TimeRequest()
            .time(options.time));
    }

    /**
     * Calls the Generator.controlPoints bridge operation.
     *
     * @return The active beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints() throws ApiException {
        return api.controlPoints();
    }

    /**
     * A `Generator.createCamera` request.
     *
     * @param dimension The scene dimension.
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(SceneKind dimension) throws ApiException {
        return createCamera(GeneratorCameraCreateOptions.builder().dimension(dimension).build());
    }

    /**
     * A `Generator.createCamera` request.
     *
     * @param dimension The scene dimension.
     * @param kind The 3D projection kind (ignored for 2D cameras).
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(SceneKind dimension, Camera3dKind kind) throws ApiException {
        return createCamera(GeneratorCameraCreateOptions.builder().dimension(dimension).kind(kind).build());
    }

    /**
     * A `Generator.createCamera` request.
     *
     * @param options A `Generator.createCamera` request.
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(GeneratorCameraCreateOptions options) throws ApiException {
        return api.createCamera(new GeneratorCameraCreateRequest()
            .dimension(options.dimension)
            .kind(options.kind));
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param name The layer name.
     *
     * @return The layer handle
     */
    public int createLayer(String name) throws ApiException {
        return createLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @return The layer handle
     */
    public int createLayer(LayerHandleOptions options) throws ApiException {
        return api.createLayer(new LayerHandleRequest()
            .name(options.name)).getLayer();
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * A `Line3d.create` request.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * A `Line3d.create` request.
     *
     * @param options A `Line3d.create` request.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(Line3dCreateOptions options) throws ApiException {
        return api.createLine(new Line3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * A `Mesh3d.create` request.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh() throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().build());
    }

    /**
     * A `Mesh3d.create` request.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(String name) throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * A `Mesh3d.create` request.
     *
     * @param options A `Mesh3d.create` request.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(Mesh3dCreateOptions options) throws ApiException {
        return api.createMesh(new Mesh3dCreateRequest()
            .name(options.name));
    }

    /**
     * A `Generator.createNode` request.
     *
     * @param dimension The scene dimension.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).build());
    }

    /**
     * A `Generator.createNode` request.
     *
     * @param dimension The scene dimension.
     * @param layer The osu! layer.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension, OsbLayer layer) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).layer(layer).build());
    }

    /**
     * A `Generator.createNode` request.
     *
     * @param dimension The scene dimension.
     * @param layer The osu! layer.
     * @param name A label for debugging.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension, OsbLayer layer, String name) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).layer(layer).name(name).build());
    }

    /**
     * A `Generator.createNode` request.
     *
     * @param options A `Generator.createNode` request.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(GeneratorNodeCreateOptions options) throws ApiException {
        return api.createNode(new GeneratorNodeCreateRequest()
            .dimension(options.dimension)
            .layer(options.layer)
            .name(options.name));
    }

    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param kind The dimension of the empty scene.
     *
     * @return An empty scene value
     */
    public moe.tochi.osbtk.model.SceneInput createScene(SceneKind kind) throws ApiException {
        return createScene(SceneCreateOptions.builder().kind(kind).build());
    }

    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @return An empty scene value
     */
    public moe.tochi.osbtk.model.SceneInput createScene(SceneCreateOptions options) throws ApiException {
        return api.createScene(new SceneCreateRequest()
            .kind(options.kind));
    }

    /**
     * A `Generator.createSegment` request.
     *
     * @param parent The parent layer handle.
     *
     * @return The new segment handle
     */
    public int createSegment(LayerHandle parent) throws ApiException {
        return createSegment(GeneratorSegmentOptions.builder().parent(parent).build());
    }

    /**
     * A `Generator.createSegment` request.
     *
     * @param options A `Generator.createSegment` request.
     *
     * @return The new segment handle
     */
    public int createSegment(GeneratorSegmentOptions options) throws ApiException {
        return api.createSegment(new GeneratorSegmentRequest()
            .parent(options.parent)).getLayer();
    }

    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(SceneKind dimension, String texturePath) throws ApiException {
        return createSprite(GeneratorSpriteCreateOptions.builder().dimension(dimension).texturePath(texturePath).build());
    }

    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(SceneKind dimension, String texturePath, Boolean additive) throws ApiException {
        return createSprite(GeneratorSpriteCreateOptions.builder().dimension(dimension).texturePath(texturePath).additive(additive).build());
    }

    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The 2D anchor origin (used for `scene2d`).
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(SceneKind dimension, String texturePath, Boolean additive, OsbOrigin origin) throws ApiException {
        return createSprite(GeneratorSpriteCreateOptions.builder().dimension(dimension).texturePath(texturePath).additive(additive).origin(origin).build());
    }

    /**
     * A `Generator.createSprite` request.
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The 2D anchor origin (used for `scene2d`).
     * @param origin3d The 3D anchor origin id (used for `scene3d`).
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(SceneKind dimension, String texturePath, Boolean additive, OsbOrigin origin, Integer origin3d) throws ApiException {
        return createSprite(GeneratorSpriteCreateOptions.builder().dimension(dimension).texturePath(texturePath).additive(additive).origin(origin).origin3d(origin3d).build());
    }

    /**
     * A `Generator.createSprite` request.
     *
     * @param options A `Generator.createSprite` request.
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(GeneratorSpriteCreateOptions options) throws ApiException {
        return api.createSprite(new GeneratorSpriteCreateRequest()
            .additive(options.additive)
            .dimension(options.dimension)
            .origin(options.origin)
            .origin3d(options.origin3d)
            .texturePath(options.texturePath));
    }

    /**
     * A `Triangle3d.create` request.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A `Triangle3d.create` request.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * A `Triangle3d.create` request.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * A `Triangle3d.create` request.
     *
     * @param options A `Triangle3d.create` request.
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(Triangle3dCreateOptions options) throws ApiException {
        return api.createTriangle(new Triangle3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param kind The dimension of the empty scene.
     *
     * @return An empty world value
     */
    public moe.tochi.osbtk.model.SceneInput createWorld(SceneKind kind) throws ApiException {
        return createWorld(SceneCreateOptions.builder().kind(kind).build());
    }

    /**
     * A `Generator.createScene` request: the scene dimension.
     *
     * @param options A `Generator.createScene` request: the scene dimension.
     *
     * @return An empty world value
     */
    public moe.tochi.osbtk.model.SceneInput createWorld(SceneCreateOptions options) throws ApiException {
        return api.createWorld(new SceneCreateRequest()
            .kind(options.kind));
    }

    /**
     * Calls the Generator.generate bridge operation.
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate() throws ApiException {
        return api.generate();
    }

    /**
     * A `Generator.generateScene` request: the scene to bake.
     *
     * @param scene The 2D or 3D scene.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generateScene(SceneInput scene) throws ApiException {
        return generateScene(SceneGenerateOptions.builder().scene(scene).build());
    }

    /**
     * A `Generator.generateScene` request: the scene to bake.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generateScene(SceneGenerateOptions options) throws ApiException {
        return api.generateScene(new SceneGenerateRequest()
            .scene(options.scene));
    }

    /**
     * A request naming a beatmap difficulty.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return The named beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap getBeatmap(String name) throws ApiException {
        return getBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * A request naming a beatmap difficulty.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @return The named beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap getBeatmap(BeatmapNameOptions options) throws ApiException {
        return api.getBeatmap(new BeatmapNameRequest()
            .name(options.name));
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param name The layer name.
     *
     * @return The layer handle
     */
    public int getLayer(String name) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @return The layer handle
     */
    public int getLayer(LayerHandleOptions options) throws ApiException {
        return api.getLayer(new LayerHandleRequest()
            .name(options.name)).getLayer();
    }

    /**
     * Calls the Generator.hitObjects bridge operation.
     *
     * @return The active beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects() throws ApiException {
        return api.hitObjects();
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @return The sprite count after import
     */
    public int importOsb(String text) throws ApiException {
        return importOsb(TextOptions.builder().text(text).build());
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The sprite count after import
     */
    public int importOsb(TextOptions options) throws ApiException {
        return api.importOsb(new TextRequest()
            .text(options.text)).getSpriteCount();
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param name The layer name.
     *
     * @return The layer handle
     */
    public int layerHandle(String name) throws ApiException {
        return layerHandle(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve (or create) a layer by name.
     *
     * @param options Resolve (or create) a layer by name.
     *
     * @return The layer handle
     */
    public int layerHandle(LayerHandleOptions options) throws ApiException {
        return api.layerHandle(new LayerHandleRequest()
            .name(options.name)).getLayer();
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmap(String text) throws ApiException {
        return loadBeatmap(TextOptions.builder().text(text).build());
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmap(TextOptions options) throws ApiException {
        return api.loadBeatmap(new TextRequest()
            .text(options.text));
    }

    /**
     * A request carrying a single file path.
     *
     * @param path The input file path.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmapFile(String path) throws ApiException {
        return loadBeatmapFile(PathOptions.builder().path(path).build());
    }

    /**
     * A request carrying a single file path.
     *
     * @param options A request carrying a single file path.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmapFile(PathOptions options) throws ApiException {
        return api.loadBeatmapFile(new PathRequest()
            .path(options.path));
    }

    /**
     * A request carrying a single file path.
     *
     * @param path The input file path.
     *
     * @return The beatmaps loaded from the mapset directory
     */
    public moe.tochi.osbtk.model.BeatmapsResult loadMapset(String path) throws ApiException {
        return loadMapset(PathOptions.builder().path(path).build());
    }

    /**
     * A request carrying a single file path.
     *
     * @param options A request carrying a single file path.
     *
     * @return The beatmaps loaded from the mapset directory
     */
    public moe.tochi.osbtk.model.BeatmapsResult loadMapset(PathOptions options) throws ApiException {
        return api.loadMapset(new PathRequest()
            .path(options.path));
    }

    /**
     * A deterministic random request.
     *
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @return A deterministic random value
     */
    public double random(Double max, Double min) throws ApiException {
        return random(RandomOptions.builder().max(max).min(min).build());
    }

    /**
     * A deterministic random request.
     *
     * @param options A deterministic random request.
     *
     * @return A deterministic random value
     */
    public double random(RandomOptions options) throws ApiException {
        return api.random(new RandomRequest()
            .max(options.max)
            .min(options.min)).getValue();
    }

    /**
     * Calls the Generator.rollbackTransaction bridge operation.
     *
     * @return Whether a transaction was rolled back
     */
    public boolean rollbackTransaction() throws ApiException {
        return api.rollbackTransaction().getValue();
    }

    /**
     * A request naming a beatmap difficulty.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return Whether a beatmap with the name exists and is now active
     */
    public boolean selectBeatmap(String name) throws ApiException {
        return selectBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * A request naming a beatmap difficulty.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @return Whether a beatmap with the name exists and is now active
     */
    public boolean selectBeatmap(BeatmapNameOptions options) throws ApiException {
        return api.selectBeatmap(new BeatmapNameRequest()
            .name(options.name)).getValue();
    }

    /**
     * Calls the Generator.spriteCount bridge operation.
     *
     * @return The storyboard sprite count
     */
    public int spriteCount() throws ApiException {
        return api.spriteCount().getSpriteCount();
    }

    /**
     * Calls the Generator.storyboard bridge operation.
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard storyboard() throws ApiException {
        return api.storyboard();
    }

    /**
     * A time query.
     *
     * @param time The time in milliseconds.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(Double time) throws ApiException {
        return timingPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * A time query.
     *
     * @param options A time query.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(TimeOptions options) throws ApiException {
        return api.timingPointAt(new TimeRequest()
            .time(options.time));
    }

    /**
     * Calls the Generator.timingPoints bridge operation.
     *
     * @return The active beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints() throws ApiException {
        return api.timingPoints();
    }

    /**
     * A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(Double endTime, Integer snapDivisor, Double startTime) throws ApiException {
        return timingTicks(TimingTickSpanOptions.builder().endTime(endTime).snapDivisor(snapDivisor).startTime(startTime).build());
    }

    /**
     * A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(TimingTickSpanOptions options) throws ApiException {
        return api.timingTicks(new TimingTickSpanRequest()
            .endTime(options.endTime)
            .snapDivisor(options.snapDivisor)
            .startTime(options.startTime));
    }
}
