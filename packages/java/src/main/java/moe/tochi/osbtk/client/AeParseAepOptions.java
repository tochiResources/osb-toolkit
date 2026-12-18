package moe.tochi.osbtk.client;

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
     * The `.aep` file path (used when `bytes` is empty).
     */
    public final String path;

    private AeParseAepOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.path = builder.path;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions() {
        this.bytes = null;
        this.path = null;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions(List<Integer> bytes) {
        this.bytes = bytes;
        this.path = null;
    }

    /**
     * Creates options for `AeParseAepOptions` with positional values.
     */
    public AeParseAepOptions(List<Integer> bytes, String path) {
        this.bytes = bytes;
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
        private String path;

        /**
         * The `.aep` file bytes.
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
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
