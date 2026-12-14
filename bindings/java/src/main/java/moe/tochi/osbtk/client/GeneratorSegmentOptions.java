package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.LayerHandle;
import java.util.List;

/**
 * A `Generator.createSegment` request.
 */
public final class GeneratorSegmentOptions {
    /**
     * The parent layer handle.
     */
    public final LayerHandle parent;

    private GeneratorSegmentOptions(Builder builder) {
        this.parent = builder.parent;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private LayerHandle parent;

        public Builder parent(LayerHandle value) {
            this.parent = value;
            return this;
        }

        public GeneratorSegmentOptions build() {
            java.util.Objects.requireNonNull(parent, "parent");
            return new GeneratorSegmentOptions(this);
        }
    }
}
