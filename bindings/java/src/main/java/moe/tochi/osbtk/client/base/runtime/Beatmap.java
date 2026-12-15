package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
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
 * The abstract OsbClient `Beatmap` base client.
 */
public abstract class Beatmap implements AutoCloseable {
    private final BeatmapAPI api;

    /**
     * Creates a Beatmap base client.
     *
     * @param api the Beatmap API
     */
    protected Beatmap(BeatmapAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The beat duration at the time
     */
    public double beatDurationAt(BeatmapTimeOptions options) throws ApiException {
        return api.beatDurationAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time)).getValue();
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The BPM at the time
     */
    public double bpmAt(BeatmapTimeOptions options) throws ApiException {
        return api.bpmAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time)).getValue();
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The active control point, if any
     */
    public moe.tochi.osbtk.model.OptionalControlPointResult controlPointAt(BeatmapTimeOptions options) throws ApiException {
        return api.controlPointAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time));
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints(BeatmapValueOptions options) throws ApiException {
        return api.controlPoints(new BeatmapValueRequest()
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
    public double difficultyRange(Double difficulty, Double max, Double mid, Double min) throws ApiException {
        return difficultyRange(DifficultyRangeOptions.builder().difficulty(difficulty).max(max).mid(mid).min(min).build());
    }

    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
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
     * Return the number of hit objects in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The number of hit objects
     */
    public double hitObjectCount(BeatmapValueOptions options) throws ApiException {
        return api.hitObjectCount(new BeatmapValueRequest()
            .beatmap(options.beatmap)).getValue();
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects(BeatmapValueOptions options) throws ApiException {
        return api.hitObjects(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap model
     */
    public moe.tochi.osbtk.model.Beatmap info(BeatmapValueOptions options) throws ApiException {
        return api.info(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(BeatmapTimeOptions options) throws ApiException {
        return api.timingPointAt(new BeatmapTimeRequest()
            .beatmap(options.beatmap)
            .time(options.time));
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @return The beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints(BeatmapValueOptions options) throws ApiException {
        return api.timingPoints(new BeatmapValueRequest()
            .beatmap(options.beatmap));
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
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
