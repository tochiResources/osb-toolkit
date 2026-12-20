package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Look up a sprite, animation or sample on a layer or group by index.
 */
public final class LayerObjectOptions {
    /**
     * The index among the layer's sprites, animations or samples.
     */
    public final Integer index;

    private LayerObjectOptions(Builder builder) {
        this.index = builder.index;
    }

    /**
     * Creates options for `LayerObjectOptions` with positional values.
     */
    public LayerObjectOptions(Integer index) {
        java.util.Objects.requireNonNull(index, "index");
        this.index = index;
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
     * Builder for {@link LayerObjectOptions}.
     */
    public static final class Builder {
        private Integer index;

        /**
         * The index among the layer's sprites, animations or samples.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public LayerObjectOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            return new LayerObjectOptions(this);
        }
    }
}
