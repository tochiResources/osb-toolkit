package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeParseOptions;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
 */
public final class AeParseAepOptions {
    /**
     * The `.aep` file bytes.
     */
    public final List<Integer> bytes;
    /**
     * How keyframes are parsed (custom easing intensity, ...).
     */
    public final AeParseOptions options;
    /**
     * The `.aep` file path (used when `bytes` is empty).
     */
    public final String path;

    private AeParseAepOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.options = builder.options;
        this.path = builder.path;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions() {
        this.bytes = null;
        this.options = null;
        this.path = null;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions(List<Integer> bytes) {
        this.bytes = bytes;
        this.options = null;
        this.path = null;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions(List<Integer> bytes, AeParseOptions options) {
        this.bytes = bytes;
        this.options = options;
        this.path = null;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions(List<Integer> bytes, AeParseOptions options, String path) {
        this.bytes = bytes;
        this.options = options;
        this.path = path;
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
     * Builder for {@link AeParseAepOptions}.
     */
    public static final class Builder {
        private List<Integer> bytes;
        private AeParseOptions options;
        private String path;

        /**
         * The `.aep` file bytes.
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        /**
         * How keyframes are parsed (custom easing intensity, ...).
         */
        public Builder options(AeParseOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The `.aep` file path (used when `bytes` is empty).
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AeParseAepOptions build() {
            return new AeParseAepOptions(this);
        }
    }
}
