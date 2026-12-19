#[allow(unused_imports)]
use super::*;

pub(super) fn scene_meta(scene: &Scene) -> (Option<i64>, Option<&str>) {
    if let Some(scene2d) = &scene.scene2d {
        (scene2d.index, scene2d.name.as_deref())
    } else if let Some(scene3d) = &scene.scene3d {
        (scene3d.index, scene3d.name.as_deref())
    } else {
        (None, None)
    }
}

pub(super) fn generator_get_scene(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let scenes = runtime.scenes();
    let found = if let Some(index) = request.index {
        scenes.get(index).or_else(|| {
            scenes
                .iter()
                .find(|scene| scene_meta(scene).0 == Some(index as i64))
        })
    } else if let Some(name) = request.name.as_deref() {
        scenes
            .iter()
            .find(|scene| scene_meta(scene).1 == Some(name))
    } else {
        None
    };
    match found {
        Some(scene) => {
            let mut scene = scene.clone();
            scene.reindex_nodes();
            to_json(&scene)
        }
        None => error_response("Generator.getScene: no scene matches the requested index or name"),
    }
}

pub(super) fn camera_meta(camera: &SceneCameraValue) -> (Option<i64>, Option<&str>) {
    if let Some(camera2d) = &camera.camera2d {
        (camera2d.index, camera2d.name.as_deref())
    } else if let Some(camera3d) = &camera.camera3d {
        (camera3d.index, camera3d.name.as_deref())
    } else {
        (None, None)
    }
}

pub(super) fn all_cameras(runtime: &OsbTKRuntime) -> Vec<SceneCameraValue> {
    let mut cameras = runtime.generator_cameras.clone();
    if let Some(world) = &runtime.world {
        cameras.extend(world.cameras.iter().cloned());
    }
    cameras
}

pub(super) fn match_camera<'a>(
    cameras: &'a [SceneCameraValue],
    request: &osb_api::GeneratorObjectRequest,
) -> Option<&'a SceneCameraValue> {
    if let Some(index) = request.index {
        cameras.get(index).or_else(|| {
            cameras
                .iter()
                .find(|camera| camera_meta(camera).0 == Some(index as i64))
        })
    } else if let Some(name) = request.name.as_deref() {
        cameras
            .iter()
            .find(|camera| camera_meta(camera).1 == Some(name))
    } else {
        None
    }
}

pub(super) fn generator_get_camera(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let cameras = all_cameras(runtime);
    match match_camera(&cameras, &request) {
        Some(camera) => {
            let mut camera = camera.clone();
            camera.reindex_nodes();
            to_json(&camera)
        }
        None => {
            error_response("Generator.getCamera: no camera matches the requested index or name")
        }
    }
}

pub(super) fn generator_get_camera2d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let cameras: Vec<_> = all_cameras(runtime)
        .into_iter()
        .filter(|camera| camera.camera2d.is_some())
        .collect();
    match match_camera(&cameras, &request).and_then(|camera| camera.camera2d.clone()) {
        Some(mut camera) => {
            camera.reindex_nodes();
            to_json(&camera)
        }
        None => error_response(
            "Generator.getCamera2d: no 2D camera matches the requested index or name",
        ),
    }
}

pub(super) fn generator_get_camera3d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let cameras: Vec<_> = all_cameras(runtime)
        .into_iter()
        .filter(|camera| camera.camera3d.is_some())
        .collect();
    match match_camera(&cameras, &request).and_then(|camera| camera.camera3d.clone()) {
        Some(mut camera) => {
            camera.reindex_nodes();
            to_json(&camera)
        }
        None => error_response(
            "Generator.getCamera3d: no 3D camera matches the requested index or name",
        ),
    }
}
