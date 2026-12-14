package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SceneKind;
import java.util.List;

/**
 * A `Generator.createScene` request: the scene dimension.
 */
public final class SceneCreateOptions {
    /**
     * The dimension of the empty scene.
     */
    public final SceneKind kind;

    private SceneCreateOptions(Builder builder) {
        this.kind = builder.kind;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private SceneKind kind;

        public Builder kind(SceneKind value) {
            this.kind = value;
            return this;
        }

        public SceneCreateOptions build() {
            java.util.Objects.requireNonNull(kind, "kind");
            return new SceneCreateOptions(this);
        }
    }
}
