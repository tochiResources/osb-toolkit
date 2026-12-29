package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Screen Key` Keying effect.
 */
public final class CreateScreenKeyOptions {
    /**
     * Clip Black [range 0..100].
     */
    public final Double clipBlack;
    /**
     * Clip White [range 0..100].
     */
    public final Double clipWhite;
    /**
     * Despill [range 0..100].
     */
    public final Double despill;
    /**
     * Edge Colour (0: Screen Subtract, 1: Source).
     */
    public final Long edgeColor;
    /**
     * Screen Balance [range 0..100].
     */
    public final Double screenBalance;
    /**
     * Screen Colour.
     */
    public final Color4 screenColor;
    /**
     * Screen Gain [range 0..200].
     */
    public final Double screenGain;
    /**
     * Screen Pre-blur [range 0..100].
     */
    public final Double screenPreblur;
    /**
     * Screen Shrink/Grow [range -50..50].
     */
    public final Double screenShrinkGrow;
    /**
     * Screen Softness [range 0..100].
     */
    public final Double screenSoftness;
    /**
     * View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).
     */
    public final Long view;

    private CreateScreenKeyOptions(Builder builder) {
        this.clipBlack = builder.clipBlack;
        this.clipWhite = builder.clipWhite;
        this.despill = builder.despill;
        this.edgeColor = builder.edgeColor;
        this.screenBalance = builder.screenBalance;
        this.screenColor = builder.screenColor;
        this.screenGain = builder.screenGain;
        this.screenPreblur = builder.screenPreblur;
        this.screenShrinkGrow = builder.screenShrinkGrow;
        this.screenSoftness = builder.screenSoftness;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions() {
        this.clipBlack = null;
        this.clipWhite = null;
        this.despill = null;
        this.edgeColor = null;
        this.screenBalance = null;
        this.screenColor = null;
        this.screenGain = null;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view) {
        this.clipBlack = null;
        this.clipWhite = null;
        this.despill = null;
        this.edgeColor = null;
        this.screenBalance = null;
        this.screenColor = null;
        this.screenGain = null;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor) {
        this.clipBlack = null;
        this.clipWhite = null;
        this.despill = null;
        this.edgeColor = null;
        this.screenBalance = null;
        this.screenColor = screenColor;
        this.screenGain = null;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain) {
        this.clipBlack = null;
        this.clipWhite = null;
        this.despill = null;
        this.edgeColor = null;
        this.screenBalance = null;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance) {
        this.clipBlack = null;
        this.clipWhite = null;
        this.despill = null;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill) {
        this.clipBlack = null;
        this.clipWhite = null;
        this.despill = despill;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack) {
        this.clipBlack = clipBlack;
        this.clipWhite = null;
        this.despill = despill;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack, Double clipWhite) {
        this.clipBlack = clipBlack;
        this.clipWhite = clipWhite;
        this.despill = despill;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = null;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack, Double clipWhite, Double screenPreblur) {
        this.clipBlack = clipBlack;
        this.clipWhite = clipWhite;
        this.despill = despill;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = screenPreblur;
        this.screenShrinkGrow = null;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack, Double clipWhite, Double screenPreblur, Double screenShrinkGrow) {
        this.clipBlack = clipBlack;
        this.clipWhite = clipWhite;
        this.despill = despill;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = screenPreblur;
        this.screenShrinkGrow = screenShrinkGrow;
        this.screenSoftness = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack, Double clipWhite, Double screenPreblur, Double screenShrinkGrow, Double screenSoftness) {
        this.clipBlack = clipBlack;
        this.clipWhite = clipWhite;
        this.despill = despill;
        this.edgeColor = null;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = screenPreblur;
        this.screenShrinkGrow = screenShrinkGrow;
        this.screenSoftness = screenSoftness;
        this.view = view;
    }

    /**
     * Creates options for `CreateScreenKeyOptions` with positional values.
     */
    public CreateScreenKeyOptions(Long view, Color4 screenColor, Double screenGain, Double screenBalance, Double despill, Double clipBlack, Double clipWhite, Double screenPreblur, Double screenShrinkGrow, Double screenSoftness, Long edgeColor) {
        this.clipBlack = clipBlack;
        this.clipWhite = clipWhite;
        this.despill = despill;
        this.edgeColor = edgeColor;
        this.screenBalance = screenBalance;
        this.screenColor = screenColor;
        this.screenGain = screenGain;
        this.screenPreblur = screenPreblur;
        this.screenShrinkGrow = screenShrinkGrow;
        this.screenSoftness = screenSoftness;
        this.view = view;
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
     * Builder for {@link CreateScreenKeyOptions}.
     */
    public static final class Builder {
        private Double clipBlack;
        private Double clipWhite;
        private Double despill;
        private Long edgeColor;
        private Double screenBalance;
        private Color4 screenColor;
        private Double screenGain;
        private Double screenPreblur;
        private Double screenShrinkGrow;
        private Double screenSoftness;
        private Long view;

        /**
         * Clip Black [range 0..100].
         */
        public Builder clipBlack(Double value) {
            this.clipBlack = value;
            return this;
        }

        /**
         * Clip White [range 0..100].
         */
        public Builder clipWhite(Double value) {
            this.clipWhite = value;
            return this;
        }

        /**
         * Despill [range 0..100].
         */
        public Builder despill(Double value) {
            this.despill = value;
            return this;
        }

        /**
         * Edge Colour (0: Screen Subtract, 1: Source).
         */
        public Builder edgeColor(Long value) {
            this.edgeColor = value;
            return this;
        }

        /**
         * Screen Balance [range 0..100].
         */
        public Builder screenBalance(Double value) {
            this.screenBalance = value;
            return this;
        }

        /**
         * Screen Colour.
         */
        public Builder screenColor(Color4 value) {
            this.screenColor = value;
            return this;
        }

        /**
         * Screen Gain [range 0..200].
         */
        public Builder screenGain(Double value) {
            this.screenGain = value;
            return this;
        }

        /**
         * Screen Pre-blur [range 0..100].
         */
        public Builder screenPreblur(Double value) {
            this.screenPreblur = value;
            return this;
        }

        /**
         * Screen Shrink/Grow [range -50..50].
         */
        public Builder screenShrinkGrow(Double value) {
            this.screenShrinkGrow = value;
            return this;
        }

        /**
         * Screen Softness [range 0..100].
         */
        public Builder screenSoftness(Double value) {
            this.screenSoftness = value;
            return this;
        }

        /**
         * View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateScreenKeyOptions build() {
            return new CreateScreenKeyOptions(this);
        }
    }
}
