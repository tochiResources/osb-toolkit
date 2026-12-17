package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * An audio-extraction request (media -> audio file).
 */
public final class ExtractAudioOptions {
    /**
     * The input media path.
     */
    public final String input;
    /**
     * The output audio path (its extension selects the format).
     */
    public final String output;

    private ExtractAudioOptions(Builder builder) {
        this.input = builder.input;
        this.output = builder.output;
    }

    /**
     * Creates options for `ExtractAudioOptions` with positional values.
     */
    public ExtractAudioOptions(String input, String output) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(output, "output");
        this.input = input;
        this.output = output;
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
     * Builder for {@link ExtractAudioOptions}.
     */
    public static final class Builder {
        private String input;
        private String output;

        /**
         * The input media path.
         */
        public Builder input(String value) {
            this.input = value;
            return this;
        }

        /**
         * The output audio path (its extension selects the format).
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ExtractAudioOptions build() {
            java.util.Objects.requireNonNull(input, "input");
            java.util.Objects.requireNonNull(output, "output");
            return new ExtractAudioOptions(this);
        }
    }
}
