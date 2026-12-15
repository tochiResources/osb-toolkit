// Loop library: detecting periodic signals in sampled values.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Loop
{
    public static void Main()
    {
        LoopDetectResult loop = tochiRes.osbTK.Client.Libraries.Loop.Detect(
            new LoopDetectOptions
            {
                Samples =
                [
                    new LoopSampleInput(0, 0),
                    new LoopSampleInput(10, 0.5),
                    new LoopSampleInput(20, 0),
                    new LoopSampleInput(30, 0.5),
                    new LoopSampleInput(40, 0),
                ],
                MinPeriod = 10,
                MaxPeriod = 40,
                Tolerance = 0.01,
            }
        );

        ExampleHelpers.Print(loop);
    }
}
