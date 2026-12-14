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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Integer> bytes;
        private ObjParseOptionsInput parseOptions;

        public Builder bytes(List<Integer> value) {
            this.bytes = value;
            return this;
        }

        public Builder parseOptions(ObjParseOptionsInput value) {
            this.parseOptions = value;
            return this;
        }

        public ParseBytesOptions build() {
            java.util.Objects.requireNonNull(bytes, "bytes");
            return new ParseBytesOptions(this);
        }
    }
}
