package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Build a translation matrix.
 */
public final class Matrix4TranslationOptions {
    /**
     * The translation vector.
     */
    public final Vector3 translation;

    private Matrix4TranslationOptions(Builder builder) {
        this.translation = builder.translation;
    }

    /**
     * Creates options for `Matrix4TranslationOptions` with positional values.
     */
    public Matrix4TranslationOptions(Vector3 translation) {
        java.util.Objects.requireNonNull(translation, "translation");
        this.translation = translation;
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
     * Builder for {@link Matrix4TranslationOptions}.
     */
    public static final class Builder {
        private Vector3 translation;

        /**
         * The translation vector.
         */
        public Builder translation(Vector3 value) {
            this.translation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Matrix4TranslationOptions build() {
            java.util.Objects.requireNonNull(translation, "translation");
            return new Matrix4TranslationOptions(this);
        }
    }
}
