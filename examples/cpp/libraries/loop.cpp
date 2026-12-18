// Loop library: detecting periodic signals in sampled values.
#include "../shared/helpers.hpp"

int main() {
    try {
        examples::Library lib(examples::find_library());
        osbtk::osb_client::Client client(lib);

        osbtk::osb_client::LoopDetectOptions options;
        options.samples = {
            {0.0, 0.0},
            {10.0, 0.5},
            {20.0, 0.0},
            {30.0, 0.5},
            {40.0, 0.0},
        };
        options.min_period = 10.0;
        options.max_period = 40.0;
        options.tolerance = 0.01;
        examples::print_field("loop", osbtk::osb_client::Loop::detect(options));
    } catch (const std::exception& error) {
        std::cerr << "FAIL: " << error.what() << "\n";
        return 1;
    }
    return 0;
}
