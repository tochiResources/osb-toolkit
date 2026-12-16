package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.DimensionKind;
import moe.tochi.osbtk.model.WorldSpace;
import java.util.List;

/**
 * Wire request for `World.create` / `Generator.createWorld` with its payload fields.
 */
public final class WorldCreateOptions {
    /**
     * Optionally create an initial empty scene of this dimension in the world.
     */
    public final DimensionKind kind;
    /**
     * An optional label for the world.
     */
    public final String name;
    /**
     * The world space configuration.
     */
    public final WorldSpace space;

    private WorldCreateOptions(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.space = builder.space;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions() {
        this.kind = null;
        this.name = null;
        this.space = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(DimensionKind kind) {
        this.kind = kind;
        this.name = null;
        this.space = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(DimensionKind kind, String name) {
        this.kind = kind;
        this.name = name;
        this.space = null;
    }

    /**
     * Creates options for `WorldCreateOptions` with positional values.
     */
    public WorldCreateOptions(DimensionKind kind, String name, WorldSpace space) {
        this.kind = kind;
        this.name = name;
        this.space = space;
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
     * Builder for {@link WorldCreateOptions}.
     */
    public static final class Builder {
        private DimensionKind kind;
        private String name;
        private WorldSpace space;

        /**
         * Optionally create an initial empty scene of this dimension in the world.
         */
        public Builder kind(DimensionKind value) {
            this.kind = value;
            return this;
        }

        /**
         * An optional label for the world.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The world space configuration.
         */
        public Builder space(WorldSpace value) {
            this.space = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public WorldCreateOptions build() {
            return new WorldCreateOptions(this);
        }
    }
}
