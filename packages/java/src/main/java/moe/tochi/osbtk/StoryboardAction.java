package moe.tochi.osbtk;

import moe.tochi.osbtk.client.runtime.Generator;

/** A callback that authors against a live generator before it is closed. */
@FunctionalInterface
public interface StoryboardAction {
    /** Authors the storyboard using the live generator. */
    void accept(Generator sb) throws Exception;
}
