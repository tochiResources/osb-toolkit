package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.AnimationAPI;
import moe.tochi.osbtk.model.AnimationMeta;
import moe.tochi.osbtk.model.FrameIndexResult;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.SpriteTimeRequest;
import moe.tochi.osbtk.client.SpriteTimeOptions;
import java.util.List;

/**
 * The clean `Animation` client.
 */
public final class Animation {
    private final AnimationAPI api;
    private final int layer;
    private final int sprite;

    public Animation(AnimationAPI api, int layer, int sprite) {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Animation;
    }

    /**
     * A sprite handle pair plus a sample time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The active animation frame
     */
    public moe.tochi.osbtk.model.FrameIndexResult frameAt(Double time) throws ApiException {
        return frameAt(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * A sprite handle pair plus a sample time.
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
     * A sprite handle pair.
     *
     * @return The sprite's animation metadata
     */
    public moe.tochi.osbtk.model.AnimationMeta info() throws ApiException {
        return api.info(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }
}
