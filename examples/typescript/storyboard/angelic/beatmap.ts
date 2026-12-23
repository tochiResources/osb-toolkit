// Showcase mapset fixture location for the Angelic Layer pipeline.

import { fileURLToPath } from "node:url";

export const MAPSET_DIRECTORY = fileURLToPath(
    new URL("../../../../fixtures/storyboards/2301567", import.meta.url),
);
