// Typed, dependency-free C++ SDK over the osbTK native engine.
//
// The public surface is split into focused headers under `osbtk/sdk/`:
// JSON + types, the library facades, and the runtime the generated
// `osbtk::osb_client` clients run on. This
// umbrella includes the full SDK for convenience.
#pragma once

#include "osbtk/sdk/json.hpp"
#include "osbtk/sdk/types.hpp"
#include "osbtk/sdk/wire.hpp"
#include "osbtk/sdk/libraries/storyboarding.hpp"
#include "osbtk/sdk/libraries/scene3d.hpp"
#include "osbtk/sdk/libraries/curve.hpp"
#include "osbtk/sdk/libraries/diagnostics.hpp"
#include "osbtk/sdk/libraries/optimize.hpp"
#include "osbtk/sdk/libraries/image.hpp"
#include "osbtk/sdk/libraries/media.hpp"
#include "osbtk/sdk/client.hpp"
#include "osbtk/sdk/runtime/runtime.hpp"
