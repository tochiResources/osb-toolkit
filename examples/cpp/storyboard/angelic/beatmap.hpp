#pragma once
// Color palette for the Angelic Layer pipeline. Particle presets live with the
// reusable 2D particle effect in `effects_particles.hpp`.
#include <string>

#include "osbtk_osb_client.hpp"

namespace examples::angelic {
inline const osbtk::sdk::Color4 WHITE = osbtk::sdk::Color4::White;
inline const osbtk::sdk::Color4 BLACK = osbtk::sdk::Color4::Black;

inline const osbtk::sdk::Color4 ANTIQUE_WHITE =
    osbtk::sdk::Color4::from_rgba8(250, 235, 215);

inline const osbtk::sdk::Color4 SMOKE{0.5266665, 0.8390663, 1.0, 1.0};
inline const osbtk::sdk::Color4 BEIGE{0.9137547, 0.9137547, 0.9137547, 1.0};
inline const osbtk::sdk::Color4 FEATHER1{0.21321559, 0.2646741, 0.28693986, 1.0};
inline const osbtk::sdk::Color4 ROYAL_BLUE{0.2549, 0.4118, 0.8824, 1.0};
inline const osbtk::sdk::Color4 FEATHER_A_COLOR{0.7372549, 0.9333334, 1.0, 0.1};

inline const osbtk::sdk::Color4 FEATHER_B_COLOR{
    0.7399999, 0.93500006, 1.0, 0.10333328};

inline const osbtk::sdk::Color4 LYRICS_MIN{1.0, 1.0, 1.0, 1.0};

inline const osbtk::sdk::Color4 LYRICS_MAX{
    120.0 / 255.0, 120.0 / 255.0, 120.0 / 255.0, 1.0};

}  // namespace examples::angelic
