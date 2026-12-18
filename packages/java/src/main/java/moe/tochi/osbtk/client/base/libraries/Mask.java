package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MaskAPI;
import moe.tochi.osbtk.model.MaskLayerRequest;
import moe.tochi.osbtk.model.MaskLayerResult;
import moe.tochi.osbtk.model.MaskOptions;
import moe.tochi.osbtk.model.MaskSpriteRequest;
import moe.tochi.osbtk.model.MaskSpriteResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.StoryboardSprite;
import moe.tochi.osbtk.client.MaskLayerOptions;
import moe.tochi.osbtk.client.MaskSpriteOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Mask` base client.
 */
public abstract class Mask {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param storyboard The storyboard.
     * @param layer The identifier of the layer whose sprites are masked.
     * @param mask The mask.
     *
     * @return The masked storyboard
     */
    public static moe.tochi.osbtk.model.MaskLayerResult layer(Storyboard storyboard, String layer, moe.tochi.osbtk.model.Mask mask) throws ApiException {
        return layer(MaskLayerOptions.builder().storyboard(storyboard).layer(layer).mask(mask).build());
    }

    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param storyboard The storyboard.
     * @param layer The identifier of the layer whose sprites are masked.
     * @param mask The mask.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The masked storyboard
     */
    public static moe.tochi.osbtk.model.MaskLayerResult layer(Storyboard storyboard, String layer, moe.tochi.osbtk.model.Mask mask, MaskLayerOptions.Builder options) throws ApiException {
        return layer(options.storyboard(storyboard).layer(layer).mask(mask).build());
    }

    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param options `Mask.layer`.
     *
     * @return The masked storyboard
     */
    public static moe.tochi.osbtk.model.MaskLayerResult layer(MaskLayerOptions options) throws ApiException {
        return new MaskAPI(configuration()).layer(new MaskLayerRequest()
            .layer(options.layer)
            .mask(options.mask)
            .options(options.options)
            .storyboard(options.storyboard));
    }

    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     *
     * @return The masked sprite
     */
    public static moe.tochi.osbtk.model.MaskSpriteResult sprite(StoryboardSprite sprite, moe.tochi.osbtk.model.Mask mask) throws ApiException {
        return sprite(MaskSpriteOptions.builder().sprite(sprite).mask(mask).build());
    }

    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The masked sprite
     */
    public static moe.tochi.osbtk.model.MaskSpriteResult sprite(StoryboardSprite sprite, moe.tochi.osbtk.model.Mask mask, MaskSpriteOptions.Builder options) throws ApiException {
        return sprite(options.sprite(sprite).mask(mask).build());
    }

    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param options `Mask.sprite`.
     *
     * @return The masked sprite
     */
    public static moe.tochi.osbtk.model.MaskSpriteResult sprite(MaskSpriteOptions options) throws ApiException {
        return new MaskAPI(configuration()).sprite(new MaskSpriteRequest()
            .mask(options.mask)
            .options(options.options)
            .sprite(options.sprite));
    }
}
