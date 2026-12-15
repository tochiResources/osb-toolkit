package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.LayerAPI;
import moe.tochi.osbtk.model.CreateAnimationRequest;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.GroupAddIndexRequest;
import moe.tochi.osbtk.model.GroupChangePositionRequest;
import moe.tochi.osbtk.model.GroupIndexesResult;
import moe.tochi.osbtk.model.GroupRequest;
import moe.tochi.osbtk.model.GroupReverseDepthRequest;
import moe.tochi.osbtk.model.Handle;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SampleHandle;
import moe.tochi.osbtk.model.SamplesResult;
import moe.tochi.osbtk.model.SpritesResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.CreateSpriteOptions;
import moe.tochi.osbtk.client.GroupAddIndexOptions;
import moe.tochi.osbtk.client.GroupChangePositionOptions;
import moe.tochi.osbtk.client.GroupReverseDepthOptions;
import moe.tochi.osbtk.api.AnimationAPI;
import moe.tochi.osbtk.api.SampleAPI;
import moe.tochi.osbtk.api.SpriteAPI;
import moe.tochi.osbtk.api.GroupAPI;
import java.util.List;

/**
 * The OsbClient `Layer` client.
 */
public final class Layer {
    private final LayerAPI api;
    private final SpriteAPI sprites;
    private final AnimationAPI animations;
    private final SampleAPI samples;
    private final int handle;

    /**
     * Creates a layer client bound to a layer handle.
     *
     * @param api the layer API
     * @param sprites the sprite API
     * @param handle the layer handle
     */
    public Layer(LayerAPI api, SpriteAPI sprites, int handle) {
        this(api, sprites, new AnimationAPI(api.getApiClient()), new SampleAPI(api.getApiClient()), handle);
    }

    /**
     * Creates a layer client bound to a layer handle with explicit animation and sample APIs.
     *
     * @param api the layer API
     * @param sprites the sprite API
     * @param animations the animation API
     * @param samples the sample API
     * @param handle the layer handle
     */
    public Layer(LayerAPI api, SpriteAPI sprites, AnimationAPI animations, SampleAPI samples, int handle) {
        this.api = api;
        this.sprites = sprites;
        this.animations = animations;
        this.samples = samples;
        this.handle = handle;
    }

    /**
     * Whether `value` is a `Layer` client.
     *
     * @param value the value to test
     * @return true when the value is a `Layer` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Layer;
    }

    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param index The index to record.
     */
    public void addIndex(Double index) throws ApiException {
        addIndex(GroupAddIndexOptions.builder().index(index).build());
    }

    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     */
    public void addIndex(GroupAddIndexOptions options) throws ApiException {
        api.addIndex(new GroupAddIndexRequest()
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     */
    public void changePosition(OsbLayer osbLayer) throws ApiException {
        changePosition(GroupChangePositionOptions.builder().osbLayer(osbLayer).build());
    }

    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     */
    public void changePosition(GroupChangePositionOptions options) throws ApiException {
        api.changePosition(new GroupChangePositionRequest()
            .layer(this.handle)
            .osbLayer(options.osbLayer));
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @return The new animation handle on the layer or group
     */
    public Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).build());
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The new animation handle on the layer or group
     */
    public Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).layer(layer).build());
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @return The new animation handle on the layer or group
     */
    public Animation createAnimation(CreateAnimationOptions options) throws ApiException {
        Handle handle = api.createAnimation(new CreateAnimationRequest()
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(options.layer)
            .layerHandle(this.handle)
            .loopType(options.loopType)
            .origin(options.origin)
            .path(options.path)
            .position(options.position));
        return new Animation(this.animations, handle.getLayer(), handle.getSprite());
    }

    /**
     * Create a nested child group under this layer or group and return its handle.
     *
     * @return The created group handle inside the parent group
     */
    public Group createGroup() throws ApiException {
        LayerHandle handle = api.createGroup(new GroupRequest()
            .layer(this.handle));
        return new Group(new GroupAPI(this.api.getApiClient()), this.sprites, this.animations, this.samples, handle.getLayer());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @return The new sample handle on the layer or group
     */
    public Sample createSample(String path, Double time) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).build());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @return The new sample handle on the layer or group
     */
    public Sample createSample(String path, Double time, Double volume) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The new sample handle on the layer or group
     */
    public Sample createSample(String path, Double time, Double volume, String layer) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @return The new sample handle on the layer or group
     */
    public Sample createSample(CreateSampleOptions options) throws ApiException {
        SampleHandle handle = api.createSample(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
        return new Sample(this.samples, handle.getLayer(), handle.getSample());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @return The new sprite handle on the layer or group
     */
    public Sprite createSprite(String path, OsbOrigin origin) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).build());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @return The new sprite handle on the layer or group
     */
    public Sprite createSprite(String path, OsbOrigin origin, Vector2 position) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).build());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The new sprite handle on the layer or group
     */
    public Sprite createSprite(String path, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).layer(layer).build());
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @return The new sprite handle on the layer or group
     */
    public Sprite createSprite(CreateSpriteOptions options) throws ApiException {
        Handle handle = api.createSprite(new CreateSpriteRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .origin(options.origin)
            .path(options.path)
            .position(options.position));
        return new Sprite(this.sprites, handle.getLayer(), handle.getSprite());
    }

    /**
     * Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
     *
     * @return The remaining top-level layer count
     */
    public int discard() throws ApiException {
        return api.discard(new GroupRequest()
            .layer(this.handle)).getLayerCount();
    }

    /**
     * Exclude a sprite from storyboard output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @return Whether the sprite was discarded
     */
    public boolean discardSprite(int sprite) throws ApiException {
        return api.discardSprite(new HandleRequest()
            .layer(this.handle)
            .sprite(sprite)).getValue();
    }

    /**
     * Flush zero-duration sprites from the layer or group and return the removed count.
     *
     * @return The number of sprites removed
     */
    public int flush() throws ApiException {
        return api.flush(new GroupRequest()
            .layer(this.handle)).getRemoved();
    }

    /**
     * Return the layer or group's recorded depth indexes with their lowest and highest bounds.
     *
     * @return The layer or group's indexes and bounds
     */
    public moe.tochi.osbtk.model.GroupIndexesResult indexes() throws ApiException {
        return api.indexes(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Move the layer or group first among its siblings so it draws below them.
     */
    public void moveToBottom() throws ApiException {
        api.moveToBottom(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Move the layer or group last among its siblings so it draws above them.
     */
    public void moveToTop() throws ApiException {
        api.moveToTop(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     */
    public void reverseDepth(Boolean value) throws ApiException {
        reverseDepth(GroupReverseDepthOptions.builder().value(value).build());
    }

    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     */
    public void reverseDepth(GroupReverseDepthOptions options) throws ApiException {
        api.reverseDepth(new GroupReverseDepthRequest()
            .layer(this.handle)
            .value(options.value));
    }

    /**
     * Return the sound samples attached to the layer or group.
     *
     * @return The layer or group's sound samples
     */
    public moe.tochi.osbtk.model.SamplesResult samples() throws ApiException {
        return api.samples(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Return the sprites attached to the layer or group.
     *
     * @return The layer or group's sprites
     */
    public moe.tochi.osbtk.model.SpritesResult sprites() throws ApiException {
        return api.sprites(new GroupRequest()
            .layer(this.handle));
    }
}
