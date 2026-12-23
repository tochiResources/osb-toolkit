package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Corner Pin` Distort effect.
 */
public final class CreateCornerPinOptions {
    /**
     * Lower Left.
     */
    public final Vector2 ll;
    /**
     * Lower Right.
     */
    public final Vector2 lr;
    /**
     * Upper Left.
     */
    public final Vector2 ul;
    /**
     * Upper Right.
     */
    public final Vector2 ur;

    private CreateCornerPinOptions(Builder builder) {
        this.ll = builder.ll;
        this.lr = builder.lr;
        this.ul = builder.ul;
        this.ur = builder.ur;
    }

    /**
     * Creates options for `CreateCornerPinOptions` with positional values.
     */
    public CreateCornerPinOptions() {
        this.ll = null;
        this.lr = null;
        this.ul = null;
        this.ur = null;
    }

    /**
     * Creates options for `CreateCornerPinOptions` with positional values.
     */
    public CreateCornerPinOptions(Vector2 ul) {
        this.ll = null;
        this.lr = null;
        this.ul = ul;
        this.ur = null;
    }

    /**
     * Creates options for `CreateCornerPinOptions` with positional values.
     */
    public CreateCornerPinOptions(Vector2 ul, Vector2 ur) {
        this.ll = null;
        this.lr = null;
        this.ul = ul;
        this.ur = ur;
    }

    /**
     * Creates options for `CreateCornerPinOptions` with positional values.
     */
    public CreateCornerPinOptions(Vector2 ul, Vector2 ur, Vector2 ll) {
        this.ll = ll;
        this.lr = null;
        this.ul = ul;
        this.ur = ur;
    }

    /**
     * Creates options for `CreateCornerPinOptions` with positional values.
     */
    public CreateCornerPinOptions(Vector2 ul, Vector2 ur, Vector2 ll, Vector2 lr) {
        this.ll = ll;
        this.lr = lr;
        this.ul = ul;
        this.ur = ur;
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
     * Builder for {@link CreateCornerPinOptions}.
     */
    public static final class Builder {
        private Vector2 ll;
        private Vector2 lr;
        private Vector2 ul;
        private Vector2 ur;

        /**
         * Lower Left.
         */
        public Builder ll(Vector2 value) {
            this.ll = value;
            return this;
        }

        /**
         * Lower Right.
         */
        public Builder lr(Vector2 value) {
            this.lr = value;
            return this;
        }

        /**
         * Upper Left.
         */
        public Builder ul(Vector2 value) {
            this.ul = value;
            return this;
        }

        /**
         * Upper Right.
         */
        public Builder ur(Vector2 value) {
            this.ur = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCornerPinOptions build() {
            return new CreateCornerPinOptions(this);
        }
    }
}
