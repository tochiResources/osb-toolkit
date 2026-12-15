package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.AnimationAPI;
import moe.tochi.osbtk.model.FrameIndexResult;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.SpriteTimeRequest;
import moe.tochi.osbtk.client.SpriteTimeOptions;
import java.util.List;

/**
 * The OsbClient `Animation` client.
 */
public final class Animation {
    private final AnimationAPI api;
    private final int layer;
    private final int sprite;

    /**
     * Creates a Animation client bound to a layer/sprite handle pair.
     *
     * @param api the Animation API
     * @param layer the layer handle
     * @param sprite the sprite handle
     */
    public Animation(AnimationAPI api, int layer, int sprite) {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    /**
     * Whether `value` is a `Animation` client.
     *
     * @param value the value to test
     * @return true when the value is a `Animation` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Animation;
    }

    /**
     * Return the effective end time of the animation sprite in milliseconds.
     *
     * @return The animation's effective end time in milliseconds
     */
    public double endTime() throws ApiException {
        return api.endTime(new HandleRequest()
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
        return api.frameAt(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time));
    }

    /**
     * Return the animation sprite's initial state and frame metadata.
     *
     * @return The animation sprite's initial state and animation metadata
     */
    public moe.tochi.osbtk.model.SpriteInfo info() throws ApiException {
        return api.info(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Return the duration of one complete animation loop in milliseconds.
     *
     * @return The duration of one animation loop in milliseconds
     */
    public double loopDuration() throws ApiException {
        return api.loopDuration(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite)).getValue();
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
        return api.texturePathAt(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time)).getValue();
    }
}
