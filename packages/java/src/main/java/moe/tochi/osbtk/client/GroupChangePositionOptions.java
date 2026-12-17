package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import java.util.List;
import java.util.Map;

/**
 * Move a group to another osu! layer (`ChangePosition`).
 */
public final class GroupChangePositionOptions {
    /**
     * The destination osu! layer.
     */
    public final OsbLayer osbLayer;

    private GroupChangePositionOptions(Builder builder) {
        this.osbLayer = builder.osbLayer;
    }

    /**
     * Creates options for `GroupChangePositionOptions` with positional values.
     */
    public GroupChangePositionOptions(OsbLayer osbLayer) {
        java.util.Objects.requireNonNull(osbLayer, "osbLayer");
        this.osbLayer = osbLayer;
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
     * Builder for {@link GroupChangePositionOptions}.
     */
    public static final class Builder {
        private OsbLayer osbLayer;

        /**
         * The destination osu! layer.
         */
        public Builder osbLayer(OsbLayer value) {
            this.osbLayer = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GroupChangePositionOptions build() {
            java.util.Objects.requireNonNull(osbLayer, "osbLayer");
            return new GroupChangePositionOptions(this);
        }
    }
}
