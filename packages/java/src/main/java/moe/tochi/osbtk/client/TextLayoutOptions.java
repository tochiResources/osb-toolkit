package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.GlyphAtlas;
import moe.tochi.osbtk.model.TextOptions;
import java.util.List;
import java.util.Map;

/**
 * A text layout/plane request.
 */
public final class TextLayoutOptions {
    /**
     * The glyph atlas.
     */
    public final GlyphAtlas atlas;
    /**
     * The layout options.
     */
    public final TextOptions layoutOptions;
    /**
     * The text.
     */
    public final String text;

    private TextLayoutOptions(Builder builder) {
        this.atlas = builder.atlas;
        this.layoutOptions = builder.layoutOptions;
        this.text = builder.text;
    }

    /**
     * Creates options for `TextLayoutOptions` with positional values.
     */
    public TextLayoutOptions(GlyphAtlas atlas, String text) {
        java.util.Objects.requireNonNull(atlas, "atlas");
        java.util.Objects.requireNonNull(text, "text");
        this.atlas = atlas;
        this.layoutOptions = null;
        this.text = text;
    }

    /**
     * Creates options for `TextLayoutOptions` with positional values.
     */
    public TextLayoutOptions(GlyphAtlas atlas, String text, TextOptions layoutOptions) {
        java.util.Objects.requireNonNull(atlas, "atlas");
        java.util.Objects.requireNonNull(text, "text");
        this.atlas = atlas;
        this.layoutOptions = layoutOptions;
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
     * Builder for {@link TextLayoutOptions}.
     */
    public static final class Builder {
        private GlyphAtlas atlas;
        private TextOptions layoutOptions;
        private String text;

        /**
         * The glyph atlas.
         */
        public Builder atlas(GlyphAtlas value) {
            this.atlas = value;
            return this;
        }

        /**
         * The layout options.
         */
        public Builder layoutOptions(TextOptions value) {
            this.layoutOptions = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public TextLayoutOptions build() {
            java.util.Objects.requireNonNull(atlas, "atlas");
            java.util.Objects.requireNonNull(text, "text");
            return new TextLayoutOptions(this);
        }
    }
}
