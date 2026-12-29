package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Dropdown Menu Control` Expression Controls effect.
 */
public final class CreateDropdownMenuControlOptions {
    /**
     * Menu (0: Item 1, 1: Item 2, 2: Item 3).
     */
    public final Long menu;

    private CreateDropdownMenuControlOptions(Builder builder) {
        this.menu = builder.menu;
    }

    /**
     * Creates options for `CreateDropdownMenuControlOptions` with positional values.
     */
    public CreateDropdownMenuControlOptions() {
        this.menu = null;
    }

    /**
     * Creates options for `CreateDropdownMenuControlOptions` with positional values.
     */
    public CreateDropdownMenuControlOptions(Long menu) {
        this.menu = menu;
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
     * Builder for {@link CreateDropdownMenuControlOptions}.
     */
    public static final class Builder {
        private Long menu;

        /**
         * Menu (0: Item 1, 1: Item 2, 2: Item 3).
         */
        public Builder menu(Long value) {
            this.menu = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateDropdownMenuControlOptions build() {
            return new CreateDropdownMenuControlOptions(this);
        }
    }
}
