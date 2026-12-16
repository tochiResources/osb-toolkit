package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.StoryboardFieldAPI;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Vector2;

import java.util.List;

/**
 * The stateless OsbClient `StoryboardField` base client.
 */
public class StoryboardField {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `StoryboardField` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static StoryboardFieldAPI api() {
        return new StoryboardFieldAPI(configuration());
    }

    /**
     * The compact storyboard bounds (0, 0) to (640, 480).
     */
    public static final Box2 BoundsCompact = new Box2(new Vector2(640.0, 480.0), new Vector2(0.0, 0.0));

    /**
     * The widescreen storyboard bounds (-107, 0) to (747, 480).
     */
    public static final Box2 BoundsWidescreen = new Box2(new Vector2(747.0, 480.0), new Vector2(-107.0, 0.0));

    /**
     * The storyboard canvas centre (320, 240).
     */
    public static final Vector2 Centre = new Vector2(320.0, 240.0);

    /**
     * The storyboard height in pixels (480) for both aspect ratios.
     */
    public static final double Height = 480.0;

    /**
     * The horizontal widescreen margin on each side of the compact canvas (107).
     */
    public static final double OffsetWidescreen = 107.0;

    /**
     * The compact 4:3 storyboard canvas size (640x480), the default generator resolution.
     */
    public static final Vector2 SizeCompact = new Vector2(640.0, 480.0);

    /**
     * The widescreen 16:9 storyboard canvas size (854x480).
     */
    public static final Vector2 SizeWidescreen = new Vector2(854.0, 480.0);

    /**
     * The compact 4:3 storyboard width in pixels (640).
     */
    public static final double WidthCompact = 640.0;

    /**
     * The widescreen 16:9 storyboard width in pixels (854).
     */
    public static final double WidthWidescreen = 854.0;

    /**
     * Return the compact storyboard bounds (0, 0) to (640, 480).
     *
     * @return The compact storyboard bounds
     */
    public static moe.tochi.osbtk.model.Box2 getBoundsCompact() throws ApiException {
        return api().getBoundsCompact();
    }

    /**
     * Return the widescreen storyboard bounds (-107, 0) to (747, 480).
     *
     * @return The widescreen storyboard bounds
     */
    public static moe.tochi.osbtk.model.Box2 getBoundsWidescreen() throws ApiException {
        return api().getBoundsWidescreen();
    }

    /**
     * Return the compact 4:3 storyboard canvas size (640x480).
     *
     * @return The compact storyboard size (640x480)
     */
    public static moe.tochi.osbtk.model.Vector2 getSizeCompact() throws ApiException {
        return api().getSizeCompact();
    }

    /**
     * Return the widescreen 16:9 storyboard canvas size (854x480).
     *
     * @return The widescreen storyboard size (854x480)
     */
    public static moe.tochi.osbtk.model.Vector2 getSizeWidescreen() throws ApiException {
        return api().getSizeWidescreen();
    }
}
