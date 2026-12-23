package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.IoPickerFilter;
import java.util.List;
import java.util.Map;

/**
 * A request for a native file, folder or save picker dialog.
 */
public final class IoPickerOptions {
    /**
     * File-type filters (ignored by folder pickers); macOS uses its native
     * panel default and does not apply extension filters.
     */
    public final List<IoPickerFilter> filters;
    /**
     * The directory shown initially when it exists.
     */
    public final String initialDirectory;
    /**
     * Suggested file name shown by save pickers (ignored by open pickers).
     */
    public final String suggestedName;
    /**
     * The dialog title (the host default when omitted).
     */
    public final String title;

    private IoPickerOptions(Builder builder) {
        this.filters = builder.filters;
        this.initialDirectory = builder.initialDirectory;
        this.suggestedName = builder.suggestedName;
        this.title = builder.title;
    }

    /**
     * Creates options for `IoPickerOptions` with positional values.
     */
    public IoPickerOptions() {
        this.filters = null;
        this.initialDirectory = null;
        this.suggestedName = null;
        this.title = null;
    }

    /**
     * Creates options for `IoPickerOptions` with positional values.
     */
    public IoPickerOptions(List<IoPickerFilter> filters) {
        this.filters = filters;
        this.initialDirectory = null;
        this.suggestedName = null;
        this.title = null;
    }

    /**
     * Creates options for `IoPickerOptions` with positional values.
     */
    public IoPickerOptions(List<IoPickerFilter> filters, String initialDirectory) {
        this.filters = filters;
        this.initialDirectory = initialDirectory;
        this.suggestedName = null;
        this.title = null;
    }

    /**
     * Creates options for `IoPickerOptions` with positional values.
     */
    public IoPickerOptions(List<IoPickerFilter> filters, String initialDirectory, String suggestedName) {
        this.filters = filters;
        this.initialDirectory = initialDirectory;
        this.suggestedName = suggestedName;
        this.title = null;
    }

    /**
     * Creates options for `IoPickerOptions` with positional values.
     */
    public IoPickerOptions(List<IoPickerFilter> filters, String initialDirectory, String suggestedName, String title) {
        this.filters = filters;
        this.initialDirectory = initialDirectory;
        this.suggestedName = suggestedName;
        this.title = title;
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
     * Builder for {@link IoPickerOptions}.
     */
    public static final class Builder {
        private List<IoPickerFilter> filters;
        private String initialDirectory;
        private String suggestedName;
        private String title;

        /**
         * File-type filters (ignored by folder pickers); macOS uses its native
         * panel default and does not apply extension filters.
         */
        public Builder filters(List<IoPickerFilter> value) {
            this.filters = value;
            return this;
        }

        /**
         * The directory shown initially when it exists.
         */
        public Builder initialDirectory(String value) {
            this.initialDirectory = value;
            return this;
        }

        /**
         * Suggested file name shown by save pickers (ignored by open pickers).
         */
        public Builder suggestedName(String value) {
            this.suggestedName = value;
            return this;
        }

        /**
         * The dialog title (the host default when omitted).
         */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public IoPickerOptions build() {
            return new IoPickerOptions(this);
        }
    }
}
