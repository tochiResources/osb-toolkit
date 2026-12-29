package libraries;

import java.util.List;

import moe.tochi.osbtk.api.LoopAPI;
import moe.tochi.osbtk.client.LoopDetectOptions;
import moe.tochi.osbtk.model.LoopDetectionOutput;
import moe.tochi.osbtk.model.LoopDetectResult;
import moe.tochi.osbtk.model.LoopSample;
import examples.Examples;

/** Loop library: detecting periodic signals in sampled values. */
public final class Loop {
    private Loop() {}

    public static void main(String[] args) throws Exception {
        List<LoopSample> samples =
                List.of(
                        new LoopSample().time(0.0).value(0.0),
                        new LoopSample().time(10.0).value(0.5),
                        new LoopSample().time(20.0).value(0.0),
                        new LoopSample().time(30.0).value(0.5),
                        new LoopSample().time(40.0).value(0.0));

        // Look for a repeating pattern in sampled values: the shortest period between min and max
        // that repeats within the tolerance, so the commands can become a loop.
        LoopDetectResult result =
                moe.tochi.osbtk.client.libraries.Loop.detect(
                        LoopDetectOptions.builder()
                                .samples(samples)
                                .minPeriod(10.0)
                                .maxPeriod(40.0)
                                .tolerance(0.01)
                                .build());

        LoopDetectionOutput detection = result.getDetection();

        System.out.println(
                Examples.map(
                        "detection",
                        detection == null
                                ? null
                                : Examples.map(
                                        "period", detection.getPeriod(),
                                        "error", detection.getError(),
                                        "phase", detection.getPhase())));
    }
}
