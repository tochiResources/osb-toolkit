package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Build a translation matrix.
 */
public final class MathMatrixTranslationOptions {
    /**
     * The translation vector.
     */
    public final Vector3 translation;

    private MathMatrixTranslationOptions(Builder builder) {
        this.translation = builder.translation;
    }

    /**
     * Creates options for `MathMatrixTranslationOptions` with positional values.
     */
    public MathMatrixTranslationOptions(Vector3 translation) {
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
     * Builder for {@link MathMatrixTranslationOptions}.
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
        public MathMatrixTranslationOptions build() {
            java.util.Objects.requireNonNull(translation, "translation");
            return new MathMatrixTranslationOptions(this);
        }
    }
}
