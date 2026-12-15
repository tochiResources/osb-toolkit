package runtime;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.model.OsbOrigin;
import shared.Examples;

/** Runtime and generator transaction rollback/commit behavior. */
public final class Transactions {
    private Transactions() {}

    public static void main(String[] args) throws Exception {
        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder().width(640.0).height(480.0).build(),
                sb -> {
                    Layer foreground =
                            new Layer(
                                    sb.layerApi(),
                                    sb.sprite(),
                                    sb.generator().getLayer("Foreground"));

                    sb.beginTransaction();
                    foreground.createSprite("sb/temporary.png", OsbOrigin.CENTRE);
                    boolean rolledBack = sb.rollbackTransaction();

                    sb.beginTransaction();
                    foreground.createSprite("sb/committed.png", OsbOrigin.CENTRE);
                    boolean committed = sb.commitTransaction();

                    sb.generator().beginTransaction();
                    boolean generatorRolledBack = sb.generator().rollbackTransaction();
                    sb.generator().beginTransaction();
                    boolean generatorCommitted = sb.generator().commitTransaction();

                    System.out.println(
                            Examples.map(
                                    "rolledBack", rolledBack,
                                    "committed", committed,
                                    "generatorRolledBack", generatorRolledBack,
                                    "generatorCommitted", generatorCommitted));
        });
    }
}
