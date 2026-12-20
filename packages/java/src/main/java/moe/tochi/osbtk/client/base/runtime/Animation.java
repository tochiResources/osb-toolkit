package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.AnimationAPI;
import moe.tochi.osbtk.api.SpriteAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.AnimationInfo;
import moe.tochi.osbtk.model.AnimationState;
import moe.tochi.osbtk.model.FrameIndexResult;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.SpriteConfigureRequest;
import moe.tochi.osbtk.model.SpriteTimeRequest;
import moe.tochi.osbtk.client.SpriteConfigureOptions;
import moe.tochi.osbtk.client.SpriteTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Animation` base client.
 */
public abstract class Animation extends Sprite implements AutoCloseable {
    private final AnimationAPI animationApi;

    /**
     * Creates an animation base client bound to a layer/sprite handle pair.
     *
     * @param configuration the client configuration
     * @param api the animation API
     * @param sprites the sprite API
     * @param layer the layer handle
     * @param sprite the sprite handle
     */
    protected Animation(ApiClient configuration, AnimationAPI api, SpriteAPI sprites, int layer, int sprite) {
        super(configuration, sprites, layer, sprite);
        this.animationApi = api;
    }

    /**
     * Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.
     *
     * @param options Set a sprite's (or animation's) static configuration: name, export flags and After Effects-style in/out points. Output clips the commands to the points: commands crossing a point are split there and the state at the in point is held, like a texture switch, so motion stays continuous.
     *
     * @return The configured animation information
     */
    public moe.tochi.osbtk.model.AnimationInfo configure(SpriteConfigureOptions options) throws ApiException {
        return animationApi.configure(new SpriteConfigureRequest()
            .activeSpans(options.activeSpans)
            .commandSplitThreshold(options.commandSplitThreshold)
            .exclude(options.exclude)
            .layer(this.layer)
            .name(options.name)
            .sprite(this.sprite));
    }

    /**
     * Return the effective end time of the animation sprite in milliseconds.
     *
     * @return The animation's effective end time in milliseconds
     */
    public double endTime() throws ApiException {
        return animationApi.endTime(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite)).getValue();
    }

    /**
     * Return the frame index active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The active animation frame
     */
    public moe.tochi.osbtk.model.FrameIndexResult frameAt(Double time) throws ApiException {
        return frameAt(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * Return the frame index active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @return The active animation frame
     */
    public moe.tochi.osbtk.model.FrameIndexResult frameAt(SpriteTimeOptions options) throws ApiException {
        return animationApi.frameAt(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time));
    }

    /**
     * Return the animation sprite's initial state and frame metadata.
     *
     * @return The animation sprite's initial state and animation metadata
     */
    public moe.tochi.osbtk.model.AnimationInfo info() throws ApiException {
        return animationApi.info(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Return the duration of one complete animation loop in milliseconds.
     *
     * @return The duration of one animation loop in milliseconds
     */
    public double loopDuration() throws ApiException {
        return animationApi.loopDuration(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite)).getValue();
    }

    /**
     * Sample the animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled animation sprite state
     */
    public moe.tochi.osbtk.model.AnimationState stateAt(Double time) throws ApiException {
        return stateAt(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the animation sprite's state at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @return The sampled animation sprite state
     */
    public moe.tochi.osbtk.model.AnimationState stateAt(SpriteTimeOptions options) throws ApiException {
        return animationApi.stateAt(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time));
    }

    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The frame-numbered texture path at the time
     */
    public String texturePathAt(Double time) throws ApiException {
        return texturePathAt(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @return The frame-numbered texture path at the time
     */
    public String texturePathAt(SpriteTimeOptions options) throws ApiException {
        return animationApi.texturePathAt(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time)).getValue();
    }
}
