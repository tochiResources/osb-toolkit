package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Cryptomatte` 3D Channel effect.
 */
public final class CreateCryptomatteOptions {
    /**
     * Display (0: Colors, 1: Matte, 2: Preview).
     */
    public final Long display;
    /**
     * Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
     */
    public final Long layer;
    /**
     * Layer Name.
     */
    public final String layerName;
    /**
     * Matte Only.
     */
    public final Boolean matteOnly;
    /**
     * Selection.
     */
    public final String selection;

    private CreateCryptomatteOptions(Builder builder) {
        this.display = builder.display;
        this.layer = builder.layer;
        this.layerName = builder.layerName;
        this.matteOnly = builder.matteOnly;
        this.selection = builder.selection;
    }

    /**
     * Creates options for `CreateCryptomatteOptions` with positional values.
     */
    public CreateCryptomatteOptions() {
        this.display = null;
        this.layer = null;
        this.layerName = null;
        this.matteOnly = null;
        this.selection = null;
    }

    /**
     * Creates options for `CreateCryptomatteOptions` with positional values.
     */
    public CreateCryptomatteOptions(Long layer) {
        this.display = null;
        this.layer = layer;
        this.layerName = null;
        this.matteOnly = null;
        this.selection = null;
    }

    /**
     * Creates options for `CreateCryptomatteOptions` with positional values.
     */
    public CreateCryptomatteOptions(Long layer, String selection) {
        this.display = null;
        this.layer = layer;
        this.layerName = null;
        this.matteOnly = null;
        this.selection = selection;
    }

    /**
     * Creates options for `CreateCryptomatteOptions` with positional values.
     */
    public CreateCryptomatteOptions(Long layer, String selection, Long display) {
        this.display = display;
        this.layer = layer;
        this.layerName = null;
        this.matteOnly = null;
        this.selection = selection;
    }

    /**
     * Creates options for `CreateCryptomatteOptions` with positional values.
     */
    public CreateCryptomatteOptions(Long layer, String selection, Long display, Boolean matteOnly) {
        this.display = display;
        this.layer = layer;
        this.layerName = null;
        this.matteOnly = matteOnly;
        this.selection = selection;
    }

    /**
     * Creates options for `CreateCryptomatteOptions` with positional values.
     */
    public CreateCryptomatteOptions(Long layer, String selection, Long display, Boolean matteOnly, String layerName) {
        this.display = display;
        this.layer = layer;
        this.layerName = layerName;
        this.matteOnly = matteOnly;
        this.selection = selection;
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
     * Builder for {@link CreateCryptomatteOptions}.
     */
    public static final class Builder {
        private Long display;
        private Long layer;
        private String layerName;
        private Boolean matteOnly;
        private String selection;

        /**
         * Display (0: Colors, 1: Matte, 2: Preview).
         */
        public Builder display(Long value) {
            this.display = value;
            return this;
        }

        /**
         * Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
         */
        public Builder layer(Long value) {
            this.layer = value;
            return this;
        }

        /**
         * Layer Name.
         */
        public Builder layerName(String value) {
            this.layerName = value;
            return this;
        }

        /**
         * Matte Only.
         */
        public Builder matteOnly(Boolean value) {
            this.matteOnly = value;
            return this;
        }

        /**
         * Selection.
         */
        public Builder selection(String value) {
            this.selection = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCryptomatteOptions build() {
            return new CreateCryptomatteOptions(this);
        }
    }
}
