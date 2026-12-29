package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Create a text on a 3D layer: a parent node at `position` holding one centred
 * sprite child per letter, word, sentence, line or paragraph, in reading order,
 * laid out on the node's XY plane.
 */
public final class Layer3dTextCreateOptions {
    /**
     * The point of the text placed at `position`.
     */
    public final OsbOrigin anchor;
    /**
     * The mapset-relative directory the unit images are written to.
     */
    public final String directory;
    /**
     * An optional node name.
     */
    public final String name;
    /**
     * Where the text's anchor is placed.
     */
    public final Vector3 position;
    /**
     * The text style.
     */
    public final TextStyle style;
    /**
     * The text to render.
     */
    public final String text;
    /**
     * Which units become separate sprites.
     */
    public final TextUnit unit;

    private Layer3dTextCreateOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.directory = builder.directory;
        this.name = builder.name;
        this.position = builder.position;
        this.style = builder.style;
        this.text = builder.text;
        this.unit = builder.unit;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.name = null;
        this.position = null;
        this.style = null;
        this.text = text;
        this.unit = null;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text, Vector3 position) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.name = null;
        this.position = position;
        this.style = null;
        this.text = text;
        this.unit = null;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text, Vector3 position, TextUnit unit) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.name = null;
        this.position = position;
        this.style = null;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text, Vector3 position, TextUnit unit, TextStyle style) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = null;
        this.directory = null;
        this.name = null;
        this.position = position;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text, Vector3 position, TextUnit unit, TextStyle style, OsbOrigin anchor) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = anchor;
        this.directory = null;
        this.name = null;
        this.position = position;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text, Vector3 position, TextUnit unit, TextStyle style, OsbOrigin anchor, String directory) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = anchor;
        this.directory = directory;
        this.name = null;
        this.position = position;
        this.style = style;
        this.text = text;
        this.unit = unit;
    }

    /**
     * Creates options for `Layer3dTextCreateOptions` with positional values.
     */
    public Layer3dTextCreateOptions(String text, Vector3 position, TextUnit unit, TextStyle style, OsbOrigin anchor, String directory, String name) {
        java.util.Objects.requireNonNull(text, "text");
        this.anchor = anchor;
        this.directory = directory;
        this.name = name;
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
     * Builder for {@link Layer3dTextCreateOptions}.
     */
    public static final class Builder {
        private OsbOrigin anchor;
        private String directory;
        private String name;
        private Vector3 position;
        private TextStyle style;
        private String text;
        private TextUnit unit;

        /**
         * The point of the text placed at `position`.
         */
        public Builder anchor(OsbOrigin value) {
            this.anchor = value;
            return this;
        }

        /**
         * The mapset-relative directory the unit images are written to.
         */
        public Builder directory(String value) {
            this.directory = value;
            return this;
        }

        /**
         * An optional node name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Where the text's anchor is placed.
         */
        public Builder position(Vector3 value) {
            this.position = value;
            return this;
        }

        /**
         * The text style.
         */
        public Builder style(TextStyle value) {
            this.style = value;
            return this;
        }

        /**
         * The text to render.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Which units become separate sprites.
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
        public Layer3dTextCreateOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new Layer3dTextCreateOptions(this);
        }
    }
}
