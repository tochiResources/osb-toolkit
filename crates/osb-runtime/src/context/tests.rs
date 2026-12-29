use super::*;

#[test]
fn random_is_deterministic_for_seed() {
    let mut a = Context::new(1.0, 1.0);
    let mut b = Context::new(1.0, 1.0);
    a.seed(42);
    b.seed(42);
    assert_eq!(a.random(0.0, 1.0), b.random(0.0, 1.0));
}

#[test]
fn tracks_and_selects_multiple_beatmaps() {
    let mut easy = Beatmap::new();
    easy.version = "Easy".to_string();
    let mut hard = Beatmap::new();
    hard.version = "Hard".to_string();
    let mut context = Context::new(640.0, 480.0);
    context.set_beatmaps(vec![easy, hard]);
    assert_eq!(context.beatmaps().len(), 2);
    assert_eq!(context.beatmap().unwrap().version, "Easy");
    assert_eq!(context.beatmap_named("Hard").unwrap().version, "Hard");
    assert!(context.beatmap_named("Insane").is_none());
    assert!(context.select_beatmap("Hard"));
    assert_eq!(context.beatmap().unwrap().version, "Hard");
    assert!(!context.select_beatmap("Insane"));
}
