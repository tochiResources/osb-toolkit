// Loop library: detecting periodic signals in sampled values.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Loop
{
    public static void Main()
    {
        // Look for a repeating pattern in sampled values: the shortest period between min and max
        // that repeats within the tolerance, so the commands can become a loop.
        LoopDetectResult loop = tochiRes.osbTK.Client.Libraries.Loop.Detect(
            new LoopDetectOptions
            {
                Samples =
                [
                    new LoopSample(0, 0),
                    new LoopSample(10, 0.5),
                    new LoopSample(20, 0),
                    new LoopSample(30, 0.5),
                    new LoopSample(40, 0),
                ],

                MinPeriod = 10,
                MaxPeriod = 40,
                Tolerance = 0.01,
            }
        );

        ExampleHelpers.Print(loop);
    }
}
