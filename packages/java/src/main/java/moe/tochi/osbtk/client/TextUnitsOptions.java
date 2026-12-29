package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import java.util.List;
import java.util.Map;

/**
 * A request to render each unit of a text into its own cached image.
 */
public final class TextUnitsOptions {
    /**
     * Reuse an existing image with the same content hash instead of re-rendering it.
     */
    public final Boolean cache;
    /**
     * Delete images in `directory` with `prefix` that this text no longer uses.
     */
    public final Boolean cleanup;
    /**
     * The output folder for the unit images.
     */
    public final String directory;
    /**
     * The file name prefix of the unit images.
     */
    public final String prefix;
    /**
     * The style.
     */
    public final TextStyle style;
    /**
     * The text.
     */
    public final String text;
    /**
     * How the text is split.
     */
    public final TextUnit unit;

    private TextUnitsOptions(Builder builder) {
        this.cache = builder.cache;
        this.cleanup = builder.cleanup;
        this.directory = builder.directory;
        this.prefix = builder.prefix;
        this.style = builder.style;
        this.text = builder.text;
        this.unit = builder.unit;
    }

    /**
     * Creates options for `TextUnitsOptions` with positional values.
     */
    public TextUnitsOptions(String text, String directory) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(directory, "directory");
        this.cache = null;
        this.cleanup = null;
        this.directory = directory;
        this.prefix = null;
        this.style = null;
        this.text = text;
        this.unit = null;
    }

    /**
     * Creates options for `TextUnitsOptions` with positional values.
     */
    public TextUnitsOptions(String text, String directory, TextUnit unit) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(directory, "directory");
        this.cache = null;
        this.cleanup = null;
        this.directory = directory;
        this.prefix = null;
        this.style = null;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `TextUnitsOptions` with positional values.
     */
    public TextUnitsOptions(String text, String directory, TextUnit unit, TextStyle style) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(directory, "directory");
        this.cache = null;
        this.cleanup = null;
        this.directory = directory;
        this.prefix = null;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `TextUnitsOptions` with positional values.
     */
    public TextUnitsOptions(String text, String directory, TextUnit unit, TextStyle style, Boolean cache) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(directory, "directory");
        this.cache = cache;
        this.cleanup = null;
        this.directory = directory;
        this.prefix = null;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `TextUnitsOptions` with positional values.
     */
    public TextUnitsOptions(String text, String directory, TextUnit unit, TextStyle style, Boolean cache, Boolean cleanup) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(directory, "directory");
        this.cache = cache;
        this.cleanup = cleanup;
        this.directory = directory;
        this.prefix = null;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `TextUnitsOptions` with positional values.
     */
    public TextUnitsOptions(String text, String directory, TextUnit unit, TextStyle style, Boolean cache, Boolean cleanup, String prefix) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(directory, "directory");
        this.cache = cache;
        this.cleanup = cleanup;
        this.directory = directory;
        this.prefix = prefix;
        this.style = style;
        this.text = text;
        this.unit = unit;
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
     * Builder for {@link TextUnitsOptions}.
     */
    public static final class Builder {
        private Boolean cache;
        private Boolean cleanup;
        private String directory;
        private String prefix;
        private TextStyle style;
        private String text;
        private TextUnit unit;

        /**
         * Reuse an existing image with the same content hash instead of re-rendering it.
         */
        public Builder cache(Boolean value) {
            this.cache = value;
            return this;
        }

        /**
         * Delete images in `directory` with `prefix` that this text no longer uses.
         */
        public Builder cleanup(Boolean value) {
            this.cleanup = value;
            return this;
        }

        /**
         * The output folder for the unit images.
         */
        public Builder directory(String value) {
            this.directory = value;
            return this;
        }

        /**
         * The file name prefix of the unit images.
         */
        public Builder prefix(String value) {
            this.prefix = value;
            return this;
        }

        /**
         * The style.
         */
        public Builder style(TextStyle value) {
            this.style = value;
            return this;
        }

        /**
         * The text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * How the text is split.
         */
        public Builder unit(TextUnit value) {
            this.unit = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TextUnitsOptions build() {
            java.util.Objects.requireNonNull(directory, "directory");
            java.util.Objects.requireNonNull(text, "text");
            return new TextUnitsOptions(this);
        }
    }
}
