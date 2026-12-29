package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to apply a parameterless filter to an image.
 */
public final class ImageFilterOptions {
    /**
     * The output image path (its extension selects the format).
     */
    public final String output;
    /**
     * The input image path.
     */
    public final String path;

    private ImageFilterOptions(Builder builder) {
        this.output = builder.output;
        this.path = builder.path;
    }

    /**
     * Creates options for `ImageFilterOptions` with positional values.
     */
    public ImageFilterOptions(String path, String output) {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(output, "output");
        this.output = output;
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
     * Builder for {@link ImageFilterOptions}.
     */
    public static final class Builder {
        private String output;
        private String path;

        /**
         * The output image path (its extension selects the format).
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The input image path.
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
        public ImageFilterOptions build() {
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(path, "path");
            return new ImageFilterOptions(this);
        }
    }
}
