package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ObjParseOptions;
import java.util.List;
import java.util.Map;

/**
 * A text-based OBJ parsing request.
 */
public final class ParseObjOptions {
    /**
     * Parsing/material options.
     */
    public final ObjParseOptions parseOptions;
    /**
     * The OBJ text.
     */
    public final String text;

    private ParseObjOptions(Builder builder) {
        this.parseOptions = builder.parseOptions;
        this.text = builder.text;
    }

    /**
     * Creates options for `ParseObjOptions` with positional values.
     */
    public ParseObjOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.parseOptions = null;
        this.text = text;
    }

    /**
     * Creates options for `ParseObjOptions` with positional values.
     */
    public ParseObjOptions(String text, ObjParseOptions parseOptions) {
        java.util.Objects.requireNonNull(text, "text");
        this.parseOptions = parseOptions;
        this.text = text;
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
        private ObjParseOptions parseOptions;
        private String text;

        /**
         * Parsing/material options.
         */
        public Builder parseOptions(ObjParseOptions value) {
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
