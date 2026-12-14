package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.BeatmapAPI;
import moe.tochi.osbtk.model.BeatmapTimeRequest;
import moe.tochi.osbtk.model.BeatmapValueRequest;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.OptionalControlPointResult;
import moe.tochi.osbtk.client.BeatmapTimeOptions;
import moe.tochi.osbtk.client.BeatmapValueOptions;
import java.util.List;

/**
 * The clean `Beatmap` client.
 */
public final class Beatmap {
    private final BeatmapAPI api;

    public Beatmap(BeatmapAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Beatmap;
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @param options A `Beatmap.*` value query.
     *
     * @return The beat duration at the time
     */
    public double beatDurationAt(BeatmapTimeOptions options) throws ApiException {
        return api.beatDurationAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time)).getValue();
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @param options A `Beatmap.*` value query.
     *
     * @return The BPM at the time
     */
    public double bpmAt(BeatmapTimeOptions options) throws ApiException {
        return api.bpmAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time)).getValue();
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @param options A `Beatmap.*` value query.
     *
     * @return The active control point, if any
     */
    public moe.tochi.osbtk.model.OptionalControlPointResult controlPointAt(BeatmapTimeOptions options) throws ApiException {
        return api.controlPointAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time));
    }

    /**
     * A value request carrying a beatmap.
     *
     * @param options A value request carrying a beatmap.
     *
     * @return The number of hit objects
     */
    public double hitObjectCount(BeatmapValueOptions options) throws ApiException {
        return api.hitObjectCount(new BeatmapValueRequest()
            .beatmap(options.beatmap)).getValue();
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @param options A `Beatmap.*` value query.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(BeatmapTimeOptions options) throws ApiException {
        return api.timingPointAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time));
    }
}
