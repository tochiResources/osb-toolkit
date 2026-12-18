package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A request to create an 8-bit RGBA image color.
 */
public final class ImageColorCreateOptions {
    /**
     * The alpha channel.
     */
    public final Integer a;
    /**
     * The blue channel.
     */
    public final Integer b;
    /**
     * The green channel.
     */
    public final Integer g;
    /**
     * The red channel.
     */
    public final Integer r;

    private ImageColorCreateOptions(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.g = builder.g;
        this.r = builder.r;
    }

    /**
     * Creates options for `ImageColorCreateOptions` with positional values.
     */
    public ImageColorCreateOptions(Integer r, Integer g, Integer b, Integer a) {
        java.util.Objects.requireNonNull(r, "r");
        java.util.Objects.requireNonNull(g, "g");
        java.util.Objects.requireNonNull(b, "b");
        java.util.Objects.requireNonNull(a, "a");
        this.a = a;
        this.b = b;
        this.g = g;
        this.r = r;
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
     * Builder for {@link ImageColorCreateOptions}.
     */
    public static final class Builder {
        private Integer a;
        private Integer b;
        private Integer g;
        private Integer r;

        /**
         * The alpha channel.
         */
        public Builder a(Integer value) {
            this.a = value;
            return this;
        }

        /**
         * The blue channel.
         */
        public Builder b(Integer value) {
            this.b = value;
            return this;
        }

        /**
         * The green channel.
         */
        public Builder g(Integer value) {
            this.g = value;
            return this;
        }

        /**
         * The red channel.
         */
        public Builder r(Integer value) {
            this.r = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImageColorCreateOptions build() {
            java.util.Objects.requireNonNull(a, "a");
            java.util.Objects.requireNonNull(b, "b");
            java.util.Objects.requireNonNull(g, "g");
            java.util.Objects.requireNonNull(r, "r");
            return new ImageColorCreateOptions(this);
        }
    }
}
