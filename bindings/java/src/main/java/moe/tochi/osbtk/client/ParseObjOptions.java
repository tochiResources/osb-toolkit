package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ObjParseOptionsInput;
import java.util.List;

/**
 * A text-based OBJ parsing request.
 */
public final class ParseObjOptions {
    /**
     * Parsing/material options.
     */
    public final ObjParseOptionsInput parseOptions;
    /**
     * The OBJ text.
     */
    public final String text;

    private ParseObjOptions(Builder builder) {
        this.parseOptions = builder.parseOptions;
        this.text = builder.text;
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
     * Builder for {@link ParseObjOptions}.
     */
    public static final class Builder {
        private ObjParseOptionsInput parseOptions;
        private String text;

        /**
         * Parsing/material options.
         */
        public Builder parseOptions(ObjParseOptionsInput value) {
            this.parseOptions = value;
            return this;
        }

        /**
         * The OBJ text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ParseObjOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new ParseObjOptions(this);
        }
    }
}
