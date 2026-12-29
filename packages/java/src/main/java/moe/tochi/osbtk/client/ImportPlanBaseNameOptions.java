package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * `ImportPlan.baseName`.
 */
public final class ImportPlanBaseNameOptions {
    /**
     * The beatmap artist.
     */
    public final String artist;
    /**
     * The mapset folder name (e.g. `37292 Chata - Remind`).
     */
    public final String mapset;
    /**
     * The beatmap title.
     */
    public final String title;

    private ImportPlanBaseNameOptions(Builder builder) {
        this.artist = builder.artist;
        this.mapset = builder.mapset;
        this.title = builder.title;
    }

    /**
     * Creates options for `ImportPlanBaseNameOptions` with positional values.
     */
    public ImportPlanBaseNameOptions(String mapset) {
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.artist = null;
        this.mapset = mapset;
        this.title = null;
    }

    /**
     * Creates options for `ImportPlanBaseNameOptions` with positional values.
     */
    public ImportPlanBaseNameOptions(String mapset, String artist) {
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.artist = artist;
        this.mapset = mapset;
        this.title = null;
    }

    /**
     * Creates options for `ImportPlanBaseNameOptions` with positional values.
     */
    public ImportPlanBaseNameOptions(String mapset, String artist, String title) {
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.artist = artist;
        this.mapset = mapset;
        this.title = title;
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
     * Builder for {@link ImportPlanBaseNameOptions}.
     */
    public static final class Builder {
        private String artist;
        private String mapset;
        private String title;

        /**
         * The beatmap artist.
         */
        public Builder artist(String value) {
            this.artist = value;
            return this;
        }

        /**
         * The mapset folder name (e.g. `37292 Chata - Remind`).
         */
        public Builder mapset(String value) {
            this.mapset = value;
            return this;
        }

        /**
         * The beatmap title.
         */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImportPlanBaseNameOptions build() {
            java.util.Objects.requireNonNull(mapset, "mapset");
            return new ImportPlanBaseNameOptions(this);
        }
    }
}
