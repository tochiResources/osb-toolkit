package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AssetSource;
import java.util.List;
import java.util.Map;

/**
 * `Assets.manifest`.
 */
public final class AssetManifestOptions {
    /**
     * The project assets.
     */
    public final List<AssetSource> assets;
    /**
     * The storyboard folder inside the mapset (`sb/` by default).
     */
    public final String sbPrefix;

    private AssetManifestOptions(Builder builder) {
        this.assets = builder.assets;
        this.sbPrefix = builder.sbPrefix;
    }

    /**
     * Creates options for `AssetManifestOptions` with positional values.
     */
    public AssetManifestOptions(List<AssetSource> assets) {
        java.util.Objects.requireNonNull(assets, "assets");
        this.assets = assets;
        this.sbPrefix = null;
    }

    /**
     * Creates options for `AssetManifestOptions` with positional values.
     */
    public AssetManifestOptions(List<AssetSource> assets, String sbPrefix) {
        java.util.Objects.requireNonNull(assets, "assets");
        this.assets = assets;
        this.sbPrefix = sbPrefix;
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
     * Builder for {@link AssetManifestOptions}.
     */
    public static final class Builder {
        private List<AssetSource> assets;
        private String sbPrefix;

        /**
         * The project assets.
         */
        public Builder assets(List<AssetSource> value) {
            this.assets = value;
            return this;
        }

        /**
         * The storyboard folder inside the mapset (`sb/` by default).
         */
        public Builder sbPrefix(String value) {
            this.sbPrefix = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AssetManifestOptions build() {
            java.util.Objects.requireNonNull(assets, "assets");
            return new AssetManifestOptions(this);
        }
    }
}
