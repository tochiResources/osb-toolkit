package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.LayerAPI;
import moe.tochi.osbtk.model.CreateAnimationRequest;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.Handle;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SampleHandle;
import moe.tochi.osbtk.model.SamplesResult;
import moe.tochi.osbtk.model.SegmentAddIndexRequest;
import moe.tochi.osbtk.model.SegmentChangePositionRequest;
import moe.tochi.osbtk.model.SegmentIndexesResult;
import moe.tochi.osbtk.model.SegmentRequest;
import moe.tochi.osbtk.model.SegmentReverseDepthRequest;
import moe.tochi.osbtk.model.SpritesResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.CreateSpriteOptions;
import moe.tochi.osbtk.client.SegmentAddIndexOptions;
import moe.tochi.osbtk.client.SegmentChangePositionOptions;
import moe.tochi.osbtk.client.SegmentReverseDepthOptions;
import moe.tochi.osbtk.api.AnimationAPI;
import moe.tochi.osbtk.api.SampleAPI;
import moe.tochi.osbtk.api.SpriteAPI;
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
     * Acknowledged
     *
     * @param index The index to record.
     */
    public void addIndex(Double index) throws ApiException {
        addIndex(SegmentAddIndexOptions.builder().index(index).build());
    }

    /**
     * Acknowledged
     *
     * @param options Record a depth index on a segment.
     */
    public void addIndex(SegmentAddIndexOptions options) throws ApiException {
        api.addIndex(new SegmentAddIndexRequest()
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Acknowledged
     *
     * @param osbLayer The destination osu! layer.
     */
    public void changePosition(OsbLayer osbLayer) throws ApiException {
        changePosition(SegmentChangePositionOptions.builder().osbLayer(osbLayer).build());
    }

    /**
     * Acknowledged
     *
     * @param options Move a segment to another osu! layer (`ChangePosition`).
     */
    public void changePosition(SegmentChangePositionOptions options) throws ApiException {
        api.changePosition(new SegmentChangePositionRequest()
            .layer(this.handle)
            .osbLayer(options.osbLayer));
    }

    /**
     * The number of sprites removed
     *
     * @return The number of sprites removed
     */
    public int clean() throws ApiException {
        return api.clean(new SegmentRequest()
            .layer(this.handle)).getRemoved();
    }

    /**
     * The new animation handle
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @return The new animation handle
     */
    public Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).build());
    }

    /**
     * The new animation handle
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The new animation handle
     */
    public Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).layer(layer).build());
    }

    /**
     * The new animation handle
     *
     * @param options Create an animation sprite.
     *
     * @return The new animation handle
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
     * The new sample handle
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @return The new sample handle
     */
    public Sample createSample(String path, Double time) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).build());
    }

    /**
     * The new sample handle
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @return The new sample handle
     */
    public Sample createSample(String path, Double time, Double volume) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * The new sample handle
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The new sample handle
     */
    public Sample createSample(String path, Double time, Double volume, String layer) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * The new sample handle
     *
     * @param options Create a sound sample on a layer.
     *
     * @return The new sample handle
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
     * The new segment handle
     *
     * @return The new segment handle
     */
    public Layer createSegment() throws ApiException {
        LayerHandle handle = api.createSegment(new SegmentRequest()
            .layer(this.handle));
        return new Layer(this.api, this.sprites, this.animations, this.samples, handle.getLayer());
    }

    /**
     * The new sprite handle
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @return The new sprite handle
     */
    public Sprite createSprite(String path, OsbOrigin origin) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).build());
    }

    /**
     * The new sprite handle
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The `position` value.
     *
     * @return The new sprite handle
     */
    public Sprite createSprite(String path, OsbOrigin origin, Vector2 position) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).build());
    }

    /**
     * The new sprite handle
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The `position` value.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The new sprite handle
     */
    public Sprite createSprite(String path, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).layer(layer).build());
    }

    /**
     * The new sprite handle
     *
     * @param options Create a sprite.
     *
     * @return The new sprite handle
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
     * The remaining top-level layer count
     *
     * @return The remaining top-level layer count
     */
    public int discard() throws ApiException {
        return api.discard(new SegmentRequest()
            .layer(this.handle)).getLayerCount();
    }

    /**
     * Whether the sprite was discarded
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
     * The segment's indexes and bounds
     *
     * @return The segment's indexes and bounds
     */
    public moe.tochi.osbtk.model.SegmentIndexesResult indexes() throws ApiException {
        return api.indexes(new SegmentRequest()
            .layer(this.handle));
    }

    /**
     * Acknowledged
     */
    public void moveToBottom() throws ApiException {
        api.moveToBottom(new SegmentRequest()
            .layer(this.handle));
    }

    /**
     * Acknowledged
     */
    public void moveToTop() throws ApiException {
        api.moveToTop(new SegmentRequest()
            .layer(this.handle));
    }

    /**
     * Acknowledged
     *
     * @param value Whether children are emitted in reverse order.
     */
    public void reverseDepth(Boolean value) throws ApiException {
        reverseDepth(SegmentReverseDepthOptions.builder().value(value).build());
    }

    /**
     * Acknowledged
     *
     * @param options Set a segment's reverse-depth flag.
     */
    public void reverseDepth(SegmentReverseDepthOptions options) throws ApiException {
        api.reverseDepth(new SegmentReverseDepthRequest()
            .layer(this.handle)
            .value(options.value));
    }

    /**
     * The layer's sound samples
     *
     * @return The layer's sound samples
     */
    public moe.tochi.osbtk.model.SamplesResult samples() throws ApiException {
        return api.samples(new SegmentRequest()
            .layer(this.handle));
    }

    /**
     * The layer's sprites
     *
     * @return The layer's sprites
     */
    public moe.tochi.osbtk.model.SpritesResult sprites() throws ApiException {
        return api.sprites(new SegmentRequest()
            .layer(this.handle));
    }
}
