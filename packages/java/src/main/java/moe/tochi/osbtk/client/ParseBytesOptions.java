package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ObjParseOptions;
import java.util.List;
import java.util.Map;

/**
 * A binary STL/GLB parsing request.
 */
public final class ParseBytesOptions {
    /**
     * The file bytes.
     */
    public final List<Integer> bytes;
    /**
     * Parsing/material options.
     */
    public final ObjParseOptions parseOptions;

    private ParseBytesOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.parseOptions = builder.parseOptions;
    }

    /**
     * Creates options for `ParseBytesOptions` with positional values.
     */
    public ParseBytesOptions(List<Integer> bytes) {
        java.util.Objects.requireNonNull(bytes, "bytes");
        this.bytes = bytes;
        this.parseOptions = null;
    }

    /**
     * Creates options for `ParseBytesOptions` with positional values.
     */
    public ParseBytesOptions(List<Integer> bytes, ObjParseOptions parseOptions) {
        java.util.Objects.requireNonNull(bytes, "bytes");
        this.bytes = bytes;
        this.parseOptions = parseOptions;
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
     * Builder for {@link ParseBytesOptions}.
     */
    public static final class Builder {
        private List<Integer> bytes;
        private ObjParseOptions parseOptions;

        /**
         * The file bytes.
         */
        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        /**
         * Parsing/material options.
         */
        public Builder parseOptions(ObjParseOptions value) {
            this.parseOptions = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ParseBytesOptions build() {
            java.util.Objects.requireNonNull(bytes, "bytes");
            return new ParseBytesOptions(this);
        }
    }
}
