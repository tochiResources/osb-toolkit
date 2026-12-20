package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.BeatmapBreak;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.HitObject;
import java.util.List;
import java.util.Map;

/**
 * A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
 */
public final class BeatmapCreateOptions {
    /**
     * Approach rate.
     */
    public final Double approachRate;
    /**
     * The map artist.
     */
    public final String artist;
    /**
     * The map artist in its original script.
     */
    public final String artistUnicode;
    /**
     * The audio filename.
     */
    public final String audioFilename;
    /**
     * `[General]` `AudioLeadIn` in milliseconds.
     */
    public final Double audioLeadIn;
    /**
     * The mapset background filename.
     */
    public final String backgroundPath;
    /**
     * The beatmap set id.
     */
    public final Long beatmapSetId;
    /**
     * Editor bookmark timestamps.
     */
    public final List<Double> bookmarks;
    /**
     * Break intervals.
     */
    public final List<BeatmapBreak> breaks;
    /**
     * Circle size.
     */
    public final Double circleSize;
    /**
     * Combo colors.
     */
    public final List<Color4> comboColors;
    /**
     * The map creator.
     */
    public final String creator;
    /**
     * The `.osu` format version.
     */
    public final Integer formatVersion;
    /**
     * Hit objects.
     */
    public final List<HitObject> hitObjects;
    /**
     * HP drain rate.
     */
    public final Double hpDrainRate;
    /**
     * The beatmap id.
     */
    public final Long id;
    /**
     * The ruleset mode.
     */
    public final Integer mode;
    /**
     * Overall difficulty.
     */
    public final Double overallDifficulty;
    /**
     * `[General]` `PreviewTime` in milliseconds (`-1` when unset).
     */
    public final Double previewTime;
    /**
     * Slider velocity multiplier.
     */
    public final Double sliderMultiplier;
    /**
     * Slider tick rate.
     */
    public final Double sliderTickRate;
    /**
     * The map's source.
     */
    public final String source;
    /**
     * Stack leniency.
     */
    public final Double stackLeniency;
    /**
     * The map's tags.
     */
    public final String tags;
    /**
     * Timing points.
     */
    public final List<ControlPoint> timingPoints;
    /**
     * The map title.
     */
    public final String title;
    /**
     * The map title in its original script.
     */
    public final String titleUnicode;
    /**
     * The difficulty name.
     */
    public final String version;

