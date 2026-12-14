package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A `Mesh3d.create` request.
 */
public final class Mesh3dCreateOptions {
    /**
     * A label for debugging.
     */
    public final String name;

    private Mesh3dCreateOptions(Builder builder) {
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String name;

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Mesh3dCreateOptions build() {
            return new Mesh3dCreateOptions(this);
        }
    }
}
