package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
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
 * The abstract stateless OsbClient `Beatmap` base client.
 */
public abstract class Beatmap {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @return The beat duration at the time
     */
    public static double beatDurationAt(moe.tochi.osbtk.model.Beatmap beatmap, Double time) throws ApiException {
        return beatDurationAt(BeatmapTimeOptions.builder().beatmap(beatmap).time(time).build());
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The beat duration at the time
     */
    public static double beatDurationAt(BeatmapTimeOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).beatDurationAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time)).getValue();
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @return The BPM at the time
     */
    public static double bpmAt(moe.tochi.osbtk.model.Beatmap beatmap, Double time) throws ApiException {
        return bpmAt(BeatmapTimeOptions.builder().beatmap(beatmap).time(time).build());
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The BPM at the time
     */
    public static double bpmAt(BeatmapTimeOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).bpmAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time)).getValue();
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @return The active control point, if any
     */
    public static moe.tochi.osbtk.model.OptionalControlPointResult controlPointAt(moe.tochi.osbtk.model.Beatmap beatmap, Double time) throws ApiException {
        return controlPointAt(BeatmapTimeOptions.builder().beatmap(beatmap).time(time).build());
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The active control point, if any
     */
    public static moe.tochi.osbtk.model.OptionalControlPointResult controlPointAt(BeatmapTimeOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).controlPointAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time));
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @param beatmap The beatmap model.
     *
     * @return The beatmap's control points
     */
    public static moe.tochi.osbtk.model.ControlPointsResult controlPoints(moe.tochi.osbtk.model.Beatmap beatmap) throws ApiException {
        return controlPoints(BeatmapValueOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap's control points
     */
    public static moe.tochi.osbtk.model.ControlPointsResult controlPoints(BeatmapValueOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).controlPoints(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param difficulty The difficulty setting value in `0..=10`.
     * @param max The output value at difficulty `10`.
     * @param mid The output value at difficulty `5`.
     * @param min The output value at difficulty `0`.
     *
     * @return The scaled difficulty value
     */
    public static double difficultyRange(Double difficulty, Double max, Double mid, Double min) throws ApiException {
        return difficultyRange(DifficultyRangeOptions.builder().difficulty(difficulty).max(max).mid(mid).min(min).build());
    }

    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @return The scaled difficulty value
     */
    public static double difficultyRange(DifficultyRangeOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).difficultyRange(new DifficultyRangeRequest()
            .difficulty(options.difficulty)
            .max(options.max)
            .mid(options.mid)
            .min(options.min)).getValue();
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * @param beatmap The beatmap model.
     *
     * @return The number of hit objects
     */
    public static double hitObjectCount(moe.tochi.osbtk.model.Beatmap beatmap) throws ApiException {
        return hitObjectCount(BeatmapValueOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The number of hit objects
     */
    public static double hitObjectCount(BeatmapValueOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).hitObjectCount(new BeatmapValueRequest()
            .beatmap(options.beatmap)).getValue();
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @param beatmap The beatmap model.
     *
     * @return The beatmap's hit objects
     */
    public static moe.tochi.osbtk.model.HitObjectsResult hitObjects(moe.tochi.osbtk.model.Beatmap beatmap) throws ApiException {
        return hitObjects(BeatmapValueOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap's hit objects
     */
    public static moe.tochi.osbtk.model.HitObjectsResult hitObjects(BeatmapValueOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).hitObjects(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @param beatmap The beatmap model.
     *
     * @return The beatmap model
     */
    public static moe.tochi.osbtk.model.Beatmap info(moe.tochi.osbtk.model.Beatmap beatmap) throws ApiException {
        return info(BeatmapValueOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap model
     */
    public static moe.tochi.osbtk.model.Beatmap info(BeatmapValueOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).info(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @return The active red timing point
     */
    public static moe.tochi.osbtk.model.ControlPoint timingPointAt(moe.tochi.osbtk.model.Beatmap beatmap, Double time) throws ApiException {
        return timingPointAt(BeatmapTimeOptions.builder().beatmap(beatmap).time(time).build());
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The active red timing point
     */
    public static moe.tochi.osbtk.model.ControlPoint timingPointAt(BeatmapTimeOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).timingPointAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time));
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @param beatmap The beatmap model.
     *
     * @return The beatmap's red timing points
     */
    public static moe.tochi.osbtk.model.TimingPointsResult timingPoints(moe.tochi.osbtk.model.Beatmap beatmap) throws ApiException {
        return timingPoints(BeatmapValueOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap's red timing points
     */
    public static moe.tochi.osbtk.model.TimingPointsResult timingPoints(BeatmapValueOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).timingPoints(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param beatmap The beatmap model.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @return The timing ticks in the requested range
     */
    public static moe.tochi.osbtk.model.TimingTicksResult timingTicks(moe.tochi.osbtk.model.Beatmap beatmap, Double endTime, Integer snapDivisor, Double startTime) throws ApiException {
        return timingTicks(TimingTickOptions.builder().beatmap(beatmap).endTime(endTime).snapDivisor(snapDivisor).startTime(startTime).build());
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @return The timing ticks in the requested range
     */
    public static moe.tochi.osbtk.model.TimingTicksResult timingTicks(TimingTickOptions options) throws ApiException {
        return new BeatmapAPI(configuration()).timingTicks(new TimingTickRequest()
            .beatmap(options.beatmap)
            .endTime(options.endTime)
            .snapDivisor(options.snapDivisor)
            .startTime(options.startTime));
    }
}
