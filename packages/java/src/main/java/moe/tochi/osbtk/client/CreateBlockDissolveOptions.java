package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Block Dissolve` Transition effect.
 */
public final class CreateBlockDissolveOptions {
    /**
     * Block Height [range 1..4000].
     */
    public final Double blockHeight;
    /**
     * Block Width [range 1..4000].
     */
    public final Double blockWidth;
    /**
     * Transition Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Feather [range 0..400].
     */
    public final Double feather;
    /**
     * Soft Edges (Best Quality).
     */
    public final Boolean softEdges;

    private CreateBlockDissolveOptions(Builder builder) {
        this.blockHeight = builder.blockHeight;
        this.blockWidth = builder.blockWidth;
        this.completion = builder.completion;
        this.feather = builder.feather;
        this.softEdges = builder.softEdges;
    }

    /**
     * Creates options for `CreateBlockDissolveOptions` with positional values.
     */
    public CreateBlockDissolveOptions() {
        this.blockHeight = null;
        this.blockWidth = null;
        this.completion = null;
        this.feather = null;
        this.softEdges = null;
    }

    /**
     * Creates options for `CreateBlockDissolveOptions` with positional values.
     */
    public CreateBlockDissolveOptions(Double completion) {
        this.blockHeight = null;
        this.blockWidth = null;
        this.completion = completion;
        this.feather = null;
        this.softEdges = null;
    }

    /**
     * Creates options for `CreateBlockDissolveOptions` with positional values.
     */
    public CreateBlockDissolveOptions(Double completion, Double blockWidth) {
        this.blockHeight = null;
        this.blockWidth = blockWidth;
        this.completion = completion;
        this.feather = null;
        this.softEdges = null;
    }

    /**
     * Creates options for `CreateBlockDissolveOptions` with positional values.
     */
    public CreateBlockDissolveOptions(Double completion, Double blockWidth, Double blockHeight) {
        this.blockHeight = blockHeight;
        this.blockWidth = blockWidth;
        this.completion = completion;
        this.feather = null;
        this.softEdges = null;
    }

    /**
     * Creates options for `CreateBlockDissolveOptions` with positional values.
     */
    public CreateBlockDissolveOptions(Double completion, Double blockWidth, Double blockHeight, Double feather) {
        this.blockHeight = blockHeight;
        this.blockWidth = blockWidth;
        this.completion = completion;
        this.feather = feather;
        this.softEdges = null;
    }

    /**
     * Creates options for `CreateBlockDissolveOptions` with positional values.
     */
    public CreateBlockDissolveOptions(Double completion, Double blockWidth, Double blockHeight, Double feather, Boolean softEdges) {
        this.blockHeight = blockHeight;
        this.blockWidth = blockWidth;
        this.completion = completion;
        this.feather = feather;
        this.softEdges = softEdges;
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
     * Builder for {@link CreateBlockDissolveOptions}.
     */
    public static final class Builder {
        private Double blockHeight;
        private Double blockWidth;
        private Double completion;
        private Double feather;
        private Boolean softEdges;

        /**
         * Block Height [range 1..4000].
         */
        public Builder blockHeight(Double value) {
            this.blockHeight = value;
            return this;
        }

        /**
         * Block Width [range 1..4000].
         */
        public Builder blockWidth(Double value) {
            this.blockWidth = value;
            return this;
        }

        /**
         * Transition Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Feather [range 0..400].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Soft Edges (Best Quality).
         */
        public Builder softEdges(Boolean value) {
            this.softEdges = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBlockDissolveOptions build() {
            return new CreateBlockDissolveOptions(this);
        }
    }
}
