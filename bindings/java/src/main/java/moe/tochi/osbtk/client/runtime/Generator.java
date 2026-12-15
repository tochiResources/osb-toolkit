package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.BeatmapNameRequest;
import moe.tochi.osbtk.model.BeatmapsResult;
import moe.tochi.osbtk.model.BitmapInfo;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.ControlPointsResult;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.FftFrequencyRequest;
import moe.tochi.osbtk.model.FftResult;
import moe.tochi.osbtk.model.GeneratorCameraCreateRequest;
import moe.tochi.osbtk.model.GeneratorContextInfo;
import moe.tochi.osbtk.model.GeneratorContextRequest;
import moe.tochi.osbtk.model.GeneratorNodeCreateRequest;
import moe.tochi.osbtk.model.GeneratorSegmentRequest;
import moe.tochi.osbtk.model.GeneratorSpriteCreateRequest;
import moe.tochi.osbtk.model.GetFftRequest;
import moe.tochi.osbtk.model.HitObjectsResult;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.LayerHandleRequest;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.RandomIntRequest;
import moe.tochi.osbtk.model.RandomRequest;
import moe.tochi.osbtk.model.RandomSeedRequest;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.SceneCreateRequest;
import moe.tochi.osbtk.model.SceneGenerateRequest;
import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.SceneNodeValue;
import moe.tochi.osbtk.model.SeedResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.model.TimeRequest;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTickSpanRequest;
import moe.tochi.osbtk.model.TimingTicksResult;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
import moe.tochi.osbtk.client.BeatmapNameOptions;
import moe.tochi.osbtk.client.FftFrequencyOptions;
import moe.tochi.osbtk.client.GeneratorCameraCreateOptions;
import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.client.GeneratorNodeCreateOptions;
import moe.tochi.osbtk.client.GeneratorSegmentOptions;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.GetFftOptions;
import moe.tochi.osbtk.client.LayerHandleOptions;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.RandomIntOptions;
import moe.tochi.osbtk.client.RandomOptions;
import moe.tochi.osbtk.client.RandomSeedOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.SceneGenerateOptions;
import moe.tochi.osbtk.client.TextOptions;
import moe.tochi.osbtk.client.TimeOptions;
import moe.tochi.osbtk.client.TimingTickSpanOptions;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
import java.util.List;

/**
 * The OsbClient `Generator` client.
 */
public final class Generator {
    private final GeneratorAPI api;

