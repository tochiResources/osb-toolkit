package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * A request to create a text as a sprite group on a layer: one sprite per
 * unit inside a group positioned at `position`, so group commands move the
 * whole text and sprite commands move single units.
 */
public final class LayerTextCreateOptions {
    /**
     * Which point of the text block sits at `position`.
     */
    public final OsbOrigin anchor;
    /**
     * The unit image folder, relative to the mapset.
     */
    public final String directory;
    /**
     * The group position in storyboard pixels.
     */
    public final Vector2 position;
    /**
     * The style.
     */
    public final TextStyle style;
    /**
     * The text.
     */
    public final String text;
    /**
     * How the text is split into sprites.
     */
    public final TextUnit unit;

    private LayerTextCreateOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.directory = builder.directory;
        this.position = builder.position;
        this.style = builder.style;
        this.text = builder.text;
        this.unit = builder.unit;
    }

    /**
     * Creates options for `LayerTextCreateOptions` with positional values.
     */
    public LayerTextCreateOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.position = null;
        this.style = null;
        this.text = text;
        this.unit = null;
    }

    /**
     * Creates options for `LayerTextCreateOptions` with positional values.
     */
    public LayerTextCreateOptions(String text, Vector2 position) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.position = position;
        this.style = null;
        this.text = text;
        this.unit = null;
    }

    /**
     * Creates options for `LayerTextCreateOptions` with positional values.
     */
    public LayerTextCreateOptions(String text, Vector2 position, TextUnit unit) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.position = position;
        this.style = null;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `LayerTextCreateOptions` with positional values.
     */
    public LayerTextCreateOptions(String text, Vector2 position, TextUnit unit, TextStyle style) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.position = position;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `LayerTextCreateOptions` with positional values.
     */
    public LayerTextCreateOptions(String text, Vector2 position, TextUnit unit, TextStyle style, OsbOrigin anchor) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = anchor;
        this.directory = null;
        this.position = position;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `LayerTextCreateOptions` with positional values.
     */
    public LayerTextCreateOptions(String text, Vector2 position, TextUnit unit, TextStyle style, OsbOrigin anchor, String directory) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = anchor;
        this.directory = directory;
        this.position = position;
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
     * Builder for {@link LayerTextCreateOptions}.
     */
    public static final class Builder {
        private OsbOrigin anchor;
        private String directory;
        private Vector2 position;
        private TextStyle style;
        private String text;
        private TextUnit unit;

        /**
         * Which point of the text block sits at `position`.
         */
        public Builder anchor(OsbOrigin value) {
            this.anchor = value;
            return this;
        }

        /**
         * The unit image folder, relative to the mapset.
         */
        public Builder directory(String value) {
            this.directory = value;
            return this;
        }

        /**
         * The group position in storyboard pixels.
         */
        public Builder position(Vector2 value) {
            this.position = value;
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
         * How the text is split into sprites.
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
        public LayerTextCreateOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new LayerTextCreateOptions(this);
        }
    }
}
