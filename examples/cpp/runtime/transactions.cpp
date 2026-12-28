// Runtime and generator transaction rollback/commit behavior.
#include "../helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());

        osbtk::osb_client::create_storyboard(
            lib,
            osbtk::sdk::StoryboardOptions{640.0, 480.0},
            [&](osbtk::osb_client::Generator& sb) {
                auto foreground = sb.get_layer("Foreground");

                osbtk::osb_client::CreateSpriteOptions temporary;
                temporary.path = "sb/temporary.png";
                temporary.origin = osbtk::sdk::OsbOrigin::Centre;

                // Changes made inside a transaction are dropped by `rollbackTransaction`...
                sb.native().begin_transaction();
                foreground.create_sprite(temporary);
                const bool rolled_back = sb.native().rollback_transaction();

                osbtk::osb_client::CreateSpriteOptions committed_sprite;

                // ...and kept by `commitTransaction`.
                committed_sprite.path = "sb/committed.png";
                committed_sprite.origin = osbtk::sdk::OsbOrigin::Centre;
                sb.native().begin_transaction();
                foreground.create_sprite(committed_sprite);
                const bool committed = sb.native().commit_transaction();

                auto& generator = sb;
                generator.begin_transaction();
                const bool generator_rolled_back = generator.rollback_transaction();
                generator.begin_transaction();
                const bool generator_committed = generator.commit_transaction();

                examples::print_field("rolledBack", rolled_back);
                examples::print_field("committed", committed);
                examples::print_field("generatorRolledBack", generator_rolled_back);
                examples::print_field("generatorCommitted", generator_committed);
            });
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }

    return 0;
}
