package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.BeatmapAPI;
import moe.tochi.osbtk.model.BeatmapConfigureRequest;
import moe.tochi.osbtk.model.BeatmapHitsoundRequest;
import moe.tochi.osbtk.model.BeatmapTimeRequest;
import moe.tochi.osbtk.model.BeatmapValueRequest;
import moe.tochi.osbtk.model.ControlPointsResult;
import moe.tochi.osbtk.model.DifficultyRangeRequest;
import moe.tochi.osbtk.model.HitObjectsResult;
import moe.tochi.osbtk.model.HitsoundsResult;
import moe.tochi.osbtk.model.OptionalControlPointResult;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTickRequest;
import moe.tochi.osbtk.model.TimingTicksResult;
import moe.tochi.osbtk.client.BeatmapConfigureOptions;
import moe.tochi.osbtk.client.BeatmapHitsoundOptions;
import moe.tochi.osbtk.client.BeatmapTimeOptions;
import moe.tochi.osbtk.client.DifficultyRangeOptions;
import moe.tochi.osbtk.client.TimingTickOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Beatmap` base client.
 */
public abstract class Beatmap implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final BeatmapAPI api;

    /**
     * Creates a Beatmap base client.
     *
     * @param configuration the client configuration
     * @param api the Beatmap API
     * @param value the bound runtime value model
     */
    protected Beatmap(ApiClient configuration, BeatmapAPI api, Object value) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.value = value;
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

    /** Wraps a runtime value factory result as its public client. */
    protected Object createValueClient(String tag, Object value) {
        return value;
    }

    /** Wraps a scene camera lookup result as its public client. */
    protected Object cameraValueClient(Object value) {
        return value;
    }

    /** Coerces the bound runtime value model to a generated request property model. */
    protected static <T> T bindValue(Class<T> model, Object value) {
        if (value == null) {
            return null;
        }
        if (model.isInstance(value)) {
            return model.cast(value);
        }
        com.google.gson.Gson gson = moe.tochi.osbtk.JSON.getGson();
        com.google.gson.JsonObject source = gson.toJsonTree(value).getAsJsonObject();
        com.google.gson.JsonObject merged;
        try {
            java.lang.reflect.Field field = model.getField("openapiFields");
            @SuppressWarnings("unchecked")
            java.util.Set<String> allowed = (java.util.Set<String>) field.get(null);
            merged = gson.toJsonTree(model.getDeclaredConstructor().newInstance()).getAsJsonObject();
            for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : source.entrySet()) {
                if (allowed.contains(entry.getKey()) && !entry.getValue().isJsonNull()) {
                    merged.add(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception error) {
            throw new IllegalStateException("Cannot bind runtime value to " + model.getName(), error);
        }
        return gson.fromJson(merged, model);
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @return The beat duration at the time
     */
    public double beatDurationAt(Double time) throws ApiException {
        return beatDurationAt(BeatmapTimeOptions.builder().time(time).build());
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
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @return The BPM at the time
     */
    public double bpmAt(Double time) throws ApiException {
        return bpmAt(BeatmapTimeOptions.builder().time(time).build());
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
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param time The query time in milliseconds.
     *
     * @return The active control point, if any
     */
    public moe.tochi.osbtk.model.OptionalControlPointResult controlPointAt(Double time) throws ApiException {
        return controlPointAt(BeatmapTimeOptions.builder().time(time).build());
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
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .time(options.time));
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @return The beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints() throws ApiException {
        return api.controlPoints(new BeatmapValueRequest()
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value)));
    }

    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param difficulty The difficulty setting value in `0..=10`.
     * @param min The output value at difficulty `0`.
     * @param mid The output value at difficulty `5`.
     * @param max The output value at difficulty `10`.
     *
     * @return The scaled difficulty value
     */
    public double difficultyRange(Double difficulty, Double min, Double mid, Double max) throws ApiException {
        return difficultyRange(DifficultyRangeOptions.builder().difficulty(difficulty).min(min).mid(mid).max(max).build());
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
     * @return The number of hit objects
     */
    public double hitObjectCount() throws ApiException {
        return api.hitObjectCount(new BeatmapValueRequest()
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))).getValue();
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @return The beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects() throws ApiException {
        return api.hitObjects(new BeatmapValueRequest()
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value)));
    }

    /**
     * Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.
     *
     * @return The resolved hitsound timeline
     */
    public moe.tochi.osbtk.model.HitsoundsResult hitsounds() throws ApiException {
        return hitsounds(BeatmapHitsoundOptions.builder().build());
    }

    /**
     * Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.
     *
     * @param audioOffset osu!'s audio offset in milliseconds: a positive value moves every event that much earlier relative to the music.
     *
     * @return The resolved hitsound timeline
     */
    public moe.tochi.osbtk.model.HitsoundsResult hitsounds(Double audioOffset) throws ApiException {
        return hitsounds(BeatmapHitsoundOptions.builder().audioOffset(audioOffset).build());
    }

    /**
     * Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.
     *
     * @param audioOffset osu!'s audio offset in milliseconds: a positive value moves every event that much earlier relative to the music.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The resolved hitsound timeline
     */
    public moe.tochi.osbtk.model.HitsoundsResult hitsounds(Double audioOffset, BeatmapHitsoundOptions.Builder options) throws ApiException {
        return hitsounds(options.audioOffset(audioOffset).build());
    }

    /**
     * Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.
     *
     * @param options A request to resolve a beatmap's hitsound timeline.
     *
     * @return The resolved hitsound timeline
     */
    public moe.tochi.osbtk.model.HitsoundsResult hitsounds(BeatmapHitsoundOptions options) throws ApiException {
        return api.hitsounds(new BeatmapHitsoundRequest()
            .audioOffset(options.audioOffset)
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .mapsetPath(options.mapsetPath)
            .skinHitsounds(options.skinHitsounds)
            .skinPath(options.skinPath));
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @return The beatmap model
     */
    public moe.tochi.osbtk.client.runtime.Beatmap info() throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Beatmap) createValueClient("Beatmap", api.info(new BeatmapValueRequest()
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))));
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint timingPointAt(Double time) throws ApiException {
        return timingPointAt(BeatmapTimeOptions.builder().time(time).build());
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint timingPointAt(BeatmapTimeOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.ControlPoint) createValueClient("ControlPoint", api.timingPointAt(new BeatmapTimeRequest()
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .time(options.time)));
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @return The beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints() throws ApiException {
        return api.timingPoints(new BeatmapValueRequest()
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value)));
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param startTime The range start time in milliseconds.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(Double startTime, Double endTime, Integer snapDivisor) throws ApiException {
        return timingTicks(TimingTickOptions.builder().startTime(startTime).endTime(endTime).snapDivisor(snapDivisor).build());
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
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .endTime(options.endTime)
            .snapDivisor(options.snapDivisor)
            .startTime(options.startTime));
    }

    /**
     * Update the beatmap runtime value's metadata fields and return it.
     *
     * @param options A beatmap update request.
     *
     * @return Update the beatmap runtime value's metadata fields and return it.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap configure(BeatmapConfigureOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Beatmap) createValueClient("Beatmap", api.configure(new BeatmapConfigureRequest()
            .artist(options.artist)
            .audioFilename(options.audioFilename)
            .beatmap(bindValue(moe.tochi.osbtk.model.Beatmap.class, this.value))
            .creator(options.creator)
            .title(options.title)
            .version(options.version)));
    }
}
