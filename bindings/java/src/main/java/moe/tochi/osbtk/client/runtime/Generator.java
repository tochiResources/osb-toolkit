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
import moe.tochi.osbtk.model.GeneratorGroupRequest;
import moe.tochi.osbtk.model.GeneratorNodeCreateRequest;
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
import moe.tochi.osbtk.client.GeneratorGroupOptions;
import moe.tochi.osbtk.client.GeneratorNodeCreateOptions;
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
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param path The input file path.
     */
    public void addDependency(String path) throws ApiException {
        addDependency(PathOptions.builder().path(path).build());
    }

    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param options A request carrying a single file path.
     */
    public void addDependency(PathOptions options) throws ApiException {
        api.addDependency(new PathRequest()
            .path(options.path));
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double audioDuration() throws ApiException {
        return api.audioDuration().getAudioDuration();
    }

    /**
     * Return the currently selected beatmap, or null when none is loaded.
     *
     * @return The loaded beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap beatmap() throws ApiException {
        return api.beatmap();
    }

    /**
     * Return the number of beatmaps loaded into the generator context.
     *
     * @return The number of loaded beatmaps
     */
    public double beatmapCount() throws ApiException {
        return api.beatmapCount().getValue();
    }

    /**
     * Return every beatmap loaded into the generator context.
     *
     * @return The loaded beatmaps
     */
    public moe.tochi.osbtk.model.BeatmapsResult beatmaps() throws ApiException {
        return api.beatmaps();
    }

    /**
     * Snapshot the current storyboard so later changes can be rolled back.
     */
    public void beginTransaction() throws ApiException {
        api.beginTransaction();
    }

    /**
     * Accept the most recent transaction snapshot and keep its changes.
     *
     * @return Whether a transaction was committed
     */
    public boolean commitTransaction() throws ApiException {
        return api.commitTransaction().getValue();
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext() throws ApiException {
        return configureContext(GeneratorContextOptions.builder().build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Update the generator context paths, name, storyboard folder and RNG seed.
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
     * Return the generator context metadata, log and tracked dependencies.
     *
     * @return The generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo contextInfo() throws ApiException {
        return api.contextInfo();
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @return The active control point, or null
     */
    public moe.tochi.osbtk.model.ControlPoint controlPointAt(Double time) throws ApiException {
        return controlPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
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
     * Return all control points from the loaded beatmap.
     *
     * @return The active beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints() throws ApiException {
        return api.controlPoints();
    }

    /**
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param dimension The scene dimension.
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(SceneKind dimension) throws ApiException {
        return createCamera(GeneratorCameraCreateOptions.builder().dimension(dimension).build());
    }

    /**
     * Create a 2D or 3D camera reference value for use in a scene.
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
     * Create a 2D or 3D camera reference value for use in a scene.
     *
     * @param options Create a 2D or 3D camera reference value for use in a scene.
     *
     * @return A new 2D or 3D camera value
     */
    public moe.tochi.osbtk.model.SceneCameraValue createCamera(GeneratorCameraCreateOptions options) throws ApiException {
        return api.createCamera(new GeneratorCameraCreateRequest()
            .dimension(options.dimension)
            .kind(options.kind));
    }

    /**
     * Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @param parent The parent layer or group handle.
     *
     * @return The created group handle
     */
    public int createGroup(LayerHandle parent) throws ApiException {
        return createGroup(GeneratorGroupOptions.builder().parent(parent).build());
    }

    /**
     * Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @param options Create an anonymous nested child group beneath the specified parent layer or group.
     *
     * @return The created group handle
     */
    public int createGroup(GeneratorGroupOptions options) throws ApiException {
        return api.createGroup(new GeneratorGroupRequest()
            .parent(options.parent)).getLayer();
    }

    /**
     * Create a named layer with an optional osu! layer assignment and reject duplicate names.
     *
     * @param name The layer name.
     *
     * @return The created layer handle
     */
    public int createLayer(String name) throws ApiException {
        return createLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Create a named layer with an optional osu! layer assignment and reject duplicate names.
     *
     * @param name The layer name.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return The created layer handle
     */
    public int createLayer(String name, OsbLayer osbLayer) throws ApiException {
        return createLayer(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Create a named layer with an optional osu! layer assignment and reject duplicate names.
     *
     * @param options Create or resolve a layer by name.
     *
     * @return The created layer handle
     */
    public int createLayer(LayerHandleOptions options) throws ApiException {
        return api.createLayer(new LayerHandleRequest()
            .name(options.name)
            .osbLayer(options.osbLayer)).getLayer();
    }

    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D line node referencing a line texture and optional thickness metadata.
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
     * Create a 3D line node referencing a line texture and optional thickness metadata.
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
     * Create a 3D line node referencing a line texture and optional thickness metadata.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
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
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh() throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(String name) throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node referencing a mesh texture and optional bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(Mesh3dCreateOptions options) throws ApiException {
        return api.createMesh(new Mesh3dCreateRequest()
            .name(options.name));
    }

    /**
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param dimension The scene dimension.
     *
     * @return A new 2D or 3D node value
     */
    public moe.tochi.osbtk.model.SceneNodeValue createNode(SceneKind dimension) throws ApiException {
        return createNode(GeneratorNodeCreateOptions.builder().dimension(dimension).build());
    }

    /**
     * Create a 2D or 3D scene node value of the requested dimension.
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
     * Create a 2D or 3D scene node value of the requested dimension.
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
     * Create a 2D or 3D scene node value of the requested dimension.
     *
     * @param options Create a 2D or 3D scene node value of the requested dimension.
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
     * Create an empty 2D or 3D scene value for building a baked storyboard.
     *
     * @param kind The dimension of the empty scene.
     *
     * @return An empty scene value
     */
    public moe.tochi.osbtk.model.SceneInput createScene(SceneKind kind) throws ApiException {
        return createScene(SceneCreateOptions.builder().kind(kind).build());
    }

    /**
     * Create an empty 2D or 3D scene value for building a baked storyboard.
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
     * Create a 2D or 3D sprite node value of the requested dimension.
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
     * Create a 2D or 3D sprite node value of the requested dimension.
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
     * Create a 2D or 3D sprite node value of the requested dimension.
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
     * Create a 2D or 3D sprite node value of the requested dimension.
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
     * Create a 2D or 3D sprite node value of the requested dimension.
     *
     * @param options Create a 2D or 3D sprite node value of the requested dimension.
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
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D triangle node referencing a triangle texture.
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
     * Create a 3D triangle node referencing a triangle texture.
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
     * Create a 3D triangle node referencing a triangle texture.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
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
     * Create an empty world value for composing scene geometry.
     *
     * @param kind The dimension of the empty scene.
     *
     * @return An empty world value
     */
    public moe.tochi.osbtk.model.SceneInput createWorld(SceneKind kind) throws ApiException {
        return createWorld(SceneCreateOptions.builder().kind(kind).build());
    }

    /**
     * Create an empty world value for composing scene geometry.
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
     * Build and return the storyboard model authored through the generator runtime.
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate() throws ApiException {
        return api.generate();
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model.
     *
     * @param scene The 2D or 3D scene.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generateScene(SceneInput scene) throws ApiException {
        return generateScene(SceneGenerateOptions.builder().scene(scene).build());
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model.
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
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return The named beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap getBeatmap(String name) throws ApiException {
        return getBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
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
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param path The input file path.
     *
     * @return The image dimensions at an arbitrary path
     */
    public moe.tochi.osbtk.model.BitmapInfo getBitmap(String path) throws ApiException {
        return getBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * Read image dimensions and metadata from an arbitrary file path.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, Easing easing, Integer floatingPointValues, Double frequencyCutoff) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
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
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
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
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency() throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().build());
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency) throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().customFrequency(customFrequency).build());
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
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
     * Return the dominant or custom FFT frequency for the loaded audio.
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
     * Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.
     *
     * @param name The layer name.
     *
     * @return The resolved layer handle
     */
    public int getLayer(String name) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.
     *
     * @param name The layer name.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return The resolved layer handle
     */
    public int getLayer(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.
     *
     * @param options Create or resolve a layer by name.
     *
     * @return The resolved layer handle
     */
    public int getLayer(LayerHandleOptions options) throws ApiException {
        return api.getLayer(new LayerHandleRequest()
            .name(options.name)
            .osbLayer(options.osbLayer)).getLayer();
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @return The mapset image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getMapsetBitmap(String path) throws ApiException {
        return getMapsetBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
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
     * Read image dimensions from a path relative to the project root.
     *
     * @param path The input file path.
     *
     * @return The project image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getProjectBitmap(String path) throws ApiException {
        return getProjectBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * Read image dimensions from a path relative to the project root.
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
     * Return the hit objects from the loaded beatmap.
     *
     * @return The active beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects() throws ApiException {
        return api.hitObjects();
    }

    /**
     * Import .osb storyboard text into the active storyboard and return its sprite count.
     *
     * @param text The text payload.
     *
     * @return The sprite count after import
     */
    public int importOsb(String text) throws ApiException {
        return importOsb(TextOptions.builder().text(text).build());
    }

    /**
     * Import .osb storyboard text into the active storyboard and return its sprite count.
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
     * Return whether a path is registered as a generator dependency.
     *
     * @param path The input file path.
     *
     * @return Whether the path is a registered dependency
     */
    public boolean isWatched(String path) throws ApiException {
        return isWatched(PathOptions.builder().path(path).build());
    }

    /**
     * Return whether a path is registered as a generator dependency.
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
     * Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.
     *
     * @param name The layer name.
     *
     * @return The resolved layer handle
     */
    public int layerHandle(String name) throws ApiException {
        return layerHandle(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.
     *
     * @param name The layer name.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return The resolved layer handle
     */
    public int layerHandle(String name, OsbLayer osbLayer) throws ApiException {
        return layerHandle(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.
     *
     * @param options Create or resolve a layer by name.
     *
     * @return The resolved layer handle
     */
    public int layerHandle(LayerHandleOptions options) throws ApiException {
        return api.layerHandle(new LayerHandleRequest()
            .name(options.name)
            .osbLayer(options.osbLayer)).getLayer();
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param path The input file path.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double loadAudio(String path) throws ApiException {
        return loadAudio(PathOptions.builder().path(path).build());
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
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
     * Parse .osu text and make it the active beatmap.
     *
     * @param text The text payload.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmap(String text) throws ApiException {
        return loadBeatmap(TextOptions.builder().text(text).build());
    }

    /**
     * Parse .osu text and make it the active beatmap.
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
     * Parse a .osu file and make it the active beatmap.
     *
     * @param path The input file path.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmapFile(String path) throws ApiException {
        return loadBeatmapFile(PathOptions.builder().path(path).build());
    }

    /**
     * Parse a .osu file and make it the active beatmap.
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
     * Load every .osu file from a mapset directory into the context.
     *
     * @param path The input file path.
     *
     * @return The beatmaps loaded from the mapset directory
     */
    public moe.tochi.osbtk.model.BeatmapsResult loadMapset(String path) throws ApiException {
        return loadMapset(PathOptions.builder().path(path).build());
    }

    /**
     * Load every .osu file from a mapset directory into the context.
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
     * Append a line to the generator log.
     *
     * @param text The text payload.
     */
    public void log(String text) throws ApiException {
        log(TextOptions.builder().text(text).build());
    }

    /**
     * Append a line to the generator log.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     */
    public void log(TextOptions options) throws ApiException {
        api.log(new TextRequest()
            .text(options.text));
    }

    /**
     * Return the accumulated generator log text.
     *
     * @return The generator log text
     */
    public String logText() throws ApiException {
        return api.logText().getValue();
    }

    /**
     * Return a deterministic random number in the requested range.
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
     * Return a deterministic random number in the requested range.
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
     * Return a deterministic random 64-bit integer in the requested range.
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
     * Return a deterministic random 64-bit integer in the requested range.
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
     * Return the current deterministic RNG seed.
     *
     * @return The current RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult randomSeed() throws ApiException {
        return api.randomSeed();
    }

    /**
     * Read a text file relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @return The mapset file's text contents
     */
    public String readMapsetFile(String path) throws ApiException {
        return readMapsetFile(PathOptions.builder().path(path).build());
    }

    /**
     * Read a text file relative to the mapset root.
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
     * Read a text file relative to the project root.
     *
     * @param path The input file path.
     *
     * @return The project file's text contents
     */
    public String readProjectFile(String path) throws ApiException {
        return readProjectFile(PathOptions.builder().path(path).build());
    }

    /**
     * Read a text file relative to the project root.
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
     * Restore the storyboard to the most recent transaction snapshot.
     *
     * @return Whether a transaction was rolled back
     */
    public boolean rollbackTransaction() throws ApiException {
        return api.rollbackTransaction().getValue();
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param seed The new RNG seed.
     *
     * @return The applied RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult seed(Long seed) throws ApiException {
        return seed(RandomSeedOptions.builder().seed(seed).build());
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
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
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return Whether a beatmap with the name exists and is now active
     */
    public boolean selectBeatmap(String name) throws ApiException {
        return selectBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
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
     * Replace the generator log text.
     *
     * @param text The text payload.
     */
    public void setLog(String text) throws ApiException {
        setLog(TextOptions.builder().text(text).build());
    }

    /**
     * Replace the generator log text.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     */
    public void setLog(TextOptions options) throws ApiException {
        api.setLog(new TextRequest()
            .text(options.text));
    }

    /**
     * Return the number of sprites in the generated storyboard.
     *
     * @return The storyboard sprite count
     */
    public int spriteCount() throws ApiException {
        return api.spriteCount().getSpriteCount();
    }

    /**
     * Return the current storyboard model built by the generator.
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard storyboard() throws ApiException {
        return api.storyboard();
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(Double time) throws ApiException {
        return timingPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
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
     * Return the red timing points from the loaded beatmap.
     *
     * @return The active beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints() throws ApiException {
        return api.timingPoints();
    }

    /**
     * Generate timing ticks over a span using the loaded beatmap.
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
     * Generate timing ticks over a span using the loaded beatmap.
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
