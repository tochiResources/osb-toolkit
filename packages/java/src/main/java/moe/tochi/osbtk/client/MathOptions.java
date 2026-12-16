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

    /**
     * Creates options for `MathOptions` with positional values.
     */
    public MathOptions(String name) {
        java.util.Objects.requireNonNull(name, "name");
        this.args = null;
        this.name = name;
    }

    /**
     * Creates options for `MathOptions` with positional values.
     */
    public MathOptions(String name, List<Object> args) {
        java.util.Objects.requireNonNull(name, "name");
        this.args = args;
        this.name = name;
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
     * Builder for {@link MathOptions}.
     */
    public static final class Builder {
        private List<Object> args;
        private String name;

        /**
         * The positional arguments (numbers, vectors, matrices, quaternions, ...).
         */
        public Builder args(List<Object> value) {
            this.args = value;
            return this;
        }

        /**
         * The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MathOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new MathOptions(this);
        }
    }
}
