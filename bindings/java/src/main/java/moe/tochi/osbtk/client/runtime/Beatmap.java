package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.BeatmapAPI;
import moe.tochi.osbtk.model.BeatmapTimeRequest;
import moe.tochi.osbtk.model.BeatmapValueRequest;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.ControlPointsResult;
import moe.tochi.osbtk.model.DifficultyRangeRequest;
import moe.tochi.osbtk.model.HitObjectsResult;
import moe.tochi.osbtk.model.OptionalControlPointResult;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTickRequest;
import moe.tochi.osbtk.model.TimingTicksResult;
import moe.tochi.osbtk.client.BeatmapTimeOptions;
import moe.tochi.osbtk.client.BeatmapValueOptions;
import moe.tochi.osbtk.client.DifficultyRangeOptions;
import moe.tochi.osbtk.client.TimingTickOptions;
import java.util.List;

/**
 * The OsbClient `Beatmap` client.
 */
public final class Beatmap {
    private final BeatmapAPI api;

    /**
     * Creates a Beatmap OsbClient.
     *
     * @param api the Beatmap API
     */
    public Beatmap(BeatmapAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Beatmap` client.
     *
     * @param value the value to test
     * @return true when the value is a `Beatmap` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Beatmap;
    }

    /**
     * The beat duration at the time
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
     * The BPM at the time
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
     * The active control point, if any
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
     * The beatmap's control points
     *
     * @param options A value request carrying a beatmap.
     *
     * @return The beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints(BeatmapValueOptions options) throws ApiException {
        return api.controlPoints(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * The scaled difficulty value
     *
     * @param difficulty The difficulty setting value in `0..=10`.
     * @param max The output value at difficulty `10`.
     * @param mid The output value at difficulty `5`.
     * @param min The output value at difficulty `0`.
     *
     * @return The scaled difficulty value
     */
    public double difficultyRange(Double difficulty, Double max, Double mid, Double min) throws ApiException {
        return difficultyRange(DifficultyRangeOptions.builder().difficulty(difficulty).max(max).mid(mid).min(min).build());
    }

    /**
     * The scaled difficulty value
     *
     * @param options A `Beatmap.difficultyRange` request.
     *
     * @return The scaled difficulty value
     */
    public double difficultyRange(DifficultyRangeOptions options) throws ApiException {
        return api.difficultyRange(new DifficultyRangeRequest()
            .difficulty(options.difficulty)
            .max(options.max)
            .mid(options.mid)
            .min(options.min)).getValue();
    }

    /**
     * The number of hit objects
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
     * The beatmap's hit objects
     *
     * @param options A value request carrying a beatmap.
     *
     * @return The beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects(BeatmapValueOptions options) throws ApiException {
        return api.hitObjects(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * The beatmap model
     *
     * @param options A value request carrying a beatmap.
     *
     * @return The beatmap model
     */
    public moe.tochi.osbtk.model.Beatmap info(BeatmapValueOptions options) throws ApiException {
        return api.info(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * The active red timing point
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

    /**
     * The beatmap's red timing points
     *
     * @param options A value request carrying a beatmap.
     *
     * @return The beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints(BeatmapValueOptions options) throws ApiException {
        return api.timingPoints(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * The timing ticks in the requested range
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(TimingTickOptions options) throws ApiException {
        return api.timingTicks(new TimingTickRequest()
            .beatmap(options.beatmap)
            .endTime(options.endTime)
            .snapDivisor(options.snapDivisor)
            .startTime(options.startTime));
    }
}
