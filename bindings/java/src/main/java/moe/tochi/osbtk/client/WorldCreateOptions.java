package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.WorldSpaceInput;
import java.util.List;

/**
 * Wire request for `World.create` / `Generator.createWorld` with its payload fields.
 */
public final class WorldCreateOptions {
    /**
     * Optionally create an initial empty scene of this dimension in the world.
     */
    public final SceneKind kind;
    /**
     * An optional label for the world.
     */
    public final String name;
    /**
     * The world space configuration.
     */
    public final WorldSpaceInput space;

    private WorldCreateOptions(Builder builder) {
        this.kind = builder.kind;
        this.name = builder.name;
        this.space = builder.space;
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
        private SceneKind kind;
        private String name;
        private WorldSpaceInput space;

        /**
         * Optionally create an initial empty scene of this dimension in the world.
         */
        public Builder kind(SceneKind value) {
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
        public Builder space(WorldSpaceInput value) {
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
