package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ObjParseOptionsInput;
import java.util.List;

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
    public final ObjParseOptionsInput parseOptions;

    private ParseBytesOptions(Builder builder) {
        this.bytes = builder.bytes;
        this.parseOptions = builder.parseOptions;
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
        private ObjParseOptionsInput parseOptions;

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
        public Builder parseOptions(ObjParseOptionsInput value) {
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
