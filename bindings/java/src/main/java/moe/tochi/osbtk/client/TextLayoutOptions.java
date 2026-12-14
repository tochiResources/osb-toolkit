package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.GlyphAtlasInput;
import moe.tochi.osbtk.model.TextOptionsInput;
import java.util.List;

/**
 * A text layout/plane request.
 */
public final class TextLayoutOptions {
    /**
     * The glyph atlas.
     */
    public final GlyphAtlasInput atlas;
    /**
     * The layout options.
     */
    public final TextOptionsInput layoutOptions;
    /**
     * The text.
     */
    public final String text;

    private TextLayoutOptions(Builder builder) {
        this.atlas = builder.atlas;
        this.layoutOptions = builder.layoutOptions;
        this.text = builder.text;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private GlyphAtlasInput atlas;
        private TextOptionsInput layoutOptions;
        private String text;

        public Builder atlas(GlyphAtlasInput value) {
            this.atlas = value;
            return this;
        }

        public Builder layoutOptions(TextOptionsInput value) {
            this.layoutOptions = value;
            return this;
        }

        public Builder text(String value) {
            this.text = value;
            return this;
        }

        public TextLayoutOptions build() {
            java.util.Objects.requireNonNull(atlas, "atlas");
            java.util.Objects.requireNonNull(text, "text");
            return new TextLayoutOptions(this);
        }
    }
}
