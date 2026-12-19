#[allow(unused_imports)]
use super::*;

/// A timeline's switchable mapset/difficulty context used by generator queries.
#[derive(Debug, Clone, Default)]
pub struct TimelineContext {
    pub name: String,
    pub index: Option<i64>,
    pub start_time: Option<f64>,
    pub end_time: Option<f64>,
    pub mapsets: Vec<MapsetContext>,
    pub active_mapset: Option<String>,
    pub active_difficulty: Option<String>,
}

impl TimelineContext {
    /// Assigns (or replaces) a named mapset and optionally activates it.
    pub fn assign_mapset(&mut self, mapset: MapsetContext, select: bool) -> &mut Self {
        let name = mapset.name.clone();
        match self
            .mapsets
            .iter_mut()
            .find(|existing| existing.name == name)
        {
            Some(existing) => *existing = mapset,
            None => self.mapsets.push(mapset),
        }
        if select || self.active_mapset.is_none() {
            self.active_mapset = Some(name);
            if let Some(mapset) = self.active_mapset_ref() {
                if !mapset
                    .beatmaps
                    .iter()
                    .any(|beatmap| Some(&beatmap.version) == self.active_difficulty.as_ref())
                {
                    self.active_difficulty = mapset.beatmaps.first().map(|b| b.version.clone());
                }
            }
        }
        self
    }

    /// Assigns (or replaces) a difficulty in a mapset (creating the mapset when
    /// absent) and optionally activates it.
    pub fn assign_beatmap(
        &mut self,
        mapset_name: Option<&str>,
        beatmap: Beatmap,
        select: bool,
    ) -> &mut Self {
        let target = mapset_name
            .map(str::to_string)
            .or_else(|| self.active_mapset.clone())
            .or_else(|| self.mapsets.first().map(|mapset| mapset.name.clone()))
            .unwrap_or_else(|| "mapset".to_string());
        let mapset = match self.mapsets.iter_mut().find(|m| m.name == target) {
            Some(mapset) => mapset,
            None => {
                self.mapsets.push(MapsetContext {
                    name: target.clone(),
                    beatmaps: Vec::new(),
                });
                self.mapsets.last_mut().expect("just pushed")
            }
        };
        let version = beatmap.version.clone();
        match mapset
            .beatmaps
            .iter_mut()
            .find(|existing| existing.version == version)
        {
            Some(existing) => *existing = beatmap,
            None => mapset.beatmaps.push(beatmap),
        }
        if select {
            self.active_mapset = Some(target);
            self.active_difficulty = Some(version);
        } else if self.active_difficulty.is_none() {
            self.active_difficulty = Some(version);
            self.active_mapset = Some(mapset_name.unwrap_or("mapset").to_string());
        }
        self
    }

    /// The active mapset (or the first assigned mapset when none was selected).
    pub fn active_mapset_ref(&self) -> Option<&MapsetContext> {
        self.active_mapset
            .as_ref()
            .and_then(|name| self.mapsets.iter().find(|mapset| &mapset.name == name))
            .or_else(|| self.mapsets.first())
    }

    /// Selects a mapset by name and resets the difficulty to its first map.
    pub fn select_mapset(&mut self, name: &str) -> bool {
        let Some(index) = self.mapsets.iter().position(|mapset| mapset.name == name) else {
            return false;
        };
        self.active_mapset = Some(name.to_string());
        let valid = self.active_difficulty.as_ref().is_some_and(|difficulty| {
            self.mapsets[index]
                .beatmaps
                .iter()
                .any(|beatmap| &beatmap.version == difficulty)
        });
        if !valid {
            self.active_difficulty = self.mapsets[index]
                .beatmaps
                .first()
                .map(|beatmap| beatmap.version.clone());
        }
        true
    }

    /// Selects an active difficulty by `.osu` version name.
    pub fn select_difficulty(&mut self, mapset: Option<&str>, difficulty: &str) -> bool {
        let target_mapset = mapset
            .map(str::to_string)
            .or_else(|| self.active_mapset.clone());
        let found = self.mapsets.iter().find(|entry| {
            target_mapset
                .as_deref()
                .is_none_or(|name| entry.name == name)
                && entry
                    .beatmaps
                    .iter()
                    .any(|beatmap| beatmap.version == difficulty)
        });
        let Some(mapset) = found else {
            return false;
        };
        self.active_mapset = Some(mapset.name.clone());
        self.active_difficulty = Some(difficulty.to_string());
        true
    }

    /// The active `.osu` beatmap selected by the timeline context.
    pub fn active_beatmap(&self) -> Option<&Beatmap> {
        let mapset = self.active_mapset_ref()?;
        if let Some(difficulty) = &self.active_difficulty {
            if let Some(beatmap) = mapset
                .beatmaps
                .iter()
                .find(|beatmap| &beatmap.version == difficulty)
            {
                return Some(beatmap);
            }
        }
        mapset.beatmaps.first()
    }

    /// Finds any assigned beatmap by difficulty name across mapsets.
    pub fn beatmap_named(&self, name: &str) -> Option<&Beatmap> {
        self.active_mapset_ref()
            .and_then(|mapset| {
                mapset
                    .beatmaps
                    .iter()
                    .find(|beatmap| beatmap.version == name)
            })
            .or_else(|| {
                self.mapsets.iter().find_map(|mapset| {
                    mapset
                        .beatmaps
                        .iter()
                        .find(|beatmap| beatmap.version == name)
                })
            })
    }

    /// The total number of assigned difficulties across all mapsets.
    pub fn difficulty_count(&self) -> usize {
        self.mapsets
            .iter()
            .map(|mapset| mapset.beatmaps.len())
            .sum()
    }
}
