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
                runtime -> {
                    Layer foreground =
                            new Layer(
                                    runtime.layer(),
                                    runtime.sprite(),
                                    runtime.generator().layerHandle("Foreground"));

                    runtime.beginTransaction();
                    foreground.createSprite("sb/temporary.png", OsbOrigin.CENTRE);
                    boolean rolledBack = runtime.rollbackTransaction();

                    runtime.beginTransaction();
                    foreground.createSprite("sb/committed.png", OsbOrigin.CENTRE);
                    boolean committed = runtime.commitTransaction();

                    runtime.generator().beginTransaction();
                    boolean generatorRolledBack = runtime.generator().rollbackTransaction();
                    runtime.generator().beginTransaction();
                    boolean generatorCommitted = runtime.generator().commitTransaction();

                    System.out.println(
                            Examples.map(
                                    "rolledBack", rolledBack,
                                    "committed", committed,
                                    "generatorRolledBack", generatorRolledBack,
                                    "generatorCommitted", generatorCommitted));
        });
    }
}
