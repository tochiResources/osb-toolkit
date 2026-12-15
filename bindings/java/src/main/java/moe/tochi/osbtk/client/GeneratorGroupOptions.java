package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.LayerHandle;
import java.util.List;

/**
 * Create an anonymous nested child group beneath the specified parent layer or group.
 */
public final class GeneratorGroupOptions {
    /**
     * The parent layer or group handle.
     */
    public final LayerHandle parent;

    private GeneratorGroupOptions(Builder builder) {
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
     * Builder for {@link GeneratorGroupOptions}.
     */
    public static final class Builder {
        private LayerHandle parent;

        /**
         * The parent layer or group handle.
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
        public GeneratorGroupOptions build() {
            java.util.Objects.requireNonNull(parent, "parent");
            return new GeneratorGroupOptions(this);
        }
    }
}
