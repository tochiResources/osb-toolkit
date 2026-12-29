package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OsuPlayfieldAPI;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.HitObjectPositionRequest;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.HitObjectPositionOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `OsuPlayfield` base client.
 */
public abstract class OsuPlayfield {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * The compact playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    public static final Vector2 Bottom = new Vector2(320.0, 480.0);

    /**
     * The compact playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    public static final Vector2 BottomCentre = new Vector2(320.0, 480.0);

    /**
     * The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    public static final Vector2 BottomCentreWidescreen = new Vector2(320.0, 480.0);

    /**
     * The compact playfield bottom-left origin in storyboard pixels (0, 480).
     */
    public static final Vector2 BottomLeft = new Vector2(0.0, 480.0);

    /**
     * The widescreen playfield bottom-left origin in storyboard pixels (-107, 480).
     */
    public static final Vector2 BottomLeftWidescreen = new Vector2(-107.0, 480.0);

    /**
     * The compact playfield bottom-right origin in storyboard pixels (640, 480).
     */
    public static final Vector2 BottomRight = new Vector2(640.0, 480.0);

    /**
     * The widescreen playfield bottom-right origin in storyboard pixels (747, 480).
     */
    public static final Vector2 BottomRightWidescreen = new Vector2(747.0, 480.0);

    /**
     * The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
     */
    public static final Vector2 BottomWidescreen = new Vector2(320.0, 480.0);

    /**
     * The storyboard centre origin (320, 240).
     */
    public static final Vector2 Centre = new Vector2(320.0, 240.0);

    /**
     * The compact playfield centre-left origin in storyboard pixels (0, 240).
     */
    public static final Vector2 CentreLeft = new Vector2(0.0, 240.0);

    /**
     * The widescreen playfield centre-left origin in storyboard pixels (-107, 240).
     */
    public static final Vector2 CentreLeftWidescreen = new Vector2(-107.0, 240.0);

    /**
     * The compact playfield centre-right origin in storyboard pixels (640, 240).
     */
    public static final Vector2 CentreRight = new Vector2(640.0, 240.0);

    /**
     * The widescreen playfield centre-right origin in storyboard pixels (747, 240).
     */
    public static final Vector2 CentreRightWidescreen = new Vector2(747.0, 240.0);

    /**
     * The widescreen storyboard centre origin (320, 240).
     */
    public static final Vector2 CentreWidescreen = new Vector2(320.0, 240.0);

    /**
     * The osu! playfield height in osu! pixels (384).
     */
    public static final double Height = 384.0;

    /**
     * The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
     */
    public static final double HitobjectStackingOffset = 6.4;

    /**
     * The base hit-object radius before circle-size scaling (64).
     */
    public static final double ObjectRadius = 64.0;

    /**
     * The osu! playfield (editor grid) centre in playfield coordinates (256, 192).
     */
    public static final Vector2 PlayfieldCentre = new Vector2(256.0, 192.0);

    /**
     * The osu! playfield (editor grid) size in osu! pixels (512x384).
     */
    public static final Vector2 Size = new Vector2(512.0, 384.0);

    /**
     * The compact storyboard bounds (0, 0) to (640, 480).
     */
    public static final Box2 StoryboardBounds = new Box2(new Vector2(0.0, 0.0), new Vector2(640.0, 480.0));

    /**
     * The offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
     */
    public static final Vector2 StoryboardOffset = new Vector2(64.0, 56.0);

    /**
     * The compact storyboard canvas size (640x480).
     */
    public static final Vector2 StoryboardSize = new Vector2(640.0, 480.0);

    /**
     * The widescreen storyboard bounds (-107, 0) to (747, 480).
     */
    public static final Box2 StoryboardWidescreenBounds = new Box2(new Vector2(-107.0, 0.0), new Vector2(747.0, 480.0));

    /**
     * The widescreen storyboard canvas size (854x480).
     */
    public static final Vector2 StoryboardWidescreenSize = new Vector2(854.0, 480.0);

    /**
     * The compact playfield top-centre origin in storyboard pixels (320, 0).
     */
    public static final Vector2 TopCentre = new Vector2(320.0, 0.0);

