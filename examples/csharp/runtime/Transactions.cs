// Runtime and generator transaction rollback/commit behavior.

using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Transactions
{
    public static void Main()
    {
        Storyboarding.CreateStoryboard(
            new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
            sb =>
            {
                tochiRes.osbTK.Client.Runtime.Layer foreground = sb.GetLayer("Foreground");

                sb.BeginTransaction();
                foreground.CreateSprite("sb/temporary.png", OsbOrigin.Centre);
                bool rolledBack = sb.RollbackTransaction();

                sb.BeginTransaction();
                foreground.CreateSprite("sb/committed.png", OsbOrigin.Centre);
                bool committed = sb.CommitTransaction();

                sb.BeginTransaction();
                bool generatorRolledBack = sb.RollbackTransaction();
                sb.BeginTransaction();
                bool generatorCommitted = sb.CommitTransaction();

                ExampleHelpers.Print(
                    new { rolledBack, committed, generatorRolledBack, generatorCommitted }
                );
            }
        );
    }
}
