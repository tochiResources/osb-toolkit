package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A request naming a beatmap difficulty.
 */
public final class BeatmapNameOptions {
    /**
     * The beatmap difficulty name (`version`).
     */
    public final String name;

    private BeatmapNameOptions(Builder builder) {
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

        public BeatmapNameOptions build() {
            java.util.Objects.requireNonNull(name, "name");
            return new BeatmapNameOptions(this);
        }
    }
}