    /**
     * The widescreen playfield top-centre origin in storyboard pixels (320, 0).
     */
    public static final Vector2 TopCentreWidescreen = new Vector2(320.0, 0.0);

    /**
     * The compact playfield top-left origin in storyboard pixels (0, 0).
     */
    public static final Vector2 TopLeft = new Vector2(0.0, 0.0);

    /**
     * The widescreen playfield top-left origin in storyboard pixels (-107, 0).
     */
    public static final Vector2 TopLeftWidescreen = new Vector2(-107.0, 0.0);

    /**
     * The compact playfield top-right origin in storyboard pixels (640, 0).
     */
    public static final Vector2 TopRight = new Vector2(640.0, 0.0);

    /**
     * The widescreen playfield top-right origin in storyboard pixels (747, 0).
     */
    public static final Vector2 TopRightWidescreen = new Vector2(747.0, 0.0);

    /**
     * The osu! playfield width in osu! pixels (512).
     */
    public static final double Width = 512.0;

    /**
     * Return the storyboard centre (320, 240).
     *
     * @return The storyboard centre (320, 240)
     */
    public static moe.tochi.osbtk.model.Vector2 getCentre() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getCentre();
    }

    /**
     * Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
     *
     * @return The base hit-object stacking offset (6.4)
     */
    public static double getHitobjectStackingOffset() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getHitobjectStackingOffset().getValue();
    }

    /**
     * Return the base osu! hit-object radius before circle-size scaling (64).
     *
     * @return The base hit-object radius (64)
     */
    public static double getObjectRadius() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getObjectRadius().getValue();
    }

    /**
     * Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
     *
     * @return The osu! playfield centre in playfield coordinates (256, 192)
     */
    public static moe.tochi.osbtk.model.Vector2 getPlayfieldCentre() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getPlayfieldCentre();
    }

    /**
     * Return the osu! playfield (editor grid) size in osu! pixels (512x384).
     *
     * @return The osu! playfield size (512x384)
     */
    public static moe.tochi.osbtk.model.Vector2 getSize() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getSize();
    }

    /**
     * Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
     *
     * @return The compact storyboard bounds
     */
    public static moe.tochi.osbtk.model.Box2 getStoryboardBounds() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getStoryboardBounds();
    }

    /**
     * Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
     *
     * @return The playfield-to-storyboard offset (64, 56)
     */
    public static moe.tochi.osbtk.model.Vector2 getStoryboardOffset() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getStoryboardOffset();
    }

    /**
     * Return the compact storyboard canvas size used for playfield conversion (640x480).
     *
     * @return The compact storyboard size (640x480)
     */
    public static moe.tochi.osbtk.model.Vector2 getStoryboardSize() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getStoryboardSize();
    }

    /**
     * Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
     *
     * @return The widescreen storyboard bounds
     */
    public static moe.tochi.osbtk.model.Box2 getStoryboardWidescreenBounds() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getStoryboardWidescreenBounds();
    }

    /**
     * Return the widescreen storyboard canvas size (854x480).
     *
     * @return The widescreen storyboard size (854x480)
     */
    public static moe.tochi.osbtk.model.Vector2 getStoryboardWidescreenSize() throws ApiException {
        return new OsuPlayfieldAPI(configuration()).getStoryboardWidescreenSize();
    }

    /**
     * Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
     *
     * @param hitObject The hit object to sample (only this object is sent, not its beatmap).
     * @param time The query time in milliseconds.
     *
     * @return The hit object's position
     */
    public static moe.tochi.osbtk.model.Vector2 hitObjectPositionAt(HitObject hitObject, Double time) throws ApiException {
        return hitObjectPositionAt(HitObjectPositionOptions.builder().hitObject(hitObject).time(time).build());
    }

    /**
     * Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
     *
     * @param options A position query against one hit object.
     *
     * @return The hit object's position
     */
    public static moe.tochi.osbtk.model.Vector2 hitObjectPositionAt(HitObjectPositionOptions options) throws ApiException {
        return new OsuPlayfieldAPI(configuration()).hitObjectPositionAt(new HitObjectPositionRequest()
            .hitObject(options.hitObject)
            .time(options.time));
    }
}
