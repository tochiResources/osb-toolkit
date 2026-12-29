package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Mapset;
import java.util.List;
import java.util.Map;

/**
 * A generator runtime mapset assignment request.
 */
public final class GeneratorAssignMapsetOptions {
    /**
     * The mapset to assign.
     */
    public final Mapset mapset;
    /**
     * Whether to activate the mapset (default `true`).
     */
    public final Boolean select;
    /**
     * The target timeline index (defaults to the active timeline).
     */
    public final Integer timeline;

    private GeneratorAssignMapsetOptions(Builder builder) {
        this.mapset = builder.mapset;
        this.select = builder.select;
        this.timeline = builder.timeline;
    }

    /**
     * Creates options for `GeneratorAssignMapsetOptions` with positional values.
     */
    public GeneratorAssignMapsetOptions(Mapset mapset) {
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.mapset = mapset;
        this.select = null;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorAssignMapsetOptions` with positional values.
     */
    public GeneratorAssignMapsetOptions(Mapset mapset, Boolean select) {
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.mapset = mapset;
        this.select = select;
        this.timeline = null;
    }

    /**
     * Creates options for `GeneratorAssignMapsetOptions` with positional values.
     */
    public GeneratorAssignMapsetOptions(Mapset mapset, Boolean select, Integer timeline) {
        java.util.Objects.requireNonNull(mapset, "mapset");
        this.mapset = mapset;
        this.select = select;
        this.timeline = timeline;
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
     * Builder for {@link GeneratorAssignMapsetOptions}.
     */
    public static final class Builder {
        private Mapset mapset;
        private Boolean select;
        private Integer timeline;

        /**
         * The mapset to assign.
         */
        public Builder mapset(Mapset value) {
            this.mapset = value;
            return this;
        }

        /**
         * Whether to activate the mapset (default `true`).
         */
        public Builder select(Boolean value) {
            this.select = value;
            return this;
        }

        /**
         * The target timeline index (defaults to the active timeline).
         */
        public Builder timeline(Integer value) {
            this.timeline = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorAssignMapsetOptions build() {
            java.util.Objects.requireNonNull(mapset, "mapset");
            return new GeneratorAssignMapsetOptions(this);
        }
    }
}
