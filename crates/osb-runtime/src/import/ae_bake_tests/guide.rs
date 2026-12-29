use super::*;

fn image(id: u32, name: &str) -> AeLayer {
    let mut layer = layer(id, name, AeLayerType::Image);
    layer.path = Some(format!("assets/{name}.png"));
    layer
}

#[test]
fn leaves_guide_layers_out_of_the_storyboard() {
    let mut guide = image(11, "guide");
    guide.guide = true;
    let project = make_project("Main", vec![image(10, "visible"), guide]);
    let (baked, _report) =
        bake_ae_layers_with(&project, &AeStoryboardOptions::default(), None).unwrap();
    let names: Vec<&str> = baked.iter().map(|layer| layer.name.as_str()).collect();
    assert_eq!(names, vec!["visible"]);
}

#[test]
fn leaves_guide_layers_inside_precomps_out() {
    let mut guide = image(21, "guide");
    guide.guide = true;
    let inner = AeItem {
        id: 2,
        name: "Inner".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![image(20, "child"), guide],
        ..AeItem::default()
    };
    let mut precomp = layer(30, "precomp", AeLayerType::Composition);
    precomp.source_id = Some(2);
    precomp.path = Some("Inner".to_string());
    let outer = AeItem {
        id: 1,
        name: "Outer".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![precomp],
        ..AeItem::default()
    };
    let project = AeProject {
        items: vec![outer, inner],
        ..AeProject::default()
    };
    let (baked, _report) =
        bake_ae_layers_with(&project, &AeStoryboardOptions::default(), None).unwrap();
    let names: Vec<&str> = baked.iter().map(|layer| layer.name.as_str()).collect();
    assert_eq!(names, vec!["child"]);
}
