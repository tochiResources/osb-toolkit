package moe.tochi.osbtk.client;

import java.util.List;

/**
 * An `.osu` optimization request.
 */
public final class OptimizeOsuOptions {
    /**
     * The `.osu` beatmap text.
     */
    public final String text;

    private OptimizeOsuOptions(Builder builder) {
        this.text = builder.text;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String text;

        public Builder text(String value) {
            this.text = value;
            return this;
        }

        public OptimizeOsuOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new OptimizeOsuOptions(this);
        }
    }
}
