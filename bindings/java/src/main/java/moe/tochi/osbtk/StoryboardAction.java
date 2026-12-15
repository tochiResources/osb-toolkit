package moe.tochi.osbtk;

/** A callback that authors against a live runtime before it is closed. */
@FunctionalInterface
public interface StoryboardAction {
    /** Authors the storyboard using the live runtime. */
    void accept(Runtime runtime) throws Exception;
}
