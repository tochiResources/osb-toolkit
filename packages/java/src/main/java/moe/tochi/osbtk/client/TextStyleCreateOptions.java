package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.TextAlign;
import moe.tochi.osbtk.model.TextDirection;
import moe.tochi.osbtk.model.TextFont;
import java.util.List;
import java.util.Map;

/**
 * A request to create a text style with defaults filled in.
 */
public final class TextStyleCreateOptions {
    /**
     * How lines align inside the block.
     */
    public final TextAlign align;
    /**
     * The fill color.
     */
    public final Color4 color;
    /**
     * The reading direction.
     */
    public final TextDirection direction;
    /**
     * Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image.
     */
    public final ImageOptions effects;
    /**
     * The font.
     */
    public final TextFont font;
    /**
     * Extra space between characters in pixels (tracking).
     */
    public final Double letterSpacing;
    /**
     * The line height as a multiple of the font's natural line height.
     */
    public final Double lineHeight;
    /**
     * Wrap horizontal lines longer than this many pixels at word boundaries.
     */
    public final Double maxWidth;
    /**
     * Transparent pixels around each rendered image, leaving room for effects.
     */
    public final Integer padding;
    /**
     * The font size in pixels (the em height).
     */
    public final Double size;
    /**
     * Extra space added to whitespace characters in pixels.
     */
    public final Double wordSpacing;

    private TextStyleCreateOptions(Builder builder) {
        this.align = builder.align;
        this.color = builder.color;
        this.direction = builder.direction;
        this.effects = builder.effects;
        this.font = builder.font;
        this.letterSpacing = builder.letterSpacing;
        this.lineHeight = builder.lineHeight;
        this.maxWidth = builder.maxWidth;
        this.padding = builder.padding;
        this.size = builder.size;
        this.wordSpacing = builder.wordSpacing;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions() {
        this.align = null;
        this.color = null;
        this.direction = null;
        this.effects = null;
        this.font = null;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = null;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size) {
        this.align = null;
        this.color = null;
        this.direction = null;
        this.effects = null;
        this.font = null;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color) {
        this.align = null;
        this.color = color;
        this.direction = null;
        this.effects = null;
        this.font = null;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font) {
        this.align = null;
        this.color = color;
        this.direction = null;
        this.effects = null;
        this.font = font;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align) {
        this.align = align;
        this.color = color;
        this.direction = null;
        this.effects = null;
        this.font = font;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = null;
        this.font = font;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction, ImageOptions effects) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = effects;
        this.font = font;
        this.letterSpacing = null;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction, ImageOptions effects, Double letterSpacing) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = effects;
        this.font = font;
        this.letterSpacing = letterSpacing;
        this.lineHeight = null;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction, ImageOptions effects, Double letterSpacing, Double lineHeight) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = effects;
        this.font = font;
        this.letterSpacing = letterSpacing;
        this.lineHeight = lineHeight;
        this.maxWidth = null;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction, ImageOptions effects, Double letterSpacing, Double lineHeight, Double maxWidth) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = effects;
        this.font = font;
        this.letterSpacing = letterSpacing;
        this.lineHeight = lineHeight;
        this.maxWidth = maxWidth;
        this.padding = null;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction, ImageOptions effects, Double letterSpacing, Double lineHeight, Double maxWidth, Integer padding) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = effects;
        this.font = font;
        this.letterSpacing = letterSpacing;
        this.lineHeight = lineHeight;
        this.maxWidth = maxWidth;
        this.padding = padding;
        this.size = size;
        this.wordSpacing = null;
    }

    /**
     * Creates options for `TextStyleCreateOptions` with positional values.
     */
    public TextStyleCreateOptions(Double size, Color4 color, TextFont font, TextAlign align, TextDirection direction, ImageOptions effects, Double letterSpacing, Double lineHeight, Double maxWidth, Integer padding, Double wordSpacing) {
        this.align = align;
        this.color = color;
        this.direction = direction;
        this.effects = effects;
        this.font = font;
        this.letterSpacing = letterSpacing;
        this.lineHeight = lineHeight;
        this.maxWidth = maxWidth;
        this.padding = padding;
        this.size = size;
        this.wordSpacing = wordSpacing;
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
     * Builder for {@link TextStyleCreateOptions}.
     */
    public static final class Builder {
        private TextAlign align;
        private Color4 color;
        private TextDirection direction;
        private ImageOptions effects;
        private TextFont font;
        private Double letterSpacing;
        private Double lineHeight;
        private Double maxWidth;
        private Integer padding;
        private Double size;
        private Double wordSpacing;

        /**
         * How lines align inside the block.
         */
        public Builder align(TextAlign value) {
            this.align = value;
            return this;
        }

        /**
         * The fill color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The reading direction.
         */
        public Builder direction(TextDirection value) {
            this.direction = value;
            return this;
        }

        /**
         * Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image.
         */
        public Builder effects(ImageOptions value) {
            this.effects = value;
            return this;
        }

        /**
         * The font.
         */
        public Builder font(TextFont value) {
            this.font = value;
            return this;
        }

        /**
         * Extra space between characters in pixels (tracking).
         */
        public Builder letterSpacing(Double value) {
            this.letterSpacing = value;
            return this;
        }

        /**
         * The line height as a multiple of the font's natural line height.
         */
        public Builder lineHeight(Double value) {
            this.lineHeight = value;
            return this;
        }

        /**
         * Wrap horizontal lines longer than this many pixels at word boundaries.
         */
        public Builder maxWidth(Double value) {
            this.maxWidth = value;
            return this;
        }

        /**
         * Transparent pixels around each rendered image, leaving room for effects.
         */
        public Builder padding(Integer value) {
            this.padding = value;
            return this;
        }

        /**
         * The font size in pixels (the em height).
         */
        public Builder size(Double value) {
            this.size = value;
            return this;
        }

        /**
         * Extra space added to whitespace characters in pixels.
         */
        public Builder wordSpacing(Double value) {
            this.wordSpacing = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public TextStyleCreateOptions build() {
            return new TextStyleCreateOptions(this);
        }
    }
}
