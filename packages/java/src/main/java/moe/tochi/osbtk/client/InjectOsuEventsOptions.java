package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
 */
public final class InjectOsuEventsOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettings exportSettings;
    /**
     * Only the objects on these osu! layers (difficulty-specific layers); every
     * layer when empty.
     */
    public final List<OsbLayer> layers;
    /**
     * The `.osu` file text.
     */
    public final String osu;
    /**
     * The storyboard whose events are written.
     */
    public final Storyboard storyboard;

    private InjectOsuEventsOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
        this.layers = builder.layers;
        this.osu = builder.osu;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `InjectOsuEventsOptions` with positional values.
     */
    public InjectOsuEventsOptions(String osu, Storyboard storyboard) {
        java.util.Objects.requireNonNull(osu, "osu");
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.exportSettings = null;
        this.layers = null;
        this.osu = osu;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `InjectOsuEventsOptions` with positional values.
     */
    public InjectOsuEventsOptions(String osu, Storyboard storyboard, List<OsbLayer> layers) {
        java.util.Objects.requireNonNull(osu, "osu");
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.exportSettings = null;
        this.layers = layers;
        this.osu = osu;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `InjectOsuEventsOptions` with positional values.
     */
    public InjectOsuEventsOptions(String osu, Storyboard storyboard, List<OsbLayer> layers, ExportSettings exportSettings) {
        java.util.Objects.requireNonNull(osu, "osu");
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.exportSettings = exportSettings;
        this.layers = layers;
        this.osu = osu;
        this.storyboard = storyboard;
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
     * Builder for {@link InjectOsuEventsOptions}.
     */
    public static final class Builder {
        private ExportSettings exportSettings;
        private List<OsbLayer> layers;
        private String osu;
        private Storyboard storyboard;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettings value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * Only the objects on these osu! layers (difficulty-specific layers); every
         * layer when empty.
         */
        public Builder layers(List<OsbLayer> value) {
            this.layers = value;
            return this;
        }

        /**
         * The `.osu` file text.
         */
        public Builder osu(String value) {
            this.osu = value;
            return this;
        }

        /**
         * The storyboard whose events are written.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public InjectOsuEventsOptions build() {
            java.util.Objects.requireNonNull(osu, "osu");
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new InjectOsuEventsOptions(this);
        }
    }
}
