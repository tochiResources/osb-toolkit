package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.LayerHandle;
import java.util.List;

/**
 * A `Generator.createSegment` request.
 */
public final class GeneratorSegmentOptions {
    /**
     * The parent layer handle.
     */
    public final LayerHandle parent;

    private GeneratorSegmentOptions(Builder builder) {
        this.parent = builder.parent;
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
     * Builder for {@link GeneratorSegmentOptions}.
     */
    public static final class Builder {
        private LayerHandle parent;

        /**
         * The parent layer handle.
         */
        public Builder parent(LayerHandle value) {
            this.parent = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GeneratorSegmentOptions build() {
            java.util.Objects.requireNonNull(parent, "parent");
            return new GeneratorSegmentOptions(this);
        }
    }
}
