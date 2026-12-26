package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to resolve a beatmap's hitsound timeline.
 */
public final class BeatmapHitsoundOptions {
    /**
     * osu!'s audio offset in milliseconds: a positive value moves every
     * event that much earlier relative to the music.
     */
    public final Double audioOffset;
    /**
     * The mapset folder (or `.osz` archive / `.osu` file) used for beatmap
     * hitsound samples that select a custom sample bank.
     */
    public final String mapsetPath;
    /**
     * Prefer the skin's samples over the mapset's samples.
     */
    public final Boolean skinHitsounds;
    /**
     * A skin folder path or `.osk` archive (default: the bundled skin).
     */
    public final String skinPath;

    private BeatmapHitsoundOptions(Builder builder) {
        this.audioOffset = builder.audioOffset;
        this.mapsetPath = builder.mapsetPath;
        this.skinHitsounds = builder.skinHitsounds;
        this.skinPath = builder.skinPath;
    }

    /**
     * Creates options for `BeatmapHitsoundOptions` with positional values.
     */
    public BeatmapHitsoundOptions() {
        this.audioOffset = null;
        this.mapsetPath = null;
        this.skinHitsounds = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `BeatmapHitsoundOptions` with positional values.
     */
    public BeatmapHitsoundOptions(Double audioOffset) {
        this.audioOffset = audioOffset;
        this.mapsetPath = null;
        this.skinHitsounds = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `BeatmapHitsoundOptions` with positional values.
     */
    public BeatmapHitsoundOptions(Double audioOffset, String mapsetPath) {
        this.audioOffset = audioOffset;
        this.mapsetPath = mapsetPath;
        this.skinHitsounds = null;
        this.skinPath = null;
    }

    /**
     * Creates options for `BeatmapHitsoundOptions` with positional values.
     */
    public BeatmapHitsoundOptions(Double audioOffset, String mapsetPath, Boolean skinHitsounds) {
        this.audioOffset = audioOffset;
        this.mapsetPath = mapsetPath;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = null;
    }

    /**
     * Creates options for `BeatmapHitsoundOptions` with positional values.
     */
    public BeatmapHitsoundOptions(Double audioOffset, String mapsetPath, Boolean skinHitsounds, String skinPath) {
        this.audioOffset = audioOffset;
        this.mapsetPath = mapsetPath;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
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
     * Builder for {@link BeatmapHitsoundOptions}.
     */
    public static final class Builder {
        private Double audioOffset;
        private String mapsetPath;
        private Boolean skinHitsounds;
        private String skinPath;

        /**
         * osu!'s audio offset in milliseconds: a positive value moves every
         * event that much earlier relative to the music.
         */
        public Builder audioOffset(Double value) {
            this.audioOffset = value;
            return this;
        }

        /**
         * The mapset folder (or `.osz` archive / `.osu` file) used for beatmap
         * hitsound samples that select a custom sample bank.
         */
        public Builder mapsetPath(String value) {
            this.mapsetPath = value;
            return this;
        }

        /**
         * Prefer the skin's samples over the mapset's samples.
         */
        public Builder skinHitsounds(Boolean value) {
            this.skinHitsounds = value;
            return this;
        }

        /**
         * A skin folder path or `.osk` archive (default: the bundled skin).
         */
        public Builder skinPath(String value) {
            this.skinPath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public BeatmapHitsoundOptions build() {
            return new BeatmapHitsoundOptions(this);
        }
    }
}
