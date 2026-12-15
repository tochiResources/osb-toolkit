package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.MapsetInput;
import java.util.List;

/**
 * A generator runtime mapset assignment request.
 */
public final class GeneratorAssignMapsetOptions {
    /**
     * The mapset to assign.
     */
    public final MapsetInput mapset;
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
        private MapsetInput mapset;
        private Boolean select;
        private Integer timeline;

        /**
         * The mapset to assign.
         */
        public Builder mapset(MapsetInput value) {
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