    /**
     * Creates a Generator OsbClient.
     *
     * @param api the Generator API
     */
    public Generator(GeneratorAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Generator` client.
     *
     * @param value the value to test
     * @return true when the value is a `Generator` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Generator;
    }

    /**
     * Acknowledged
     *
     * @param path The input file path.
     */
    public void addDependency(String path) throws ApiException {
        addDependency(PathOptions.builder().path(path).build());
    }

    /**
     * Acknowledged
     *
     * @param options A request carrying a single file path.
     */
    public void addDependency(PathOptions options) throws ApiException {
        api.addDependency(new PathRequest()
            .path(options.path));
    }

    /**
     * The loaded audio duration in milliseconds
     *
     * @return The loaded audio duration in milliseconds
     */
    public double audioDuration() throws ApiException {
        return api.audioDuration().getAudioDuration();
    }

    /**
     * The loaded beatmap, or null
     *
     * @return The loaded beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap beatmap() throws ApiException {
        return api.beatmap();
    }

    /**
     * The number of loaded beatmaps
     *
     * @return The number of loaded beatmaps
     */
    public double beatmapCount() throws ApiException {
        return api.beatmapCount().getValue();
    }

    /**
     * The loaded beatmaps
     *
     * @return The loaded beatmaps
     */
    public moe.tochi.osbtk.model.BeatmapsResult beatmaps() throws ApiException {
        return api.beatmaps();
    }

    /**
     * Acknowledged
     */
    public void beginTransaction() throws ApiException {
        api.beginTransaction();
    }

    /**
     * Whether a transaction was committed
     *
     * @return Whether a transaction was committed
     */
    public boolean commitTransaction() throws ApiException {
        return api.commitTransaction().getValue();
    }

    /**
     * The updated generator context metadata
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext() throws ApiException {
        return configureContext(GeneratorContextOptions.builder().build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, String mapsetPath) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).mapsetPath(mapsetPath).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, String mapsetPath, Boolean multithreaded) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).mapsetPath(mapsetPath).multithreaded(multithreaded).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, String mapsetPath, Boolean multithreaded, String name) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, String mapsetPath, Boolean multithreaded, String name, String projectPath) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).randomSeed(randomSeed).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param baseName The script base identifier.
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     * @param storyboardFolder The storyboard folder name.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed, String storyboardFolder) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).randomSeed(randomSeed).storyboardFolder(storyboardFolder).build());
    }

    /**
     * The updated generator context metadata
     *
     * @param options Configure generator context paths and metadata.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(GeneratorContextOptions options) throws ApiException {
        return api.configureContext(new GeneratorContextRequest()
            .baseName(options.baseName)
            .mapsetPath(options.mapsetPath)
            .multithreaded(options.multithreaded)
            .name(options.name)
            .projectPath(options.projectPath)
            .randomSeed(options.randomSeed)
            .storyboardFolder(options.storyboardFolder));
    }

    /**
     * The generator context metadata
     *
     * @return The generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo contextInfo() throws ApiException {
        return api.contextInfo();
    }

    /**
     * The active control point, or null
     *
     * @param time The time in milliseconds.
     *
     * @return The active control point, or null
     */
    public moe.tochi.osbtk.model.ControlPoint controlPointAt(Double time) throws ApiException {
        return controlPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * The active control point, or null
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
     * The active beatmap's control points
     *
     * @return The active beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints() throws ApiException {
        return api.controlPoints();
    }

    /**
     * A new 2D or 3D camera value
     *
     * @param dimension The scene dimension.
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(SceneKind dimension) throws ApiException {
        return createCamera(GeneratorCameraCreateOptions.builder().dimension(dimension).build());
    }

    /**
     * A new 2D or 3D camera value
     *
     * @param dimension The scene dimension.
     * @param kind The `kind` value.
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(SceneKind dimension, Camera3dKind kind) throws ApiException {
        return createCamera(GeneratorCameraCreateOptions.builder().dimension(dimension).kind(kind).build());
    }

    /**
     * A new 2D or 3D camera value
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
     * The layer handle
     *
     * @param name The layer name.
     *
     * @return The layer handle
     */
    public int createLayer(String name) throws ApiException {
        return createLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * The layer handle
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
     * A new 3D line node
     *
     * @param texturePath The line texture path.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A new 3D line node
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
     * A new 3D line node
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
     * A new 3D line node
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
     * A new 3D mesh node
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh() throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().build());
    }

    /**
     * A new 3D mesh node
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(String name) throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * A new 3D mesh node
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
     * A new 2D or 3D node value
     *
     * @param dimension The scene dimension.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).build());
    }

    /**
     * A new 2D or 3D node value
     *
     * @param dimension The scene dimension.
     * @param layer The `layer` value.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension, OsbLayer layer) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).layer(layer).build());
    }

    /**
     * A new 2D or 3D node value
     *
     * @param dimension The scene dimension.
     * @param layer The `layer` value.
     * @param name A label for debugging.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension, OsbLayer layer, String name) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).layer(layer).name(name).build());
    }

    /**
     * A new 2D or 3D node value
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
     * An empty scene value
     *
     * @param kind The dimension of the empty scene.
     *
     * @return An empty scene value
     */
    public moe.tochi.osbtk.model.SceneInput createScene(SceneKind kind) throws ApiException {
        return createScene(SceneCreateOptions.builder().kind(kind).build());
    }

    /**
     * An empty scene value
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
     * The new segment handle
     *
     * @param parent The parent layer handle.
     *
     * @return The new segment handle
     */
    public int createSegment(LayerHandle parent) throws ApiException {
        return createSegment(GeneratorSegmentOptions.builder().parent(parent).build());
    }

    /**
     * The new segment handle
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
     * A new 2D or 3D sprite node value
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
     * A new 2D or 3D sprite node value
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
     * A new 2D or 3D sprite node value
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The `origin` value.
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(SceneKind dimension, String texturePath, Boolean additive, OsbOrigin origin) throws ApiException {
        return createSprite(GeneratorSpriteCreateOptions.builder().dimension(dimension).texturePath(texturePath).additive(additive).origin(origin).build());
    }

    /**
     * A new 2D or 3D sprite node value
     *
     * @param dimension The scene dimension.
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The `origin` value.
     * @param origin3d The 3D anchor origin id (used for `scene3d`).
     *
     * @return A new 2D or 3D sprite node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createSprite(SceneKind dimension, String texturePath, Boolean additive, OsbOrigin origin, Integer origin3d) throws ApiException {
        return createSprite(GeneratorSpriteCreateOptions.builder().dimension(dimension).texturePath(texturePath).additive(additive).origin(origin).origin3d(origin3d).build());
    }

    /**
     * A new 2D or 3D sprite node value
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
     * A new 3D triangle node
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A new 3D triangle node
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
     * A new 3D triangle node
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
     * A new 3D triangle node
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
     * An empty world value
     *
     * @param kind The dimension of the empty scene.
     *
     * @return An empty world value
     */
    public moe.tochi.osbtk.model.SceneInput createWorld(SceneKind kind) throws ApiException {
        return createWorld(SceneCreateOptions.builder().kind(kind).build());
    }

    /**
     * An empty world value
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
     * The built storyboard model
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate() throws ApiException {
        return api.generate();
    }

    /**
     * The baked storyboard model
     *
     * @param scene The 2D or 3D scene.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generateScene(SceneInput scene) throws ApiException {
        return generateScene(SceneGenerateOptions.builder().scene(scene).build());
    }

    /**
     * The baked storyboard model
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
     * The named beatmap, or null
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return The named beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap getBeatmap(String name) throws ApiException {
        return getBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * The named beatmap, or null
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
     * The image dimensions at an arbitrary path
     *
     * @param path The input file path.
     *
     * @return The image dimensions at an arbitrary path
     */
    public moe.tochi.osbtk.model.BitmapInfo getBitmap(String path) throws ApiException {
        return getBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * The image dimensions at an arbitrary path
     *
     * @param options A request carrying a single file path.
     *
     * @return The image dimensions at an arbitrary path
     */
    public moe.tochi.osbtk.model.BitmapInfo getBitmap(PathOptions options) throws ApiException {
        return api.getBitmap(new PathRequest()
            .path(options.path));
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues, Double frequencyCutoff) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).path(path).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path, Boolean splitChannels) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).path(path).splitChannels(splitChannels).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The `easing` value.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path, Boolean splitChannels, Double stretch) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).path(path).splitChannels(splitChannels).stretch(stretch).build());
    }

    /**
     * The FFT magnitudes
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(GetFftOptions options) throws ApiException {
        return api.getFft(new GetFftRequest()
            .cutoff(options.cutoff)
            .easing(options.easing)
            .floatingPointValues(options.floatingPointValues)
            .frequencyCutoff(options.frequencyCutoff)
            .lengthMultiplier(options.lengthMultiplier)
            .magnitudes(options.magnitudes)
            .path(options.path)
            .splitChannels(options.splitChannels)
            .stretch(options.stretch)
            .time(options.time));
    }

    /**
     * The FFT frequency in hertz
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency() throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().build());
    }

    /**
     * The FFT frequency in hertz
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency) throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().customFrequency(customFrequency).build());
    }

    /**
     * The FFT frequency in hertz
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param path Optional audio path (relative to the mapset root) to inspect.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency, String path) throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().customFrequency(customFrequency).path(path).build());
    }

    /**
     * The FFT frequency in hertz
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(FftFrequencyOptions options) throws ApiException {
        return api.getFftFrequency(new FftFrequencyRequest()
            .customFrequency(options.customFrequency)
            .path(options.path)).getValue();
    }

    /**
     * The layer handle
     *
     * @param name The layer name.
     *
     * @return The layer handle
     */
    public int getLayer(String name) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * The layer handle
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
     * The mapset image dimensions
     *
     * @param path The input file path.
     *
     * @return The mapset image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getMapsetBitmap(String path) throws ApiException {
        return getMapsetBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * The mapset image dimensions
     *
     * @param options A request carrying a single file path.
     *
     * @return The mapset image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getMapsetBitmap(PathOptions options) throws ApiException {
        return api.getMapsetBitmap(new PathRequest()
            .path(options.path));
    }

    /**
     * The project image dimensions
     *
     * @param path The input file path.
     *
     * @return The project image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getProjectBitmap(String path) throws ApiException {
        return getProjectBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * The project image dimensions
     *
     * @param options A request carrying a single file path.
     *
     * @return The project image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getProjectBitmap(PathOptions options) throws ApiException {
        return api.getProjectBitmap(new PathRequest()
            .path(options.path));
    }

    /**
     * The active beatmap's hit objects
     *
     * @return The active beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects() throws ApiException {
        return api.hitObjects();
    }

    /**
     * The sprite count after import
     *
     * @param text The text payload.
     *
     * @return The sprite count after import
     */
    public int importOsb(String text) throws ApiException {
        return importOsb(TextOptions.builder().text(text).build());
    }

    /**
     * The sprite count after import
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
     * Whether the path is a registered dependency
     *
     * @param path The input file path.
     *
     * @return Whether the path is a registered dependency
     */
    public boolean isWatched(String path) throws ApiException {
        return isWatched(PathOptions.builder().path(path).build());
    }

    /**
     * Whether the path is a registered dependency
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path is a registered dependency
     */
    public boolean isWatched(PathOptions options) throws ApiException {
        return api.isWatched(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * The layer handle
     *
     * @param name The layer name.
     *
     * @return The layer handle
     */
    public int layerHandle(String name) throws ApiException {
        return layerHandle(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * The layer handle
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
     * The loaded audio duration in milliseconds
     *
     * @param path The input file path.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double loadAudio(String path) throws ApiException {
        return loadAudio(PathOptions.builder().path(path).build());
    }

    /**
     * The loaded audio duration in milliseconds
     *
     * @param options A request carrying a single file path.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double loadAudio(PathOptions options) throws ApiException {
        return api.loadAudio(new PathRequest()
            .path(options.path)).getAudioDuration();
    }

    /**
     * A summary of the loaded beatmap
     *
     * @param text The text payload.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmap(String text) throws ApiException {
        return loadBeatmap(TextOptions.builder().text(text).build());
    }

    /**
     * A summary of the loaded beatmap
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
     * A summary of the loaded beatmap
     *
     * @param path The input file path.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmapFile(String path) throws ApiException {
        return loadBeatmapFile(PathOptions.builder().path(path).build());
    }

    /**
     * A summary of the loaded beatmap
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
     * The beatmaps loaded from the mapset directory
     *
     * @param path The input file path.
     *
     * @return The beatmaps loaded from the mapset directory
     */
    public moe.tochi.osbtk.model.BeatmapsResult loadMapset(String path) throws ApiException {
        return loadMapset(PathOptions.builder().path(path).build());
    }

    /**
     * The beatmaps loaded from the mapset directory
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
     * Acknowledged
     *
     * @param text The text payload.
     */
    public void log(String text) throws ApiException {
        log(TextOptions.builder().text(text).build());
    }

    /**
     * Acknowledged
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     */
    public void log(TextOptions options) throws ApiException {
        api.log(new TextRequest()
            .text(options.text));
    }

    /**
     * The generator log text
     *
     * @return The generator log text
     */
    public String logText() throws ApiException {
        return api.logText().getValue();
    }

    /**
     * A deterministic random value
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
     * A deterministic random value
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
     * A deterministic random integer in min..max
     *
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @return A deterministic random integer in min..max
     */
    public moe.tochi.osbtk.model.IntResult randomInt(Long max, Long min) throws ApiException {
        return randomInt(RandomIntOptions.builder().max(max).min(min).build());
    }

    /**
     * A deterministic random integer in min..max
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @return A deterministic random integer in min..max
     */
    public moe.tochi.osbtk.model.IntResult randomInt(RandomIntOptions options) throws ApiException {
        return api.randomInt(new RandomIntRequest()
            .max(options.max)
            .min(options.min));
    }

    /**
     * The current RNG seed
     *
     * @return The current RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult randomSeed() throws ApiException {
        return api.randomSeed();
    }

    /**
     * The mapset file's text contents
     *
     * @param path The input file path.
     *
     * @return The mapset file's text contents
     */
    public String readMapsetFile(String path) throws ApiException {
        return readMapsetFile(PathOptions.builder().path(path).build());
    }

    /**
     * The mapset file's text contents
     *
     * @param options A request carrying a single file path.
     *
     * @return The mapset file's text contents
     */
    public String readMapsetFile(PathOptions options) throws ApiException {
        return api.readMapsetFile(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * The project file's text contents
     *
     * @param path The input file path.
     *
     * @return The project file's text contents
     */
    public String readProjectFile(String path) throws ApiException {
        return readProjectFile(PathOptions.builder().path(path).build());
    }

    /**
     * The project file's text contents
     *
     * @param options A request carrying a single file path.
     *
     * @return The project file's text contents
     */
    public String readProjectFile(PathOptions options) throws ApiException {
        return api.readProjectFile(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Whether a transaction was rolled back
     *
     * @return Whether a transaction was rolled back
     */
    public boolean rollbackTransaction() throws ApiException {
        return api.rollbackTransaction().getValue();
    }

    /**
     * The applied RNG seed
     *
     * @param seed The new RNG seed.
     *
     * @return The applied RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult seed(Long seed) throws ApiException {
        return seed(RandomSeedOptions.builder().seed(seed).build());
    }

    /**
     * The applied RNG seed
     *
     * @param options Set the deterministic RNG seed.
     *
     * @return The applied RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult seed(RandomSeedOptions options) throws ApiException {
        return api.seed(new RandomSeedRequest()
            .seed(options.seed));
    }

    /**
     * Whether a beatmap with the name exists and is now active
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return Whether a beatmap with the name exists and is now active
     */
    public boolean selectBeatmap(String name) throws ApiException {
        return selectBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * Whether a beatmap with the name exists and is now active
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
     * Acknowledged
     *
     * @param text The text payload.
     */
    public void setLog(String text) throws ApiException {
        setLog(TextOptions.builder().text(text).build());
    }

    /**
     * Acknowledged
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     */
    public void setLog(TextOptions options) throws ApiException {
        api.setLog(new TextRequest()
            .text(options.text));
    }

    /**
     * The storyboard sprite count
     *
     * @return The storyboard sprite count
     */
    public int spriteCount() throws ApiException {
        return api.spriteCount().getSpriteCount();
    }

    /**
     * The built storyboard model
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard storyboard() throws ApiException {
        return api.storyboard();
    }

    /**
     * The active red timing point
     *
     * @param time The time in milliseconds.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(Double time) throws ApiException {
        return timingPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * The active red timing point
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
     * The active beatmap's red timing points
     *
     * @return The active beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints() throws ApiException {
        return api.timingPoints();
    }

    /**
     * The timing ticks in the requested range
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
     * The timing ticks in the requested range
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