    private BeatmapCreateOptions(Builder builder) {
        this.approachRate = builder.approachRate;
        this.artist = builder.artist;
        this.artistUnicode = builder.artistUnicode;
        this.audioFilename = builder.audioFilename;
        this.audioLeadIn = builder.audioLeadIn;
        this.backgroundPath = builder.backgroundPath;
        this.beatmapSetId = builder.beatmapSetId;
        this.bookmarks = builder.bookmarks;
        this.breaks = builder.breaks;
        this.circleSize = builder.circleSize;
        this.comboColors = builder.comboColors;
        this.creator = builder.creator;
        this.formatVersion = builder.formatVersion;
        this.hitObjects = builder.hitObjects;
        this.hpDrainRate = builder.hpDrainRate;
        this.id = builder.id;
        this.mode = builder.mode;
        this.overallDifficulty = builder.overallDifficulty;
        this.previewTime = builder.previewTime;
        this.sliderMultiplier = builder.sliderMultiplier;
        this.sliderTickRate = builder.sliderTickRate;
        this.source = builder.source;
        this.stackLeniency = builder.stackLeniency;
        this.tags = builder.tags;
        this.timingPoints = builder.timingPoints;
        this.title = builder.title;
        this.titleUnicode = builder.titleUnicode;
        this.version = builder.version;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions() {
        this.approachRate = null;
        this.artist = null;
        this.artistUnicode = null;
        this.audioFilename = null;
        this.audioLeadIn = null;
        this.backgroundPath = null;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate) {
        this.approachRate = approachRate;
        this.artist = null;
        this.artistUnicode = null;
        this.audioFilename = null;
        this.audioLeadIn = null;
        this.backgroundPath = null;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = null;
        this.audioFilename = null;
        this.audioLeadIn = null;
        this.backgroundPath = null;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = null;
        this.audioLeadIn = null;
        this.backgroundPath = null;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = null;
        this.backgroundPath = null;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = null;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = null;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = null;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = null;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = null;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = null;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = null;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = null;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = null;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = null;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = null;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = null;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = null;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = null;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = null;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = null;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = null;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = null;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source, Double stackLeniency) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = stackLeniency;
        this.tags = null;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source, Double stackLeniency, String tags) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = stackLeniency;
        this.tags = tags;
        this.timingPoints = null;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source, Double stackLeniency, String tags, List<ControlPoint> timingPoints) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = stackLeniency;
        this.tags = tags;
        this.timingPoints = timingPoints;
        this.title = null;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source, Double stackLeniency, String tags, List<ControlPoint> timingPoints, String title) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = stackLeniency;
        this.tags = tags;
        this.timingPoints = timingPoints;
        this.title = title;
        this.titleUnicode = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source, Double stackLeniency, String tags, List<ControlPoint> timingPoints, String title, String titleUnicode) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = stackLeniency;
        this.tags = tags;
        this.timingPoints = timingPoints;
        this.title = title;
        this.titleUnicode = titleUnicode;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapCreateOptions` with positional values.
     */
    public BeatmapCreateOptions(Double approachRate, String artist, String artistUnicode, String audioFilename, Double audioLeadIn, String backgroundPath, Long beatmapSetId, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double previewTime, Double sliderMultiplier, Double sliderTickRate, String source, Double stackLeniency, String tags, List<ControlPoint> timingPoints, String title, String titleUnicode, String version) {
        this.approachRate = approachRate;
        this.artist = artist;
        this.artistUnicode = artistUnicode;
        this.audioFilename = audioFilename;
        this.audioLeadIn = audioLeadIn;
        this.backgroundPath = backgroundPath;
        this.beatmapSetId = beatmapSetId;
        this.bookmarks = bookmarks;
        this.breaks = breaks;
        this.circleSize = circleSize;
        this.comboColors = comboColors;
        this.creator = creator;
        this.formatVersion = formatVersion;
        this.hitObjects = hitObjects;
        this.hpDrainRate = hpDrainRate;
        this.id = id;
        this.mode = mode;
        this.overallDifficulty = overallDifficulty;
        this.previewTime = previewTime;
        this.sliderMultiplier = sliderMultiplier;
        this.sliderTickRate = sliderTickRate;
        this.source = source;
        this.stackLeniency = stackLeniency;
        this.tags = tags;
        this.timingPoints = timingPoints;
        this.title = title;
        this.titleUnicode = titleUnicode;
        this.version = version;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link BeatmapCreateOptions}.
     */
    public static final class Builder {
        private Double approachRate;
        private String artist;
        private String artistUnicode;
        private String audioFilename;
        private Double audioLeadIn;
        private String backgroundPath;
        private Long beatmapSetId;
        private List<Double> bookmarks;
        private List<BeatmapBreak> breaks;
        private Double circleSize;
        private List<Color4> comboColors;
        private String creator;
        private Integer formatVersion;
        private List<HitObject> hitObjects;
        private Double hpDrainRate;
        private Long id;
        private Integer mode;
        private Double overallDifficulty;
        private Double previewTime;
        private Double sliderMultiplier;
        private Double sliderTickRate;
        private String source;
        private Double stackLeniency;
        private String tags;
        private List<ControlPoint> timingPoints;
        private String title;
        private String titleUnicode;
        private String version;

        /**
         * Approach rate.
         */
        public Builder approachRate(Double value) {
            this.approachRate = value;
            return this;
        }

        /**
         * The map artist.
         */
        public Builder artist(String value) {
            this.artist = value;
            return this;
        }

        /**
         * The map artist in its original script.
         */
        public Builder artistUnicode(String value) {
            this.artistUnicode = value;
            return this;
        }

        /**
         * The audio filename.
         */
        public Builder audioFilename(String value) {
            this.audioFilename = value;
            return this;
        }

        /**
         * `[General]` `AudioLeadIn` in milliseconds.
         */
        public Builder audioLeadIn(Double value) {
            this.audioLeadIn = value;
            return this;
        }

        /**
         * The mapset background filename.
         */
        public Builder backgroundPath(String value) {
            this.backgroundPath = value;
            return this;
        }

        /**
         * The beatmap set id.
         */
        public Builder beatmapSetId(Long value) {
            this.beatmapSetId = value;
            return this;
        }

        /**
         * Editor bookmark timestamps.
         */
        public Builder bookmarks(List<Double> value) {
            this.bookmarks = value;
            return this;
        }

        /**
         * Break intervals.
         */
        public Builder breaks(List<BeatmapBreak> value) {
            this.breaks = value;
            return this;
        }

        /**
         * Circle size.
         */
        public Builder circleSize(Double value) {
            this.circleSize = value;
            return this;
        }

        /**
         * Combo colors.
         */
        public Builder comboColors(List<Color4> value) {
            this.comboColors = value;
            return this;
        }

        /**
         * The map creator.
         */
        public Builder creator(String value) {
            this.creator = value;
            return this;
        }

        /**
         * The `.osu` format version.
         */
        public Builder formatVersion(Integer value) {
            this.formatVersion = value;
            return this;
        }

        /**
         * Hit objects.
         */
        public Builder hitObjects(List<HitObject> value) {
            this.hitObjects = value;
            return this;
        }

        /**
         * HP drain rate.
         */
        public Builder hpDrainRate(Double value) {
            this.hpDrainRate = value;
            return this;
        }

        /**
         * The beatmap id.
         */
        public Builder id(Long value) {
            this.id = value;
            return this;
        }

        /**
         * The ruleset mode.
         */
        public Builder mode(Integer value) {
            this.mode = value;
            return this;
        }

        /**
         * Overall difficulty.
         */
        public Builder overallDifficulty(Double value) {
            this.overallDifficulty = value;
            return this;
        }

        /**
         * `[General]` `PreviewTime` in milliseconds (`-1` when unset).
         */
        public Builder previewTime(Double value) {
            this.previewTime = value;
            return this;
        }

        /**
         * Slider velocity multiplier.
         */
        public Builder sliderMultiplier(Double value) {
            this.sliderMultiplier = value;
            return this;
        }

        /**
         * Slider tick rate.
         */
        public Builder sliderTickRate(Double value) {
            this.sliderTickRate = value;
            return this;
        }

        /**
         * The map's source.
         */
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Stack leniency.
         */
        public Builder stackLeniency(Double value) {
            this.stackLeniency = value;
            return this;
        }

        /**
         * The map's tags.
         */
        public Builder tags(String value) {
            this.tags = value;
            return this;
        }

        /**
         * Timing points.
         */
        public Builder timingPoints(List<ControlPoint> value) {
            this.timingPoints = value;
            return this;
        }

        /**
         * The map title.
         */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /**
         * The map title in its original script.
         */
        public Builder titleUnicode(String value) {
            this.titleUnicode = value;
            return this;
        }

        /**
         * The difficulty name.
         */
        public Builder version(String value) {
            this.version = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public BeatmapCreateOptions build() {
            return new BeatmapCreateOptions(this);
        }
    }
}
