package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A stateless math operation: a function name plus its positional arguments.
 */
public final class MathOptions {
    /**
     * The positional arguments (numbers, vectors, matrices, quaternions, ...).
     */
    public final List<Object> args;
    /**
     * The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     */
    public final String name;

    private MathOptions(Builder builder) {
        this.args = builder.args;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private List<Object> args;
        private String name;

        public Builder args(List<Object> value) {
            this.args = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public MathOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new MathOptions(this);
        }
    }
}
