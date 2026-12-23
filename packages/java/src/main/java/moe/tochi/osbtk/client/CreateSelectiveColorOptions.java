package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Selective Color` Color Correction effect.
 */
public final class CreateSelectiveColorOptions {
    /**
     * Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).
     */
    public final Long colors;
    /**
     * Blacks Black [range -100..100].
     */
    public final Double detailsBlacksBlacksBlack;
    /**
     * Blacks Cyan [range -100..100].
     */
    public final Double detailsBlacksBlacksCyan;
    /**
     * Blacks Magenta [range -100..100].
     */
    public final Double detailsBlacksBlacksMagenta;
    /**
     * Blacks Yellow [range -100..100].
     */
    public final Double detailsBlacksBlacksYellow;
    /**
     * Blues Black [range -100..100].
     */
    public final Double detailsBluesBluesBlack;
    /**
     * Blues Cyan [range -100..100].
     */
    public final Double detailsBluesBluesCyan;
    /**
     * Blues Magenta [range -100..100].
     */
    public final Double detailsBluesBluesMagenta;
    /**
     * Blues Yellow [range -100..100].
     */
    public final Double detailsBluesBluesYellow;
    /**
     * Cyans Black [range -100..100].
     */
    public final Double detailsCyansCyansBlack;
    /**
     * Cyans Cyan [range -100..100].
     */
    public final Double detailsCyansCyansCyan;
    /**
     * Cyans Magenta [range -100..100].
     */
    public final Double detailsCyansCyansMagenta;
    /**
     * Cyans Yellow [range -100..100].
     */
    public final Double detailsCyansCyansYellow;
    /**
     * Greens Black [range -100..100].
     */
    public final Double detailsGreensGreensBlack;
    /**
     * Greens Cyan [range -100..100].
     */
    public final Double detailsGreensGreensCyan;
    /**
     * Greens Magenta [range -100..100].
     */
    public final Double detailsGreensGreensMagenta;
    /**
     * Greens Yellow [range -100..100].
     */
    public final Double detailsGreensGreensYellow;
    /**
     * Magentas Black [range -100..100].
     */
    public final Double detailsMagentasMagentasBlack;
    /**
     * Magentas Cyan [range -100..100].
     */
    public final Double detailsMagentasMagentasCyan;
    /**
     * Magentas Magenta [range -100..100].
     */
    public final Double detailsMagentasMagentasMagenta;
    /**
     * Magentas Yellow [range -100..100].
     */
    public final Double detailsMagentasMagentasYellow;
    /**
     * Neutrals Black [range -100..100].
     */
    public final Double detailsNeutralsNeutralsBlack;
    /**
     * Neutrals Cyan [range -100..100].
     */
    public final Double detailsNeutralsNeutralsCyan;
    /**
     * Neutrals Magenta [range -100..100].
     */
    public final Double detailsNeutralsNeutralsMagenta;
    /**
     * Neutrals Yellow [range -100..100].
     */
    public final Double detailsNeutralsNeutralsYellow;
    /**
     * Reds Black [range -100..100].
     */
    public final Double detailsRedsRedsBlack;
    /**
     * Reds Cyan [range -100..100].
     */
    public final Double detailsRedsRedsCyan;
    /**
     * Reds Magenta [range -100..100].
     */
    public final Double detailsRedsRedsMagenta;
    /**
     * Reds Yellow [range -100..100].
     */
    public final Double detailsRedsRedsYellow;
    /**
     * Whites Black [range -100..100].
     */
    public final Double detailsWhitesWhitesBlack;
    /**
     * Whites Cyan [range -100..100].
     */
    public final Double detailsWhitesWhitesCyan;
    /**
     * Whites Magenta [range -100..100].
     */
    public final Double detailsWhitesWhitesMagenta;
    /**
     * Whites Yellow [range -100..100].
     */
    public final Double detailsWhitesWhitesYellow;
    /**
     * Yellows Black [range -100..100].
     */
    public final Double detailsYellowsYellowsBlack;
    /**
     * Yellows Cyan [range -100..100].
     */
    public final Double detailsYellowsYellowsCyan;
    /**
     * Yellows Magenta [range -100..100].
     */
    public final Double detailsYellowsYellowsMagenta;
    /**
     * Yellows Yellow [range -100..100].
     */
    public final Double detailsYellowsYellowsYellow;
    /**
     * Method (0: Relative, 1: Absolute).
     */
    public final Long method;

    private CreateSelectiveColorOptions(Builder builder) {
        this.colors = builder.colors;
        this.detailsBlacksBlacksBlack = builder.detailsBlacksBlacksBlack;
        this.detailsBlacksBlacksCyan = builder.detailsBlacksBlacksCyan;
        this.detailsBlacksBlacksMagenta = builder.detailsBlacksBlacksMagenta;
        this.detailsBlacksBlacksYellow = builder.detailsBlacksBlacksYellow;
        this.detailsBluesBluesBlack = builder.detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = builder.detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = builder.detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = builder.detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = builder.detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = builder.detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = builder.detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = builder.detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = builder.detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = builder.detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = builder.detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = builder.detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = builder.detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = builder.detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = builder.detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = builder.detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = builder.detailsNeutralsNeutralsBlack;
        this.detailsNeutralsNeutralsCyan = builder.detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = builder.detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = builder.detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = builder.detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = builder.detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = builder.detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = builder.detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = builder.detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = builder.detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = builder.detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = builder.detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = builder.detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = builder.detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = builder.detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = builder.detailsYellowsYellowsYellow;
        this.method = builder.method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions() {
        this.colors = null;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = null;
        this.detailsRedsRedsCyan = null;
        this.detailsRedsRedsMagenta = null;
        this.detailsRedsRedsYellow = null;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = null;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method) {
        this.colors = null;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = null;
        this.detailsRedsRedsCyan = null;
        this.detailsRedsRedsMagenta = null;
        this.detailsRedsRedsYellow = null;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = null;
        this.detailsRedsRedsCyan = null;
        this.detailsRedsRedsMagenta = null;
        this.detailsRedsRedsYellow = null;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = null;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = null;
        this.detailsRedsRedsYellow = null;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = null;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = null;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = null;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = null;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = null;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = null;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = null;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = null;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = null;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = null;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = null;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = null;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = null;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = null;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = null;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = null;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = null;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = null;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = null;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = null;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = null;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = null;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = null;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = null;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = null;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = null;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = null;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = null;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = null;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = null;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = null;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow, Double detailsNeutralsNeutralsBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = null;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = detailsNeutralsNeutralsBlack;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow, Double detailsNeutralsNeutralsBlack, Double detailsBlacksBlacksCyan) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = detailsBlacksBlacksCyan;
        this.detailsBlacksBlacksMagenta = null;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = detailsNeutralsNeutralsBlack;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow, Double detailsNeutralsNeutralsBlack, Double detailsBlacksBlacksCyan, Double detailsBlacksBlacksMagenta) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = detailsBlacksBlacksCyan;
        this.detailsBlacksBlacksMagenta = detailsBlacksBlacksMagenta;
        this.detailsBlacksBlacksYellow = null;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = detailsNeutralsNeutralsBlack;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow, Double detailsNeutralsNeutralsBlack, Double detailsBlacksBlacksCyan, Double detailsBlacksBlacksMagenta, Double detailsBlacksBlacksYellow) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = null;
        this.detailsBlacksBlacksCyan = detailsBlacksBlacksCyan;
        this.detailsBlacksBlacksMagenta = detailsBlacksBlacksMagenta;
        this.detailsBlacksBlacksYellow = detailsBlacksBlacksYellow;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = detailsNeutralsNeutralsBlack;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
    }

    /**
     * Creates options for `CreateSelectiveColorOptions` with positional values.
     */
    public CreateSelectiveColorOptions(Long method, Long colors, Double detailsRedsRedsCyan, Double detailsRedsRedsMagenta, Double detailsRedsRedsYellow, Double detailsRedsRedsBlack, Double detailsYellowsYellowsCyan, Double detailsYellowsYellowsMagenta, Double detailsYellowsYellowsYellow, Double detailsYellowsYellowsBlack, Double detailsGreensGreensCyan, Double detailsGreensGreensMagenta, Double detailsGreensGreensYellow, Double detailsGreensGreensBlack, Double detailsCyansCyansCyan, Double detailsCyansCyansMagenta, Double detailsCyansCyansYellow, Double detailsCyansCyansBlack, Double detailsBluesBluesCyan, Double detailsBluesBluesMagenta, Double detailsBluesBluesYellow, Double detailsBluesBluesBlack, Double detailsMagentasMagentasCyan, Double detailsMagentasMagentasMagenta, Double detailsMagentasMagentasYellow, Double detailsMagentasMagentasBlack, Double detailsWhitesWhitesCyan, Double detailsWhitesWhitesMagenta, Double detailsWhitesWhitesYellow, Double detailsWhitesWhitesBlack, Double detailsNeutralsNeutralsCyan, Double detailsNeutralsNeutralsMagenta, Double detailsNeutralsNeutralsYellow, Double detailsNeutralsNeutralsBlack, Double detailsBlacksBlacksCyan, Double detailsBlacksBlacksMagenta, Double detailsBlacksBlacksYellow, Double detailsBlacksBlacksBlack) {
        this.colors = colors;
        this.detailsBlacksBlacksBlack = detailsBlacksBlacksBlack;
        this.detailsBlacksBlacksCyan = detailsBlacksBlacksCyan;
        this.detailsBlacksBlacksMagenta = detailsBlacksBlacksMagenta;
        this.detailsBlacksBlacksYellow = detailsBlacksBlacksYellow;
        this.detailsBluesBluesBlack = detailsBluesBluesBlack;
        this.detailsBluesBluesCyan = detailsBluesBluesCyan;
        this.detailsBluesBluesMagenta = detailsBluesBluesMagenta;
        this.detailsBluesBluesYellow = detailsBluesBluesYellow;
        this.detailsCyansCyansBlack = detailsCyansCyansBlack;
        this.detailsCyansCyansCyan = detailsCyansCyansCyan;
        this.detailsCyansCyansMagenta = detailsCyansCyansMagenta;
        this.detailsCyansCyansYellow = detailsCyansCyansYellow;
        this.detailsGreensGreensBlack = detailsGreensGreensBlack;
        this.detailsGreensGreensCyan = detailsGreensGreensCyan;
        this.detailsGreensGreensMagenta = detailsGreensGreensMagenta;
        this.detailsGreensGreensYellow = detailsGreensGreensYellow;
        this.detailsMagentasMagentasBlack = detailsMagentasMagentasBlack;
        this.detailsMagentasMagentasCyan = detailsMagentasMagentasCyan;
        this.detailsMagentasMagentasMagenta = detailsMagentasMagentasMagenta;
        this.detailsMagentasMagentasYellow = detailsMagentasMagentasYellow;
        this.detailsNeutralsNeutralsBlack = detailsNeutralsNeutralsBlack;
        this.detailsNeutralsNeutralsCyan = detailsNeutralsNeutralsCyan;
        this.detailsNeutralsNeutralsMagenta = detailsNeutralsNeutralsMagenta;
        this.detailsNeutralsNeutralsYellow = detailsNeutralsNeutralsYellow;
        this.detailsRedsRedsBlack = detailsRedsRedsBlack;
        this.detailsRedsRedsCyan = detailsRedsRedsCyan;
        this.detailsRedsRedsMagenta = detailsRedsRedsMagenta;
        this.detailsRedsRedsYellow = detailsRedsRedsYellow;
        this.detailsWhitesWhitesBlack = detailsWhitesWhitesBlack;
        this.detailsWhitesWhitesCyan = detailsWhitesWhitesCyan;
        this.detailsWhitesWhitesMagenta = detailsWhitesWhitesMagenta;
        this.detailsWhitesWhitesYellow = detailsWhitesWhitesYellow;
        this.detailsYellowsYellowsBlack = detailsYellowsYellowsBlack;
        this.detailsYellowsYellowsCyan = detailsYellowsYellowsCyan;
        this.detailsYellowsYellowsMagenta = detailsYellowsYellowsMagenta;
        this.detailsYellowsYellowsYellow = detailsYellowsYellowsYellow;
        this.method = method;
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
     * Builder for {@link CreateSelectiveColorOptions}.
     */
    public static final class Builder {
        private Long colors;
        private Double detailsBlacksBlacksBlack;
        private Double detailsBlacksBlacksCyan;
        private Double detailsBlacksBlacksMagenta;
        private Double detailsBlacksBlacksYellow;
        private Double detailsBluesBluesBlack;
        private Double detailsBluesBluesCyan;
        private Double detailsBluesBluesMagenta;
        private Double detailsBluesBluesYellow;
        private Double detailsCyansCyansBlack;
        private Double detailsCyansCyansCyan;
        private Double detailsCyansCyansMagenta;
        private Double detailsCyansCyansYellow;
        private Double detailsGreensGreensBlack;
        private Double detailsGreensGreensCyan;
        private Double detailsGreensGreensMagenta;
        private Double detailsGreensGreensYellow;
        private Double detailsMagentasMagentasBlack;
        private Double detailsMagentasMagentasCyan;
        private Double detailsMagentasMagentasMagenta;
        private Double detailsMagentasMagentasYellow;
        private Double detailsNeutralsNeutralsBlack;
        private Double detailsNeutralsNeutralsCyan;
        private Double detailsNeutralsNeutralsMagenta;
        private Double detailsNeutralsNeutralsYellow;
        private Double detailsRedsRedsBlack;
        private Double detailsRedsRedsCyan;
        private Double detailsRedsRedsMagenta;
        private Double detailsRedsRedsYellow;
        private Double detailsWhitesWhitesBlack;
        private Double detailsWhitesWhitesCyan;
        private Double detailsWhitesWhitesMagenta;
        private Double detailsWhitesWhitesYellow;
        private Double detailsYellowsYellowsBlack;
        private Double detailsYellowsYellowsCyan;
        private Double detailsYellowsYellowsMagenta;
        private Double detailsYellowsYellowsYellow;
        private Long method;

        /**
         * Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).
         */
        public Builder colors(Long value) {
            this.colors = value;
            return this;
        }

        /**
         * Blacks Black [range -100..100].
         */
        public Builder detailsBlacksBlacksBlack(Double value) {
            this.detailsBlacksBlacksBlack = value;
            return this;
        }

        /**
         * Blacks Cyan [range -100..100].
         */
        public Builder detailsBlacksBlacksCyan(Double value) {
            this.detailsBlacksBlacksCyan = value;
            return this;
        }

        /**
         * Blacks Magenta [range -100..100].
         */
        public Builder detailsBlacksBlacksMagenta(Double value) {
            this.detailsBlacksBlacksMagenta = value;
            return this;
        }

        /**
         * Blacks Yellow [range -100..100].
         */
        public Builder detailsBlacksBlacksYellow(Double value) {
            this.detailsBlacksBlacksYellow = value;
            return this;
        }

        /**
         * Blues Black [range -100..100].
         */
        public Builder detailsBluesBluesBlack(Double value) {
            this.detailsBluesBluesBlack = value;
            return this;
        }

        /**
         * Blues Cyan [range -100..100].
         */
        public Builder detailsBluesBluesCyan(Double value) {
            this.detailsBluesBluesCyan = value;
            return this;
        }

        /**
         * Blues Magenta [range -100..100].
         */
        public Builder detailsBluesBluesMagenta(Double value) {
            this.detailsBluesBluesMagenta = value;
            return this;
        }

        /**
         * Blues Yellow [range -100..100].
         */
        public Builder detailsBluesBluesYellow(Double value) {
            this.detailsBluesBluesYellow = value;
            return this;
        }

        /**
         * Cyans Black [range -100..100].
         */
        public Builder detailsCyansCyansBlack(Double value) {
            this.detailsCyansCyansBlack = value;
            return this;
        }

        /**
         * Cyans Cyan [range -100..100].
         */
        public Builder detailsCyansCyansCyan(Double value) {
            this.detailsCyansCyansCyan = value;
            return this;
        }

        /**
         * Cyans Magenta [range -100..100].
         */
        public Builder detailsCyansCyansMagenta(Double value) {
            this.detailsCyansCyansMagenta = value;
            return this;
        }

        /**
         * Cyans Yellow [range -100..100].
         */
        public Builder detailsCyansCyansYellow(Double value) {
            this.detailsCyansCyansYellow = value;
            return this;
        }

        /**
         * Greens Black [range -100..100].
         */
        public Builder detailsGreensGreensBlack(Double value) {
            this.detailsGreensGreensBlack = value;
            return this;
        }

        /**
         * Greens Cyan [range -100..100].
         */
        public Builder detailsGreensGreensCyan(Double value) {
            this.detailsGreensGreensCyan = value;
            return this;
        }

        /**
         * Greens Magenta [range -100..100].
         */
        public Builder detailsGreensGreensMagenta(Double value) {
            this.detailsGreensGreensMagenta = value;
            return this;
        }

        /**
         * Greens Yellow [range -100..100].
         */
        public Builder detailsGreensGreensYellow(Double value) {
            this.detailsGreensGreensYellow = value;
            return this;
        }

        /**
         * Magentas Black [range -100..100].
         */
        public Builder detailsMagentasMagentasBlack(Double value) {
            this.detailsMagentasMagentasBlack = value;
            return this;
        }

        /**
         * Magentas Cyan [range -100..100].
         */
        public Builder detailsMagentasMagentasCyan(Double value) {
            this.detailsMagentasMagentasCyan = value;
            return this;
        }

        /**
         * Magentas Magenta [range -100..100].
         */
        public Builder detailsMagentasMagentasMagenta(Double value) {
            this.detailsMagentasMagentasMagenta = value;
            return this;
        }

        /**
         * Magentas Yellow [range -100..100].
         */
        public Builder detailsMagentasMagentasYellow(Double value) {
            this.detailsMagentasMagentasYellow = value;
            return this;
        }

        /**
         * Neutrals Black [range -100..100].
         */
        public Builder detailsNeutralsNeutralsBlack(Double value) {
            this.detailsNeutralsNeutralsBlack = value;
            return this;
        }

        /**
         * Neutrals Cyan [range -100..100].
         */
        public Builder detailsNeutralsNeutralsCyan(Double value) {
            this.detailsNeutralsNeutralsCyan = value;
            return this;
        }

        /**
         * Neutrals Magenta [range -100..100].
         */
        public Builder detailsNeutralsNeutralsMagenta(Double value) {
            this.detailsNeutralsNeutralsMagenta = value;
            return this;
        }

        /**
         * Neutrals Yellow [range -100..100].
         */
        public Builder detailsNeutralsNeutralsYellow(Double value) {
            this.detailsNeutralsNeutralsYellow = value;
            return this;
        }

        /**
         * Reds Black [range -100..100].
         */
        public Builder detailsRedsRedsBlack(Double value) {
            this.detailsRedsRedsBlack = value;
            return this;
        }

        /**
         * Reds Cyan [range -100..100].
         */
        public Builder detailsRedsRedsCyan(Double value) {
            this.detailsRedsRedsCyan = value;
            return this;
        }

        /**
         * Reds Magenta [range -100..100].
         */
        public Builder detailsRedsRedsMagenta(Double value) {
            this.detailsRedsRedsMagenta = value;
            return this;
        }

        /**
         * Reds Yellow [range -100..100].
         */
        public Builder detailsRedsRedsYellow(Double value) {
            this.detailsRedsRedsYellow = value;
            return this;
        }

        /**
         * Whites Black [range -100..100].
         */
        public Builder detailsWhitesWhitesBlack(Double value) {
            this.detailsWhitesWhitesBlack = value;
            return this;
        }

        /**
         * Whites Cyan [range -100..100].
         */
        public Builder detailsWhitesWhitesCyan(Double value) {
            this.detailsWhitesWhitesCyan = value;
            return this;
        }

        /**
         * Whites Magenta [range -100..100].
         */
        public Builder detailsWhitesWhitesMagenta(Double value) {
            this.detailsWhitesWhitesMagenta = value;
            return this;
        }

        /**
         * Whites Yellow [range -100..100].
         */
        public Builder detailsWhitesWhitesYellow(Double value) {
            this.detailsWhitesWhitesYellow = value;
            return this;
        }

        /**
         * Yellows Black [range -100..100].
         */
        public Builder detailsYellowsYellowsBlack(Double value) {
            this.detailsYellowsYellowsBlack = value;
            return this;
        }

        /**
         * Yellows Cyan [range -100..100].
         */
        public Builder detailsYellowsYellowsCyan(Double value) {
            this.detailsYellowsYellowsCyan = value;
            return this;
        }

        /**
         * Yellows Magenta [range -100..100].
         */
        public Builder detailsYellowsYellowsMagenta(Double value) {
            this.detailsYellowsYellowsMagenta = value;
            return this;
        }

        /**
         * Yellows Yellow [range -100..100].
         */
        public Builder detailsYellowsYellowsYellow(Double value) {
            this.detailsYellowsYellowsYellow = value;
            return this;
        }

        /**
         * Method (0: Relative, 1: Absolute).
         */
        public Builder method(Long value) {
            this.method = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSelectiveColorOptions build() {
            return new CreateSelectiveColorOptions(this);
        }
    }
}
