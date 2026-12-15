// Runtime and generator transaction rollback/commit behavior.

using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Transactions
{
    public static void Main()
    {
        using var runtime = new Storyboarding.Runtime(640, 480);
        tochiRes.osbTK.Client.Runtime.Layer foreground = runtime.Layer("Foreground");

        runtime.BeginTransaction();
        foreground.CreateSprite("sb/temporary.png", OsbOrigin.Centre);
        bool rolledBack = runtime.RollbackTransaction();

        runtime.BeginTransaction();
        foreground.CreateSprite("sb/committed.png", OsbOrigin.Centre);
        bool committed = runtime.CommitTransaction();

        runtime.Generator.BeginTransaction();
        bool generatorRolledBack = runtime.Generator.RollbackTransaction();
        runtime.Generator.BeginTransaction();
        bool generatorCommitted = runtime.Generator.CommitTransaction();

        ExampleHelpers.Print(
            new { rolledBack, committed, generatorRolledBack, generatorCommitted }
        );
    }
}
