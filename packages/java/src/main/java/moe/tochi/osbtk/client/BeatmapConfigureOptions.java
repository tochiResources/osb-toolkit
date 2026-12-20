package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A beatmap update request.
 */
public final class BeatmapConfigureOptions {
    /**
     * The map artist.
     */
    public final String artist;
    /**
     * The audio filename.
     */
    public final String audioFilename;
    /**
     * The map creator.
     */
    public final String creator;
    /**
     * The map title.
     */
    public final String title;
    /**
     * The difficulty name.
     */
    public final String version;

    private BeatmapConfigureOptions(Builder builder) {
        this.artist = builder.artist;
        this.audioFilename = builder.audioFilename;
        this.creator = builder.creator;
        this.title = builder.title;
        this.version = builder.version;
    }

    /**
     * Creates options for `BeatmapConfigureOptions` with positional values.
     */
    public BeatmapConfigureOptions() {
        this.artist = null;
        this.audioFilename = null;
        this.creator = null;
        this.title = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapConfigureOptions` with positional values.
     */
    public BeatmapConfigureOptions(String artist) {
        this.artist = artist;
        this.audioFilename = null;
        this.creator = null;
        this.title = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapConfigureOptions` with positional values.
     */
    public BeatmapConfigureOptions(String artist, String audioFilename) {
        this.artist = artist;
        this.audioFilename = audioFilename;
        this.creator = null;
        this.title = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapConfigureOptions` with positional values.
     */
    public BeatmapConfigureOptions(String artist, String audioFilename, String creator) {
        this.artist = artist;
        this.audioFilename = audioFilename;
        this.creator = creator;
        this.title = null;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapConfigureOptions` with positional values.
     */
    public BeatmapConfigureOptions(String artist, String audioFilename, String creator, String title) {
        this.artist = artist;
        this.audioFilename = audioFilename;
        this.creator = creator;
        this.title = title;
        this.version = null;
    }

    /**
     * Creates options for `BeatmapConfigureOptions` with positional values.
     */
    public BeatmapConfigureOptions(String artist, String audioFilename, String creator, String title, String version) {
        this.artist = artist;
        this.audioFilename = audioFilename;
        this.creator = creator;
        this.title = title;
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
     * Builder for {@link BeatmapConfigureOptions}.
     */
    public static final class Builder {
        private String artist;
        private String audioFilename;
        private String creator;
        private String title;
        private String version;

        /**
         * The map artist.
         */
        public Builder artist(String value) {
            this.artist = value;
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
         * The map creator.
         */
        public Builder creator(String value) {
            this.creator = value;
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
        public BeatmapConfigureOptions build() {
            return new BeatmapConfigureOptions(this);
        }
    }
}
