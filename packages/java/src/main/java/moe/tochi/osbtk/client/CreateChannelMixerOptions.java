package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Channel Mixer` Color Correction effect.
 */
public final class CreateChannelMixerOptions {
    /**
     * Blue-Blue [range -200..200].
     */
    public final Double bb;
    /**
     * Blue-Const [range -200..200].
     */
    public final Double bc;
    /**
     * Blue-Green [range -200..200].
     */
    public final Double bg;
    /**
     * Blue-Red [range -200..200].
     */
    public final Double br;
    /**
     * Green-Blue [range -200..200].
     */
    public final Double gb;
    /**
     * Green-Const [range -200..200].
     */
    public final Double gc;
    /**
     * Green-Green [range -200..200].
     */
    public final Double gg;
    /**
     * Green-Red [range -200..200].
     */
    public final Double gr;
    /**
     * Monochrome.
     */
    public final Boolean monochrome;
    /**
     * Red-Blue [range -200..200].
     */
    public final Double rb;
    /**
     * Red-Const [range -200..200].
     */
    public final Double rc;
    /**
     * Red-Green [range -200..200].
     */
    public final Double rg;
    /**
     * Red-Red [range -200..200].
     */
    public final Double rr;

    private CreateChannelMixerOptions(Builder builder) {
        this.bb = builder.bb;
        this.bc = builder.bc;
        this.bg = builder.bg;
        this.br = builder.br;
        this.gb = builder.gb;
        this.gc = builder.gc;
        this.gg = builder.gg;
        this.gr = builder.gr;
        this.monochrome = builder.monochrome;
        this.rb = builder.rb;
        this.rc = builder.rc;
        this.rg = builder.rg;
        this.rr = builder.rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions() {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = null;
        this.gr = null;
        this.monochrome = null;
        this.rb = null;
        this.rc = null;
        this.rg = null;
        this.rr = null;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = null;
        this.gr = null;
        this.monochrome = null;
        this.rb = null;
        this.rc = null;
        this.rg = null;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = null;
        this.gr = null;
        this.monochrome = null;
        this.rb = null;
        this.rc = null;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = null;
        this.gr = null;
        this.monochrome = null;
        this.rb = rb;
        this.rc = null;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = null;
        this.gr = null;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = null;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = null;
        this.gc = null;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = gb;
        this.gc = null;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = null;
        this.gb = gb;
        this.gc = gc;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc, Double br) {
        this.bb = null;
        this.bc = null;
        this.bg = null;
        this.br = br;
        this.gb = gb;
        this.gc = gc;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc, Double br, Double bg) {
        this.bb = null;
        this.bc = null;
        this.bg = bg;
        this.br = br;
        this.gb = gb;
        this.gc = gc;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc, Double br, Double bg, Double bb) {
        this.bb = bb;
        this.bc = null;
        this.bg = bg;
        this.br = br;
        this.gb = gb;
        this.gc = gc;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc, Double br, Double bg, Double bb, Double bc) {
        this.bb = bb;
        this.bc = bc;
        this.bg = bg;
        this.br = br;
        this.gb = gb;
        this.gc = gc;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = null;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
    }

    /**
     * Creates options for `CreateChannelMixerOptions` with positional values.
     */
    public CreateChannelMixerOptions(Double rr, Double rg, Double rb, Double rc, Double gr, Double gg, Double gb, Double gc, Double br, Double bg, Double bb, Double bc, Boolean monochrome) {
        this.bb = bb;
        this.bc = bc;
        this.bg = bg;
        this.br = br;
        this.gb = gb;
        this.gc = gc;
        this.gg = gg;
        this.gr = gr;
        this.monochrome = monochrome;
        this.rb = rb;
        this.rc = rc;
        this.rg = rg;
        this.rr = rr;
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
     * Builder for {@link CreateChannelMixerOptions}.
     */
    public static final class Builder {
        private Double bb;
        private Double bc;
        private Double bg;
        private Double br;
        private Double gb;
        private Double gc;
        private Double gg;
        private Double gr;
        private Boolean monochrome;
        private Double rb;
        private Double rc;
        private Double rg;
        private Double rr;

        /**
         * Blue-Blue [range -200..200].
         */
        public Builder bb(Double value) {
            this.bb = value;
            return this;
        }

        /**
         * Blue-Const [range -200..200].
         */
        public Builder bc(Double value) {
            this.bc = value;
            return this;
        }

        /**
         * Blue-Green [range -200..200].
         */
        public Builder bg(Double value) {
            this.bg = value;
            return this;
        }

        /**
         * Blue-Red [range -200..200].
         */
        public Builder br(Double value) {
            this.br = value;
            return this;
        }

        /**
         * Green-Blue [range -200..200].
         */
        public Builder gb(Double value) {
            this.gb = value;
            return this;
        }

        /**
         * Green-Const [range -200..200].
         */
        public Builder gc(Double value) {
            this.gc = value;
            return this;
        }

        /**
         * Green-Green [range -200..200].
         */
        public Builder gg(Double value) {
            this.gg = value;
            return this;
        }

        /**
         * Green-Red [range -200..200].
         */
        public Builder gr(Double value) {
            this.gr = value;
            return this;
        }

        /**
         * Monochrome.
         */
        public Builder monochrome(Boolean value) {
            this.monochrome = value;
            return this;
        }

        /**
         * Red-Blue [range -200..200].
         */
        public Builder rb(Double value) {
            this.rb = value;
            return this;
        }

        /**
         * Red-Const [range -200..200].
         */
        public Builder rc(Double value) {
            this.rc = value;
            return this;
        }

        /**
         * Red-Green [range -200..200].
         */
        public Builder rg(Double value) {
            this.rg = value;
            return this;
        }

        /**
         * Red-Red [range -200..200].
         */
        public Builder rr(Double value) {
            this.rr = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateChannelMixerOptions build() {
            return new CreateChannelMixerOptions(this);
        }
    }
}
