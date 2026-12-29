package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request parsing storyboard text into the storyboard model.
 */
public final class ParseStoryboardOptions {
    /**
     * Detect consistently repeating commands and turn them into loop groups
     * (default `true`; `false` keeps the authored command layout).
     */
    public final Boolean detectLoops;
    /**
     * The `.osb` or `.osu [Events]` text payload.
     */
    public final String text;

    private ParseStoryboardOptions(Builder builder) {
        this.detectLoops = builder.detectLoops;
        this.text = builder.text;
    }

    /**
     * Creates options for `ParseStoryboardOptions` with positional values.
     */
    public ParseStoryboardOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.detectLoops = null;
        this.text = text;
    }

    /**
     * Creates options for `ParseStoryboardOptions` with positional values.
     */
    public ParseStoryboardOptions(String text, Boolean detectLoops) {
        java.util.Objects.requireNonNull(text, "text");
        this.detectLoops = detectLoops;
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
     * Builder for {@link ParseStoryboardOptions}.
     */
    public static final class Builder {
        private Boolean detectLoops;
        private String text;

        /**
         * Detect consistently repeating commands and turn them into loop groups
         * (default `true`; `false` keeps the authored command layout).
         */
        public Builder detectLoops(Boolean value) {
            this.detectLoops = value;
            return this;
        }

        /**
         * The `.osb` or `.osu [Events]` text payload.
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
        public ParseStoryboardOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new ParseStoryboardOptions(this);
        }
    }
}
