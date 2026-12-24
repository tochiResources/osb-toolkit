//! Direct typed binary dispatch for binary bridge requests.
//!
//! Requests are decoded straight from the binary wire bytes into the typed
//! `osb-api` request structs, so the hot paths never materialize a
//! `serde_json::Value` tree on the way in (and responses already serialize
//! through the typed wire sink on the way out). Dispatch matches generated
//! numeric operation IDs rather than operation-name strings.

use super::*;
use crate::op_ids::*;

fn decode<T: serde::de::DeserializeOwned>(request: &[u8]) -> Result<T, String> {
    crate::wire_de::decode_value_bytes(request)
}

fn invalid(error: String) -> String {
    error_json(&format!("invalid wire request: {error}"))
}

fn decode_call<T: serde::de::DeserializeOwned>(
    request: &[u8],
    call: impl FnOnce(T) -> String,
) -> String {
    match decode::<T>(request) {
        Ok(decoded) => call(decoded),
        Err(error) => invalid(error),
    }
}

pub(super) fn dispatch(op_id: u32, request: &[u8]) -> Option<String> {
    if let Some(result) = crate::interop_ops::dispatch_binary(op_id, request) {
        return Some(result);
    }
    if let Some(result) = super::effect_typed::dispatch(op_id, request) {
        return Some(result);
    }
    Some(match op_id {
        OP_ENGINE_VERSION => to_json(&VersionResult {
            version: env!("CARGO_PKG_VERSION").to_string(),
        }),
        OP_ENGINE_WIRE_PROTOCOL => to_json(&crate::wire::WireProtocolInfo::current()),
        OP_PARSING_PARSE_STORYBOARD => decode_call::<osb_api::TextRequest>(request, |r| {
            super::parse_storyboard_typed(&r.text)
        }),
        OP_PARSING_PARSE_OSB => {
            decode_call::<osb_api::TextRequest>(request, |r| super::parse_osb_typed(&r.text))
        }
        OP_PARSING_PARSE_OSU => {
            decode_call::<osb_api::TextRequest>(request, |r| super::parse_osu_typed(&r.text))
        }
        OP_IO_IMPORT_OSU => decode_call::<PathRequest>(request, super::io_import_osu_typed),
        OP_IO_IMPORT_OSB => decode_call::<PathRequest>(request, super::io_import_osb_typed),
        OP_IO_INJECT_OSU_EVENTS => decode_call::<osb_api::InjectOsuEventsRequest>(
            request,
            super::inject_osu_events_typed,
        ),
        OP_IO_EXPORT_OSU => {
            decode_call::<ExportOsuRequest>(request, super::export_osu_typed)
        }
        OP_IO_IMPORT_OSZ => decode_call::<OszImportRequest>(request, super::import_osz_typed),
        OP_IO_EXPORT_OSZ => decode_call::<OszExportRequest>(request, super::export_osz_typed),
        OP_OPTIMIZE_OPTIMIZE_OSB => {
            decode_call::<OptimizeRequest>(request, super::optimize_osb_typed)
        }
        OP_OPTIMIZE_OPTIMIZE_STORYBOARD => {
            decode_call::<OptimizeStoryboardRequest>(
                request,
                super::optimize_storyboard_typed,
            )
        }
        OP_OPTIMIZE_OPTIMIZE_OSU => {
            decode_call::<OptimizeOsuRequest>(request, super::optimize_osu_typed)
        }
        OP_OPTIMIZE_REDUCE_KEYFRAMES => decode_call::<osb_api::OptimizeReduceKeyframesRequest>(
            request,
            super::reduce_keyframes_typed,
        ),
        OP_OPTIMIZE_SMOOTH_KEYFRAMES => decode_call::<osb_api::OptimizeSmoothKeyframesRequest>(
            request,
            super::smooth_keyframes_typed,
        ),
        OP_OPTIMIZE_REDUCE_COMMANDS => decode_call::<osb_api::OptimizeReduceCommandsRequest>(
            request,
            super::reduce_commands_typed,
        ),
        OP_IO_EXPORT_OSB => {
            decode_call::<ExportOsbRequest>(request, super::export_osb_typed)
        }
        OP_IO_EXPORT_STORYBOARD => decode_call::<ExportStoryboardRequest>(
            request,
            super::export_storyboard_model_request,
        ),
        OP_IMAGE_INFO => decode_call::<PathRequest>(request, super::image_info_typed),
        OP_IMAGE_PROCESS => {
            decode_call::<ImageProcessRequest>(request, super::image_process_typed)
        }
        OP_IMAGE_GLOW => decode_call::<osb_api::image::ImageGlowRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        glow: Some(r.glow),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_DROP_SHADOW => {
            decode_call::<osb_api::image::ImageDropShadowRequest>(request, |r| {
                super::image_effect_typed(r, |r| {
                    (
                        r.path,
                        r.output,
                        osb_image::ImageOptions {
                            drop_shadow: Some(r.drop_shadow),
                            ..Default::default()
                        },
                    )
                })
            })
        }
        OP_IMAGE_OUTLINE => decode_call::<osb_api::image::ImageOutlineRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        outline: Some(r.outline),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_BEVEL => decode_call::<osb_api::image::ImageBevelRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        bevel: Some(r.bevel),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_GRADIENT_MAP => {
            decode_call::<osb_api::image::ImageGradientMapRequest>(request, |r| {
                super::image_effect_typed(r, |r| {
                    (
                        r.path,
                        r.output,
                        osb_image::ImageOptions {
                            gradient_map: Some(r.gradient_map),
                            ..Default::default()
                        },
                    )
                })
            })
        }
        OP_IMAGE_PATTERN => decode_call::<osb_api::image::ImagePatternRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        pattern: Some(r.pattern),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_BLUR => decode_call::<osb_api::image::ImageAdjustRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        blur: Some(r.amount),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_SHARPEN => decode_call::<osb_api::image::ImageAdjustRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        sharpen: Some(r.amount),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_BRIGHTNESS => {
            decode_call::<osb_api::image::ImageAdjustRequest>(request, |r| {
                super::image_effect_typed(r, |r| {
                    (
                        r.path,
                        r.output,
                        osb_image::ImageOptions {
                            brightness: Some(r.amount),
                            ..Default::default()
                        },
                    )
                })
            })
        }
        OP_IMAGE_CONTRAST => decode_call::<osb_api::image::ImageAdjustRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        contrast: Some(r.amount),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_PIXELATE => decode_call::<osb_api::image::ImageAdjustRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        pixelate: Some(r.amount.max(1.0).round() as u32),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_GRAYSCALE => decode_call::<osb_api::image::ImageFilterRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        grayscale: Some(true),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_INVERT => decode_call::<osb_api::image::ImageFilterRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        invert: Some(true),
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_RESIZE => decode_call::<osb_api::image::ImageResizeRequest>(request, |r| {
            super::image_effect_typed(r, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        resize_width: r.width,
                        resize_height: r.height,
                        ..Default::default()
                    },
                )
            })
        }),
        OP_IMAGE_CREATE_GLOW => {
            decode_call::<osb_api::image::ImageGlow>(request, super::echo_typed)
        }
        OP_IMAGE_CREATE_DROP_SHADOW => {
            decode_call::<osb_api::image::ImageDropShadow>(request, super::echo_typed)
        }
        OP_IMAGE_CREATE_OUTLINE => {
            decode_call::<osb_api::image::ImageOutline>(request, super::echo_typed)
        }
        OP_IMAGE_CREATE_BEVEL => {
            decode_call::<osb_api::image::ImageBevel>(request, super::echo_typed)
        }
        OP_IMAGE_CREATE_GRADIENT_MAP => {
            decode_call::<osb_api::image::ImageGradientMap>(request, super::echo_typed)
        }
        OP_IMAGE_CREATE_PATTERN => {
            decode_call::<osb_api::image::ImagePattern>(request, super::echo_typed)
        }
        OP_IMAGE_CREATE_COLOR => {
            decode_call::<osb_api::image::ImageColor>(request, super::echo_typed)
        }
        OP_IMAGE_GEN_RENDER_SHAPES => {
            decode_call::<RenderShapesRequest>(request, super::render_shapes_typed)
        }
        OP_IMAGE_GEN_PACK_ATLAS => {
            decode_call::<osb_api::AtlasRequest>(request, super::pack_atlas_typed)
        }
        OP_TEXT_MEASURE => decode_call::<osb_api::TextMeasureRequest>(
            request,
            super::text_measure_typed,
        ),
        OP_TEXT_CREATE_STYLE => {
            decode_call::<osb_api::TextStyle>(request, super::echo_typed)
        }
        OP_TEXT_RENDER => decode_call::<osb_api::TextRenderRequest>(
            request,
            super::text_render_typed,
        ),
        OP_TEXT_RENDER_UNITS => decode_call::<osb_api::TextUnitsRequest>(
            request,
            super::text_render_units_typed,
        ),
        OP_MEDIA_INFO => {
            decode_call::<osb_api::MediaInfoRequest>(request, super::media_info_typed)
        }
        OP_MEDIA_TOOLS => super::media_tools_op(),
        OP_MEDIA_FIND_TOOLS => super::media_find_tools_op(),
        OP_MEDIA_SET_TOOLS => {
            decode_call::<osb_api::MediaSetToolsRequest>(request, super::media_set_tools_typed)
        }
        OP_MEDIA_RESET_TOOLS => super::media_reset_tools_op(),
        OP_MEDIA_GPU_ADAPTERS => super::media_gpu_adapters_op(),
        OP_MEDIA_EXTRACT_FRAMES => {
            decode_call::<ExtractFramesRequest>(request, super::extract_frames_typed)
        }
        OP_MEDIA_ENCODE_VIDEO => {
            decode_call::<EncodeVideoRequest>(request, super::encode_video_typed)
        }
        OP_MEDIA_EXTRACT_AUDIO => {
            decode_call::<ExtractAudioRequest>(request, super::extract_audio_typed)
        }
        OP_MEDIA_EXPORT_STORYBOARD_VIDEO => {
            decode_call::<StoryboardVideoRequest>(request, super::export_storyboard_typed)
        }
        OP_MEDIA_EXPORT_STORYBOARD_GIF => {
            decode_call::<StoryboardVideoRequest>(request, super::export_storyboard_gif_typed)
        }
        OP_MEDIA_EXPORT_STORYBOARD_FRAMES => {
            decode_call::<StoryboardVideoRequest>(request, super::export_storyboard_frames_typed)
        }
        OP_DIAGNOSTICS_DIAGNOSE_OSB => decode_call::<osb_api::TextRequest>(request, |r| {
            super::diagnose_osb_typed(&r.text)
        }),
        OP_DIAGNOSTICS_DIAGNOSE_OSU => decode_call::<osb_api::TextRequest>(request, |r| {
            super::diagnose_osu_typed(&r.text)
        }),
        OP_DIAGNOSTICS_DIAGNOSE_STORYBOARD => {
            decode_call::<osb_api::runtime_classes::DiagnoseStoryboardRequest>(
                request,
                super::diagnose_storyboard_model_typed,
            )
        }
        OP_DIAGNOSTICS_FRAME_STATS => {
            decode_call::<osb_api::runtime_classes::FrameStatsRequest>(
                request,
                super::frame_stats_typed,
            )
        }
        OP_DIAGNOSTICS_DIAGNOSE_BEATMAP => {
            decode_call::<osb_api::runtime_classes::DiagnoseBeatmapRequest>(
                request,
                super::diagnose_beatmap_model_typed,
            )
        }
        OP_BEATMAP_TIMING_POINT_AT => {
            decode_call::<BeatmapTimeRequest>(request, super::beatmap_timing_point_at_typed)
        }
        OP_BEATMAP_CONTROL_POINT_AT => {
            decode_call::<BeatmapTimeRequest>(request, super::beatmap_control_point_at_typed)
        }
        OP_BEATMAP_BPM_AT => {
            decode_call::<BeatmapTimeRequest>(request, super::beatmap_bpm_at_typed)
        }
        OP_BEATMAP_BEAT_DURATION_AT => {
            decode_call::<BeatmapTimeRequest>(request, super::beatmap_beat_duration_at_typed)
        }
        OP_BEATMAP_HIT_OBJECT_COUNT => decode_call::<
            osb_api::runtime_classes::BeatmapValueRequest,
        >(request, super::beatmap_hit_object_count_typed),
        OP_BEATMAP_INFO => decode_call::<osb_api::BeatmapValueRequest>(
            request,
            super::beatmap_info_typed,
        ),
        OP_BEATMAP_DIFFICULTY_RANGE => {
            decode_call::<DifficultyRangeRequest>(request, super::beatmap_difficulty_range_typed)
        }
        OP_BEATMAP_HIT_OBJECTS => decode_call::<osb_api::BeatmapValueRequest>(
            request,
            super::beatmap_hit_objects_typed,
        ),
        OP_BEATMAP_CONTROL_POINTS => decode_call::<osb_api::BeatmapValueRequest>(
            request,
            super::beatmap_control_points_typed,
        ),
        OP_BEATMAP_TIMING_POINTS => decode_call::<osb_api::BeatmapValueRequest>(
            request,
            super::beatmap_timing_points_typed,
        ),
        OP_BEATMAP_TIMING_TICKS => {
            decode_call::<TimingTickRequest>(request, super::beatmap_timing_ticks_typed)
        }
        OP_BEATMAP_HIT_OBJECT_POSITION_AT => decode_call::<osb_api::HitObjectPositionRequest>(
            request,
            super::beatmap_hit_object_position_at_typed,
        ),
        OP_CONTROL_POINT_BPM => {
            decode_call::<ControlPointValueRequest>(request, super::control_point_bpm_typed)
        }
        OP_CONTROL_POINT_IS_INHERITED => decode_call::<ControlPointValueRequest>(
            request,
            super::control_point_is_inherited_typed,
        ),
        OP_CURVE_LENGTH => decode_call::<CurveRequest>(request, super::curve_length_typed),
        OP_CURVE_FLATTEN => decode_call::<CurveRequest>(request, super::curve_flatten_typed),
        OP_CURVE_BOUNDING_BOX => {
            decode_call::<CurveRequest>(request, super::curve_bounding_box_typed)
        }
        OP_CURVE_POINT => decode_call::<CurvePointRequest>(request, super::curve_point_typed),
        OP_CURVE_TANGENT => {
            decode_call::<CurvePointRequest>(request, super::curve_tangent_typed)
        }
        OP_CURVE_SAMPLE => decode_call::<CurveSampleRequest>(request, super::curve_sample_typed),
        OP_CURVE_SIMPLIFY => decode_call::<SimplifyRequest>(request, super::simplify_typed),
        OP_CURVE_NORMAL => decode_call::<CurvePointRequest>(request, super::curve_normal_typed),
        OP_CURVE_CURVATURE => {
            decode_call::<CurvePointRequest>(request, super::curve_curvature_typed)
        }
        OP_CURVE_DISTANCE_TO => {
            decode_call::<CurveDistanceRequest>(request, super::curve_distance_to_typed)
        }
        OP_CURVE_OFFSET => decode_call::<CurveOffsetRequest>(request, super::curve_offset_typed),
        OP_CURVE_ARC => decode_call::<ArcRequest>(request, super::curve_arc_typed),
        OP_CURVE_ELLIPSE => decode_call::<EllipseRequest>(request, super::curve_ellipse_typed),
        OP_CURVE_FIT => decode_call::<FitRequest>(request, super::curve_fit_typed),
        OP_CURVE_STROKE => decode_call::<StrokeRequest>(request, super::curve_stroke_typed),
        OP_CURVE_BOOLEAN => decode_call::<BooleanRequest>(request, super::curve_boolean_typed),
        OP_CURVE_LINE_INTERSECT => {
            decode_call::<LineIntersectRequest>(request, super::line_intersect_typed)
        }
        OP_SQLITE_VERSION => super::sqlite_version_op(),
        OP_SQLITE_OPEN => decode_call::<osb_api::SqliteOpenRequest>(
            request,
            super::sqlite_open_typed,
        ),
        OP_SQLITE_EXECUTE => decode_call::<osb_api::SqliteStatementRequest>(
            request,
            super::sqlite_execute_typed,
        ),
        OP_SQLITE_EXECUTE_BATCH => decode_call::<osb_api::SqliteBatchRequest>(
            request,
            super::sqlite_execute_batch_typed,
        ),
        OP_SQLITE_QUERY => decode_call::<osb_api::SqliteStatementRequest>(
            request,
            super::sqlite_query_typed,
        ),
        OP_SQLITE_SAVE => decode_call::<osb_api::SqliteHandleRequest>(
            request,
            super::sqlite_save_typed,
        ),
        OP_SQLITE_CLOSE => decode_call::<osb_api::SqliteHandleRequest>(
            request,
            super::sqlite_close_typed,
        ),
        OP_SQLITE_SERIALIZE => decode_call::<osb_api::SqliteHandleRequest>(
            request,
            super::sqlite_serialize_typed,
        ),
        OP_SQLITE_MIGRATE => decode_call::<osb_api::SqliteMigrateRequest>(
            request,
            super::sqlite_migrate_typed,
        ),
        OP_SQLITE_MOUNT => decode_call::<osb_api::SqliteMountRequest>(
            request,
            super::sqlite_mount_typed,
        ),
        OP_SQLITE_DEFAULTS => super::sqlite_defaults_op(),
        OP_SQLITE_SET_DEFAULTS => decode_call::<osb_api::SqliteSetDefaultsRequest>(
            request,
            super::sqlite_set_defaults_typed,
        ),
        OP_SQLITE_RESET_DEFAULTS => super::sqlite_reset_defaults_op(),
        OP_SQLITE_USER_VERSION => decode_call::<osb_api::SqliteHandleRequest>(
            request,
            super::sqlite_user_version_typed,
        ),
        OP_SQLITE_SET_USER_VERSION => decode_call::<osb_api::SqliteUserVersionRequest>(
            request,
            super::sqlite_set_user_version_typed,
        ),
        OP_SQLITE_UNMOUNT => super::sqlite_unmount_op(),
        OP_IO_ENVIRONMENT | OP_IO_ENVIRONMENT_SYNC => super::io_environment_op(),
        OP_IO_INSTALL_GLOBAL_HOST | OP_IO_INSTALL_GLOBAL_HOST_SYNC => {
            super::io_install_global_host_op()
        }
        OP_IO_READ | OP_IO_READ_SYNC => {
            decode_call::<PathRequest>(request, super::io_read_typed)
        }
        OP_IO_READ_STRING | OP_IO_READ_STRING_SYNC => {
            decode_call::<PathRequest>(request, super::io_read_string_typed)
        }
        OP_IO_WRITE | OP_IO_WRITE_SYNC => {
            decode_call::<IoWriteRequest>(request, super::io_write_typed)
        }
        OP_IO_WRITE_STRING | OP_IO_WRITE_STRING_SYNC => {
            decode_call::<IoWriteTextRequest>(request, super::io_write_string_typed)
        }
        OP_IO_EXISTS | OP_IO_EXISTS_SYNC => {
            decode_call::<PathRequest>(request, super::io_exists_typed)
        }
        OP_IO_IS_FILE | OP_IO_IS_FILE_SYNC => {
            decode_call::<PathRequest>(request, super::io_is_file_typed)
        }
        OP_IO_IS_DIR | OP_IO_IS_DIR_SYNC => {
            decode_call::<PathRequest>(request, super::io_is_dir_typed)
        }
        OP_IO_FILE_SIZE | OP_IO_FILE_SIZE_SYNC => {
            decode_call::<PathRequest>(request, super::io_file_size_typed)
        }
        OP_IO_LIST | OP_IO_LIST_SYNC => {
            decode_call::<PathRequest>(request, super::io_list_typed)
        }
        OP_IO_CREATE_DIR_ALL | OP_IO_CREATE_DIR_ALL_SYNC => {
            decode_call::<PathRequest>(request, super::io_create_dir_all_typed)
        }
        OP_IO_COPY | OP_IO_COPY_SYNC => {
            decode_call::<IoTransferRequest>(request, super::io_copy_typed)
        }
        OP_IO_RENAME | OP_IO_RENAME_SYNC => {
            decode_call::<IoTransferRequest>(request, super::io_rename_typed)
        }
        OP_IO_REMOVE_FILE | OP_IO_REMOVE_FILE_SYNC => {
            decode_call::<PathRequest>(request, super::io_remove_file_typed)
        }
        OP_IO_REMOVE_DIR_ALL | OP_IO_REMOVE_DIR_ALL_SYNC => {
            decode_call::<PathRequest>(request, super::io_remove_dir_all_typed)
        }
        OP_IO_STAT | OP_IO_STAT_SYNC => {
            decode_call::<PathRequest>(request, super::io_stat_typed)
        }
        OP_IO_MODIFIED_TIME | OP_IO_MODIFIED_TIME_SYNC => {
            decode_call::<PathRequest>(request, super::io_modified_time_typed)
        }
        OP_IO_SET_MODIFIED_TIME | OP_IO_SET_MODIFIED_TIME_SYNC => {
            decode_call::<IoSetModifiedRequest>(request, super::io_set_modified_time_typed)
        }
        OP_IO_TOUCH | OP_IO_TOUCH_SYNC => {
            decode_call::<PathRequest>(request, super::io_touch_typed)
        }
        OP_IO_LIST_ENTRIES | OP_IO_LIST_ENTRIES_SYNC => {
            decode_call::<IoListEntriesRequest>(request, super::io_list_entries_typed)
        }
        OP_IO_APPEND | OP_IO_APPEND_SYNC => {
            decode_call::<IoWriteRequest>(request, super::io_append_typed)
        }
        OP_IO_APPEND_STRING | OP_IO_APPEND_STRING_SYNC => {
            decode_call::<IoWriteTextRequest>(request, super::io_append_string_typed)
        }
        OP_IO_REMOVE_DIR | OP_IO_REMOVE_DIR_SYNC => {
            decode_call::<PathRequest>(request, super::io_remove_dir_typed)
        }
        OP_IO_ABSOLUTE | OP_IO_ABSOLUTE_SYNC => {
            decode_call::<PathRequest>(request, super::io_absolute_typed)
        }
        OP_IO_READ_BUFFER | OP_IO_READ_BUFFER_SYNC => {
            decode_call::<PathRequest>(request, super::io_read_buffer_typed)
        }
        OP_IO_WRITE_BUFFER | OP_IO_WRITE_BUFFER_SYNC => {
            decode_call::<IoWriteBufferRequest>(request, super::io_write_buffer_typed)
        }
        OP_IO_APPEND_BUFFER | OP_IO_APPEND_BUFFER_SYNC => {
            decode_call::<IoWriteBufferRequest>(request, super::io_append_buffer_typed)
        }
        OP_IO_READ_BLOB | OP_IO_READ_BLOB_SYNC => {
            decode_call::<PathRequest>(request, super::io_read_blob_typed)
        }
        OP_IO_WRITE_BLOB | OP_IO_WRITE_BLOB_SYNC => {
            decode_call::<IoWriteBlobRequest>(request, super::io_write_blob_typed)
        }
        OP_IO_APPEND_BLOB | OP_IO_APPEND_BLOB_SYNC => {
            decode_call::<IoWriteBlobRequest>(request, super::io_append_blob_typed)
        }
        OP_IO_OPEN_READ_STREAM | OP_IO_OPEN_READ_STREAM_SYNC => {
            decode_call::<PathRequest>(request, super::io_open_read_stream_typed)
        }
        OP_IO_READ_STREAM_CHUNK | OP_IO_READ_STREAM_CHUNK_SYNC => {
            decode_call::<IoReadStreamChunkRequest>(request, super::io_read_stream_chunk_typed)
        }
        OP_IO_CLOSE_READ_STREAM | OP_IO_CLOSE_READ_STREAM_SYNC => {
            decode_call::<IoStreamIdRequest>(request, super::io_close_read_stream_typed)
        }
        OP_IO_OPEN_WRITE_STREAM | OP_IO_OPEN_WRITE_STREAM_SYNC => {
            decode_call::<PathRequest>(request, super::io_open_write_stream_typed)
        }
        OP_IO_WRITE_STREAM_CHUNK | OP_IO_WRITE_STREAM_CHUNK_SYNC => {
            decode_call::<IoWriteStreamChunkRequest>(request, super::io_write_stream_chunk_typed)
        }
        OP_IO_CLOSE_WRITE_STREAM | OP_IO_CLOSE_WRITE_STREAM_SYNC => {
            decode_call::<IoStreamIdRequest>(request, super::io_close_write_stream_typed)
        }
        OP_IO_CANCEL_STREAM | OP_IO_CANCEL_STREAM_SYNC => {
            decode_call::<IoStreamIdRequest>(request, super::io_cancel_stream_typed)
        }
        OP_IO_TEMP_DIR | OP_IO_TEMP_DIR_SYNC => super::io_temp_dir_op(),
        OP_IO_TEMP_PATH | OP_IO_TEMP_PATH_SYNC => {
            decode_call::<IoTempPathRequest>(request, super::io_temp_path_typed)
        }
        OP_IO_CREATE_TEMP_DIR | OP_IO_CREATE_TEMP_DIR_SYNC => {
            decode_call::<IoCreateTempDirRequest>(request, super::io_create_temp_dir_typed)
        }
        OP_IO_PICK_FILE | OP_IO_PICK_FILE_SYNC => {
            decode_call::<IoPickerRequest>(request, super::io_pick_file_typed)
        }
        OP_IO_PICK_FILES | OP_IO_PICK_FILES_SYNC => {
            decode_call::<IoPickerRequest>(request, super::io_pick_files_typed)
        }
        OP_IO_PICK_FOLDER | OP_IO_PICK_FOLDER_SYNC => {
            decode_call::<IoPickerRequest>(request, super::io_pick_folder_typed)
        }
        OP_IO_PICK_FOLDERS | OP_IO_PICK_FOLDERS_SYNC => {
            decode_call::<IoPickerRequest>(request, super::io_pick_folders_typed)
        }
        OP_IO_SAVE_FILE | OP_IO_SAVE_FILE_SYNC => {
            decode_call::<IoPickerRequest>(request, super::io_save_file_typed)
        }
        OP_AUDIO_FFT => decode_call::<osb_api::FftRequest>(request, super::fft_typed),
        OP_EASING_APPLY_EASING => {
            decode_call::<osb_api::ApplyEasingRequest>(request, super::apply_easing_typed)
        }
        OP_EASING_EASING_VALUE => {
            decode_call::<osb_api::EasingValueRequest>(request, super::easing_value_typed)
        }
        OP_COMMAND_CREATE_COMMAND => decode_call::<osb_api::CommandCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build()),
        ),
        OP_COMMAND_CREATE_PARAMETER => decode_call::<osb_api::CommandParameterCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build()),
        ),
        OP_COMMAND_CREATE_MOVE => decode_call::<osb_api::CommandVectorCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::Move)),
        ),
        OP_COMMAND_CREATE_MOVE_X => decode_call::<osb_api::CommandScalarCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::MoveX)),
        ),
        OP_COMMAND_CREATE_MOVE_Y => decode_call::<osb_api::CommandScalarCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::MoveY)),
        ),
        OP_COMMAND_CREATE_SCALE => decode_call::<osb_api::CommandScalarCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::Scale)),
        ),
        OP_COMMAND_CREATE_SCALE_VEC => decode_call::<osb_api::CommandVectorCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::ScaleVec)),
        ),
        OP_COMMAND_CREATE_ROTATE => decode_call::<osb_api::CommandScalarCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::Rotate)),
        ),
        OP_COMMAND_CREATE_FADE => decode_call::<osb_api::CommandScalarCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::Fade)),
        ),
        OP_COMMAND_CREATE_COLOR => decode_call::<osb_api::CommandColorCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::Color)),
        ),
        OP_COMMAND_CREATE_COLOR_HSB => decode_call::<osb_api::CommandColorCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::ColorHsb)),
        ),
        OP_COMMAND_CREATE_ANCHOR => decode_call::<osb_api::CommandVectorCreateRequest>(
            request,
            |r| super::command_build_typed(r, |r| r.build(osb_api::StoryboardCommandKind::Anchor)),
        ),
        OP_SCENE2D_CREATE_NODE => decode_call::<osb_api::Scene2dCreateNodeRequest>(
            request,
            crate::scene2d::create_node_typed,
        ),
        OP_SCENE3D_CREATE_NODE => {
            decode_call::<osb_api::scene_ops::Node3dCreateRequest>(request, |request| {
                crate::scene_ops::node3d_create_typed(request)
            })
        }
        OP_OBJECT3D_ADD_CHILD => {
            decode_call::<osb_api::scene_ops::Node3dAddChildRequest>(request, |request| {
                crate::scene_ops::node3d_add_child_typed(request)
            })
        }
        OP_OBJECT3D_ADD_CHILDREN => {
            decode_call::<osb_api::scene_ops::Node3dAddChildrenRequest>(request, |request| {
                crate::scene_ops::node3d_add_children_typed(request)
            })
        }
        OP_OBJECT3D_STATE_AT => {
            decode_call::<osb_api::scene_ops::Object3dStateRequest>(request, |request| {
                crate::scene_ops::object3d_state_at_typed(request)
            })
        }
        OP_CAMERA3D_STATE_AT => {
            decode_call::<osb_api::scene_ops::Camera3dStateRequest>(request, |request| {
                crate::scene_ops::camera3d_state_at_typed(request)
            })
        }
        OP_CAMERA3D_TO_SCREEN_SPACE => decode_call::<
            osb_api::scene_ops::Camera3dToScreenSpaceRequest,
        >(request, |request| {
            crate::scene_ops::camera3d_to_screen_space_typed(request)
        }),
        OP_CAMERA3D_LINEARIZE_Z => decode_call::<
            osb_api::scene_ops::Camera3dLinearizeZRequest,
        >(request, |request| {
            crate::scene_ops::camera3d_linearize_z_typed(request)
        }),
        OP_OBJECT2D_ADD_CHILD => {
            decode_call::<osb_api::scene_ops::Node2dAddChildRequest>(request, |request| {
                crate::scene_ops::node2d_add_child_typed(request)
            })
        }
        OP_OBJECT2D_ADD_CHILDREN => {
            decode_call::<osb_api::scene_ops::Node2dAddChildrenRequest>(request, |request| {
                crate::scene_ops::node2d_add_children_typed(request)
            })
        }
        OP_OBJECT2D_STATE_AT => {
            decode_call::<osb_api::scene_ops::Object2dStateRequest>(request, |request| {
                crate::scene_ops::object2d_state_at_typed(request)
            })
        }
        OP_CAMERA2D_STATE_AT => {
            decode_call::<osb_api::scene_ops::Camera2dStateRequest>(request, |request| {
                crate::scene_ops::camera2d_state_at_typed(request)
            })
        }
        OP_SCENE2D_ADD_TIMELINE => {
            decode_call::<osb_api::world::Scene2dAddTimelineRequest>(request, |request| {
                crate::world_ops::scene2d_add_timeline_typed(request)
            })
        }
        OP_SCENE3D_ADD_TIMELINE => {
            decode_call::<osb_api::world::Scene3dAddTimelineRequest>(request, |request| {
                crate::world_ops::scene3d_add_timeline_typed(request)
            })
        }
        OP_WORLD2D_CREATE => {
            decode_call::<osb_api::world::WorldCreateRequest>(request, |request| {
                crate::world_ops::world_create_with_typed(
                    request,
                    Some(osb_api::scene_ops::DimensionKind::TwoD),
                )
            })
        }
        OP_WORLD3D_CREATE => {
            decode_call::<osb_api::world::WorldCreateRequest>(request, |request| {
                crate::world_ops::world_create_with_typed(
                    request,
                    Some(osb_api::scene_ops::DimensionKind::ThreeD),
                )
            })
        }
        OP_GENERATOR_CREATE_WORLD => {
            decode_call::<osb_api::world::WorldCreateRequest>(
                request,
                crate::world_ops::world_create_typed,
            )
        }
        OP_WORLD_ADD_SCENE => {
            decode_call::<osb_api::world::WorldAddSceneRequest>(
                request,
                crate::world_ops::world_add_scene_typed,
            )
        }
        OP_WORLD_ADD_CAMERA => {
            decode_call::<osb_api::world::WorldAddCameraRequest>(
                request,
                crate::world_ops::world_add_camera_typed,
            )
        }
        OP_WORLD_ADD_TIMELINE => {
            decode_call::<osb_api::world::WorldAddTimelineRequest>(
                request,
                crate::world_ops::world_add_timeline_typed,
            )
        }
        OP_WORLD_ACTIVE_CAMERA => {
            decode_call::<osb_api::world::WorldTimeRequest>(
                request,
                crate::world_ops::world_active_camera_typed,
            )
        }
        OP_WORLD_ACTIVE_SCENE => {
            decode_call::<osb_api::world::WorldTimeRequest>(
                request,
                crate::world_ops::world_active_scene_typed,
            )
        }
        OP_WORLD_ACTIVE_TIMELINE => {
            decode_call::<osb_api::world::WorldTimeRequest>(
                request,
                crate::world_ops::world_active_timeline_typed,
            )
        }
        OP_WORLD_GENERATE => {
            decode_call::<osb_api::world::WorldGenerateRequest>(
                request,
                crate::world_ops::world_generate_typed,
            )
        }
        OP_WORLD_SPACE => {
            decode_call::<osb_api::world::WorldRequest>(request, crate::world_ops::world_space_typed)
        }
        OP_WORLD_TIME_RANGE => {
            decode_call::<osb_api::world::WorldRequest>(
                request,
                crate::world_ops::world_time_range_op_typed,
            )
        }
        OP_CAMERA2D_DOF_AT => {
            decode_call::<osb_api::runtime_objects::Camera2dDistanceRequest>(
                request,
                crate::world_ops::camera2d_dof_at_typed,
            )
        }
        OP_CAMERA2D_LOD_AT => {
            decode_call::<osb_api::runtime_objects::Camera2dDistanceRequest>(
                request,
                crate::world_ops::camera2d_lod_at_typed,
            )
        }
        OP_CAMERA3D_DOF_AT => {
            decode_call::<osb_api::runtime_objects::Camera3dDistanceRequest>(
                request,
                crate::world_ops::camera3d_dof_at_typed,
            )
        }
        OP_CAMERA3D_LOD_AT => {
            decode_call::<osb_api::runtime_objects::Camera3dDistanceRequest>(
                request,
                crate::world_ops::camera3d_lod_at_typed,
            )
        }
        OP_TIMELINE_CONTEXT_CREATE => {
            decode_call::<osb_api::world::TimelineContextCreateRequest>(
                request,
                crate::world_ops::timeline_create_typed,
            )
        }
        OP_TIMELINE_CONTEXT_ADD_SCENE => {
            decode_call::<osb_api::world::TimelineContextAddSceneRequest>(
                request,
                crate::world_ops::timeline_add_scene_typed,
            )
        }
        OP_TIMELINE_CONTEXT_ASSIGN_MAPSET => {
            decode_call::<osb_api::world::TimelineContextAssignMapsetRequest>(
                request,
                crate::world_ops::timeline_assign_mapset_typed,
            )
        }
        OP_TIMELINE_CONTEXT_ASSIGN_DIFFICULTY => {
            decode_call::<osb_api::world::TimelineContextAssignDifficultyRequest>(
                request,
                crate::world_ops::timeline_assign_difficulty_typed,
            )
        }
        OP_TIMELINE_CONTEXT_SELECT_MAPSET => {
            decode_call::<osb_api::world::TimelineContextSelectMapsetRequest>(
                request,
                crate::world_ops::timeline_select_mapset_typed,
            )
        }
        OP_TIMELINE_CONTEXT_SELECT_DIFFICULTY => {
            decode_call::<osb_api::world::TimelineContextSelectDifficultyRequest>(
                request,
                crate::world_ops::timeline_select_difficulty_typed,
            )
        }
        OP_TIMELINE_CONTEXT_ACTIVE_BEATMAP => {
            decode_call::<osb_api::world::TimelineContextRequest>(
                request,
                crate::world_ops::timeline_active_beatmap_typed,
            )
        }
        OP_TIMELINE_CONTEXT_CONTEXT_INFO => {
            decode_call::<osb_api::world::TimelineContextTimeRequest>(
                request,
                crate::world_ops::timeline_context_info_typed,
            )
        }
        OP_GENERATOR_CREATE_TIMELINE => {
            decode_call::<osb_api::world::GeneratorTimelineCreateRequest>(
                request,
                crate::world_ops::generator_create_timeline_typed,
            )
        }
        OP_GENERATOR_SELECT_TIMELINE => crate::world_ops::generator_select_timeline_op(),
        OP_GENERATOR_ACTIVE_TIMELINE => crate::world_ops::generator_active_timeline_op(),
        OP_GENERATOR_WORLD => crate::world_ops::generator_world_stateless_op(),
        OP_GENERATOR_SCENES => crate::world_ops::generator_scenes_stateless_op(),
        OP_GENERATOR_ASSIGN_MAPSET => {
            decode_call::<osb_api::world::GeneratorAssignMapsetRequest>(
                request,
                crate::world_ops::generator_assign_mapset_typed,
            )
        }
        OP_GENERATOR_ASSIGN_DIFFICULTY => {
            decode_call::<osb_api::world::GeneratorAssignDifficultyRequest>(
                request,
                crate::world_ops::generator_assign_difficulty_typed,
            )
        }
        OP_GENERATOR_SELECT_MAPSET => {
            decode_call::<osb_api::world::GeneratorSelectMapsetRequest>(
                request,
                crate::world_ops::generator_select_mapset_typed,
            )
        }
        OP_GENERATOR_SELECT_DIFFICULTY => {
            decode_call::<osb_api::world::GeneratorSelectDifficultyRequest>(
                request,
                crate::world_ops::generator_select_difficulty_typed,
            )
        }
        OP_GENERATOR_ACTIVE_CONTEXT => {
            decode_call::<osb_api::world::GeneratorTimelineInfoRequest>(
                request,
                crate::world_ops::generator_active_context_typed,
            )
        }
        OP_LAYER2D_CREATE_LINE => {
            decode_call::<osb_api::layers::Layer2dLineCreateRequest>(
                request,
                crate::scene_ops::layer2d_create_line_typed,
            )
        }
        OP_LAYER2D_CREATE_TRIANGLE => {
            decode_call::<osb_api::layers::Layer2dTriangleCreateRequest>(
                request,
                crate::scene_ops::layer2d_create_triangle_typed,
            )
        }
        OP_LAYER2D_CREATE_MESH => {
            decode_call::<osb_api::layers::Layer2dMeshCreateRequest>(
                request,
                crate::scene_ops::layer2d_create_mesh_typed,
            )
        }
        OP_LAYER3D_CREATE_LINE => {
            decode_call::<osb_api::layers::Layer3dLineCreateRequest>(
                request,
                crate::scene_ops::layer3d_create_line_typed,
            )
        }
        OP_LAYER3D_CREATE_LINE_EX => {
            decode_call::<osb_api::layers::Layer3dLineExCreateRequest>(
                request,
                crate::scene_ops::layer3d_create_line_ex_typed,
            )
        }
        OP_LAYER3D_CREATE_TRIANGLE => {
            decode_call::<osb_api::layers::Layer3dTriangleCreateRequest>(
                request,
                crate::scene_ops::layer3d_create_triangle_typed,
            )
        }
        OP_LAYER3D_CREATE_MESH => {
            decode_call::<osb_api::layers::Layer3dMeshCreateRequest>(
                request,
                crate::scene_ops::layer3d_create_mesh_typed,
            )
        }
        OP_GENERATOR_CREATE_WORLD2D => {
            decode_call::<osb_api::world::WorldCreateRequest>(request, |request| {
                crate::world_ops::world_create_with_typed(
                    request,
                    Some(osb_api::scene_ops::DimensionKind::TwoD),
                )
            })
        }
        OP_PARSING_PARSE_OBJ => {
            decode_call::<osb_api::object3d::ParseObjRequest>(
                request,
                crate::object3d_ops::parse_obj_typed,
            )
        }
        OP_PARSING_PARSE_STL => {
            decode_call::<osb_api::object3d::ParseBytesRequest>(
                request,
                crate::object3d_ops::parse_stl_typed,
            )
        }
        OP_PARSING_PARSE_GLTF => {
            decode_call::<osb_api::object3d::ParseBytesRequest>(
                request,
                crate::object3d_ops::parse_gltf_typed,
            )
        }
        OP_ORIENTATION_RESOLVE => {
            decode_call::<osb_api::object3d::OrientationResolveRequest>(
                request,
                crate::object3d_ops::orientation_resolve_typed,
            )
        }
        OP_LOOP_DETECT => {
            decode_call::<osb_api::object3d::LoopDetectRequest>(
                request,
                crate::object3d_ops::loop_detect_typed,
            )
        }
        OP_SUBDIVISION_SPRITE => {
            decode_call::<osb_api::object3d::SubdivisionRequest>(
                request,
                crate::object3d_ops::subdivision_sprite_typed,
            )
        }
        OP_PROCEDURAL_GENERATE => {
            decode_call::<osb_api::object3d::SpriteGenerateRequest>(
                request,
                crate::object3d_ops::procedural_generate_typed,
            )
        }
        OP_TEXT_LAYOUT => {
            decode_call::<osb_api::object3d::TextLayoutRequest>(
                request,
                crate::object3d_ops::text_layout_typed,
            )
        }
        OP_TEXT_PLANE => {
            decode_call::<osb_api::object3d::TextLayoutRequest>(
                request,
                crate::object3d_ops::text_plane_typed,
            )
        }
        OP_GENERATOR_CREATE_SCENE2D => {
            decode_call::<osb_api::scene_ops::SceneCreateRequest>(
                request,
                crate::scene_ops::generator_create_scene2d_typed,
            )
        }
        OP_GENERATOR_CREATE_SCENE3D => {
            decode_call::<osb_api::scene_ops::SceneCreateRequest>(
                request,
                crate::scene_ops::generator_create_scene3d_typed,
            )
        }
        OP_GENERATOR_GENERATE_SCENE => {
            decode_call::<osb_api::scene_ops::SceneGenerateRequest>(
                request,
                crate::scene_ops::generator_generate_scene_typed,
            )
        }
        OP_GENERATOR_CREATE_NODE2D => {
            decode_call::<osb_api::scene_ops::Node2dCreateRequest>(
                request,
                crate::scene_ops::generator_create_node2d_typed,
            )
        }
        OP_GENERATOR_CREATE_NODE3D => {
            decode_call::<osb_api::scene_ops::Node3dCreateRequest>(
                request,
                crate::scene_ops::generator_create_node3d_typed,
            )
        }
        OP_GENERATOR_CREATE_CAMERA2D => {
            decode_call::<osb_api::scene_ops::GeneratorCamera2dCreateRequest>(
                request,
                crate::scene_ops::generator_create_camera2d_typed,
            )
        }
        OP_GENERATOR_CREATE_CAMERA3D => {
            decode_call::<osb_api::scene_ops::GeneratorCamera3dCreateRequest>(
                request,
                crate::scene_ops::generator_create_camera3d_typed,
            )
        }
        OP_LAYER2D_CREATE_SPRITE | OP_LAYER2D_CREATE_ANIMATION => decode_call::<
            osb_api::layers::Layer2dSpriteCreateRequest,
        >(request, crate::scene_ops::layer2d_create_sprite_typed),
        OP_GENERATOR_CREATE_WORLD3D => {
            decode_call::<osb_api::world::WorldCreateRequest>(request, |request| {
                crate::world_ops::world_create_with_typed(
                    request,
                    Some(osb_api::scene_ops::DimensionKind::ThreeD),
                )
            })
        }
        OP_LAYER3D_CREATE_SPRITE | OP_LAYER3D_CREATE_ANIMATION => decode_call::<
            osb_api::layers::Layer3dSpriteCreateRequest,
        >(request, crate::scene_ops::layer3d_create_sprite_typed),
        OP_EASING_STRETCH_EASING => decode_call::<osb_api::helper::EasingStretchEasingRequest>(
            request,
            crate::helpers::easing_stretch_typed,
        ),
        OP_EASING_AMPLIFY_EASING => decode_call::<osb_api::helper::EasingAmplifyEasingRequest>(
            request,
            crate::helpers::easing_amplify_typed,
        ),
        OP_EASING_REVERSE_EASING => decode_call::<osb_api::helper::EasingReverseEasingRequest>(
            request,
            crate::helpers::easing_reverse_typed,
        ),
        OP_EASING_MIRROR_EASING => decode_call::<osb_api::helper::EasingMirrorEasingRequest>(
            request,
            crate::helpers::easing_mirror_typed,
        ),
        OP_EASING_PING_PONG_EASING => decode_call::<
            osb_api::helper::EasingPingPongEasingRequest,
        >(request, crate::helpers::easing_ping_pong_typed),
        OP_EASING_REPEAT_EASING => decode_call::<osb_api::helper::EasingRepeatEasingRequest>(
            request,
            crate::helpers::easing_repeat_typed,
        ),
        OP_EASING_COMPOSE_EASING => decode_call::<osb_api::helper::EasingComposeEasingRequest>(
            request,
            crate::helpers::easing_compose_typed,
        ),
        OP_EASING_BLEND_EASING => decode_call::<osb_api::helper::EasingBlendEasingRequest>(
            request,
            crate::helpers::easing_blend_typed,
        ),
        OP_EASING_BEZIER_VALUE => decode_call::<osb_api::helper::EasingBezierValueRequest>(
            request,
            crate::helpers::easing_bezier_value_typed,
        ),
        OP_EASING_AMPLIFY_BEZIER => decode_call::<osb_api::helper::EasingAmplifyBezierRequest>(
            request,
            crate::helpers::easing_amplify_bezier_typed,
        ),
        OP_EASING_SAMPLE_EASING => decode_call::<osb_api::helper::EasingSampleEasingRequest>(
            request,
            crate::helpers::easing_sample_typed,
        ),
        OP_EASING_SAMPLE_BEZIER => decode_call::<osb_api::helper::EasingSampleBezierRequest>(
            request,
            crate::helpers::easing_sample_bezier_typed,
        ),
        OP_EASING_STAGGER_EASING => decode_call::<osb_api::helper::EasingStaggerEasingRequest>(
            request,
            crate::helpers::easing_stagger_typed,
        ),
        OP_EASING_REMAP_EASING => decode_call::<osb_api::helper::EasingRemapEasingRequest>(
            request,
            crate::helpers::easing_remap_typed,
        ),
        OP_ORIGIN_GET_ORIGIN_VECTOR => decode_call::<
            osb_api::helper::OriginGetOriginVectorRequest,
        >(request, crate::helpers::origin_get_origin_vector_typed),
        OP_ORIGIN_RESOLVE_ANCHOR => decode_call::<
            osb_api::helper::OriginResolveAnchorRequest,
        >(request, crate::helpers::origin_resolve_anchor_typed),
        OP_ORIGIN_RESOLVE_ANCHOR3D => decode_call::<
            osb_api::helper::OriginResolveAnchor3dRequest,
        >(request, crate::helpers::origin_resolve_anchor3d_typed),
        OP_ORIGIN_IN_SCREEN_BOUNDS => decode_call::<
            osb_api::helper::OriginInScreenBoundsRequest,
        >(request, crate::helpers::origin_in_screen_bounds_typed),
        OP_TIMELINE_NEW => decode_call::<osb_api::helper::TimelineNewRequest>(
            request,
            crate::helpers::timeline_new_typed,
        ),
        OP_TIMELINE_DURATION => decode_call::<osb_api::helper::TimelineDurationRequest>(
            request,
            crate::helpers::timeline_duration_typed,
        ),
        OP_TIMELINE_TIME_RANGE => decode_call::<osb_api::helper::TimelineTimeRangeRequest>(
            request,
            crate::helpers::timeline_time_range_typed,
        ),
        OP_TIMELINE_SHIFT => decode_call::<osb_api::helper::TimelineShiftRequest>(
            request,
            crate::helpers::timeline_shift_typed,
        ),
        OP_TIMELINE_SCALE => decode_call::<osb_api::helper::TimelineScaleRequest>(
            request,
            crate::helpers::timeline_scale_typed,
        ),
        OP_TIMELINE_REVERSE => decode_call::<osb_api::helper::TimelineReverseRequest>(
            request,
            crate::helpers::timeline_reverse_typed,
        ),
        OP_TIMELINE_REPEAT => decode_call::<osb_api::helper::TimelineRepeatRequest>(
            request,
            crate::helpers::timeline_repeat_typed,
        ),
        OP_TIMELINE_STAGGER => decode_call::<osb_api::helper::TimelineStaggerRequest>(
            request,
            crate::helpers::timeline_stagger_typed,
        ),
        OP_TIMELINE_SLICE => decode_call::<osb_api::helper::TimelineSliceRequest>(
            request,
            crate::helpers::timeline_slice_typed,
        ),
        OP_TIMELINE_FLUSH => decode_call::<osb_api::helper::TimelineFlushRequest>(
            request,
            crate::helpers::timeline_flush_typed,
        ),
        OP_TIMELINE_MERGE => decode_call::<osb_api::helper::TimelineMergeRequest>(
            request,
            crate::helpers::timeline_merge_typed,
        ),
        OP_TIMELINE_ADD => decode_call::<osb_api::helper::TimelineAddRequest>(
            request,
            crate::helpers::timeline_add_typed,
        ),
        OP_TIMELINE_GROUP => decode_call::<osb_api::helper::TimelineGroupRequest>(
            request,
            crate::helpers::timeline_group_typed,
        ),
        OP_TIMELINE_ALL_CLIPS => decode_call::<osb_api::helper::TimelineAllClipsRequest>(
            request,
            crate::helpers::timeline_all_clips_typed,
        ),
        OP_TIMELINE_CHILD_COUNT => decode_call::<osb_api::helper::TimelineChildCountRequest>(
            request,
            crate::helpers::timeline_child_count_typed,
        ),
        OP_TIMELINE_CLIP_COUNT => decode_call::<osb_api::helper::TimelineClipCountRequest>(
            request,
            crate::helpers::timeline_clip_count_typed,
        ),
        OP_COLOR_LIGHTEN => decode_call::<osb_api::helper::ColorLightenRequest>(
            request,
            crate::helpers::color_lighten_typed,
        ),
        OP_COLOR_DARKEN => decode_call::<osb_api::helper::ColorDarkenRequest>(
            request,
            crate::helpers::color_darken_typed,
        ),
        OP_COLOR_SATURATE => decode_call::<osb_api::helper::ColorSaturateRequest>(
            request,
            crate::helpers::color_saturate_typed,
        ),
        OP_COLOR_DESATURATE => decode_call::<osb_api::helper::ColorDesaturateRequest>(
            request,
            crate::helpers::color_desaturate_typed,
        ),
        OP_COLOR_ADJUST_HUE => decode_call::<osb_api::helper::ColorAdjustHueRequest>(
            request,
            crate::helpers::color_adjust_hue_typed,
        ),
        OP_COLOR_ROTATE_HUE => decode_call::<osb_api::helper::ColorRotateHueRequest>(
            request,
            crate::helpers::color_rotate_hue_typed,
        ),
        OP_COLOR_COMPLEMENT => decode_call::<osb_api::helper::ColorComplementRequest>(
            request,
            crate::helpers::color_complement_typed,
        ),
        OP_COLOR_GRAYSCALE => decode_call::<osb_api::helper::ColorGrayscaleRequest>(
            request,
            crate::helpers::color_grayscale_typed,
        ),
        OP_COLOR_INVERT => decode_call::<osb_api::helper::ColorInvertRequest>(
            request,
            crate::helpers::color_invert_typed,
        ),
        OP_COLOR_MIX => decode_call::<osb_api::helper::ColorMixRequest>(
            request,
            crate::helpers::color_mix_typed,
        ),
        OP_COLOR_TINT => decode_call::<osb_api::helper::ColorTintRequest>(
            request,
            crate::helpers::color_tint_typed,
        ),
        OP_COLOR_SHADE => decode_call::<osb_api::helper::ColorShadeRequest>(
            request,
            crate::helpers::color_shade_typed,
        ),
        OP_COLOR_OPACIFY => decode_call::<osb_api::helper::ColorOpacifyRequest>(
            request,
            crate::helpers::color_opacify_typed,
        ),
        OP_COLOR_FADE_IN => decode_call::<osb_api::helper::ColorFadeInRequest>(
            request,
            crate::helpers::color_fade_in_typed,
        ),
        OP_COLOR_TRANSPARENTIZE => decode_call::<osb_api::helper::ColorTransparentizeRequest>(
            request,
            crate::helpers::color_transparentize_typed,
        ),
        OP_COLOR_FADE_OUT => decode_call::<osb_api::helper::ColorFadeOutRequest>(
            request,
            crate::helpers::color_fade_out_typed,
        ),
        OP_COLOR_WITH_ALPHA => decode_call::<osb_api::helper::ColorWithAlphaRequest>(
            request,
            crate::helpers::color_with_alpha_typed,
        ),
        OP_COLOR_FADE => decode_call::<osb_api::helper::ColorFadeRequest>(
            request,
            crate::helpers::color_fade_typed,
        ),
        OP_COLOR_SET_COMPONENT => decode_call::<osb_api::helper::ColorSetComponentRequest>(
            request,
            crate::helpers::color_set_component_typed,
        ),
        OP_COLOR_TO_SPACE => decode_call::<osb_api::helper::ColorToSpaceRequest>(
            request,
            crate::helpers::color_to_space_typed,
        ),
        OP_COLOR_FROM_SPACE => decode_call::<osb_api::helper::ColorFromSpaceRequest>(
            request,
            crate::helpers::color_from_space_typed,
        ),
        OP_COLOR_OFFSET => decode_call::<osb_api::helper::ColorOffsetRequest>(
            request,
            crate::helpers::color_offset_typed,
        ),
        OP_COLOR_SCALE => decode_call::<osb_api::helper::ColorScaleRequest>(
            request,
            crate::helpers::color_scale_typed,
        ),
        OP_COLOR_RANDOMIZE => decode_call::<osb_api::helper::ColorRandomizeRequest>(
            request,
            crate::helpers::color_randomize_typed,
        ),
        OP_COLOR_APPLY => decode_call::<osb_api::helper::ColorApplyRequest>(
            request,
            crate::helpers::color_apply_typed,
        ),
        OP_COLOR_GRADIENT => decode_call::<osb_api::helper::ColorGradientRequest>(
            request,
            crate::helpers::color_gradient_typed,
        ),
        OP_COLOR_GRADIENT_CHANNEL => decode_call::<osb_api::helper::ColorGradientChannelRequest>(
            request,
            crate::helpers::color_gradient_channel_typed,
        ),
        OP_COLOR_OFFSET_CHANNEL => decode_call::<osb_api::helper::ColorOffsetChannelRequest>(
            request,
            crate::helpers::color_offset_channel_typed,
        ),
        OP_COLOR_SCALE_CHANNEL => decode_call::<osb_api::helper::ColorScaleChannelRequest>(
            request,
            crate::helpers::color_scale_channel_typed,
        ),
        OP_COLOR_RANDOMIZE_CHANNEL => {
            decode_call::<osb_api::helper::ColorRandomizeChannelRequest>(
                request,
                crate::helpers::color_randomize_channel_typed,
            )
        }
        OP_COLOR_APPLY_CHANNEL => decode_call::<osb_api::helper::ColorApplyChannelRequest>(
            request,
            crate::helpers::color_apply_channel_typed,
        ),
        OP_COLOR_FROM_HSL => decode_call::<osb_api::ColorFromHslRequest>(
            request,
            crate::helpers::color_from_hsl_typed,
        ),
        OP_COLOR_FROM_HSB => decode_call::<osb_api::ColorFromHsbRequest>(
            request,
            crate::helpers::color_from_hsb_typed,
        ),
        OP_COLOR_TO_HSL => decode_call::<osb_api::ColorToHslRequest>(
            request,
            crate::helpers::color_to_hsl_typed,
        ),
        OP_COLOR_LERP => decode_call::<osb_api::ColorLerpRequest>(
            request,
            crate::helpers::color_lerp_typed,
        ),
        OP_COLOR_MULTIPLY_RGB => decode_call::<osb_api::ColorMultiplyRgbRequest>(
            request,
            crate::helpers::color_multiply_rgb_typed,
        ),
        OP_COLOR_TO_RGBA8 => decode_call::<osb_api::ColorToRgba8Request>(
            request,
            crate::helpers::color_to_rgba8_typed,
        ),
        OP_COLOR_NAMED => decode_call::<osb_api::ColorNamedRequest>(
            request,
            crate::helpers::color_named_typed,
        ),
        OP_COMMAND_SELECT_COMMANDS => decode_call::<osb_api::helper::CommandSelectCommandsRequest>(
            request,
            crate::helpers::command_select_typed,
        ),
        OP_COMMAND_SHIFT_COMMANDS => decode_call::<osb_api::helper::CommandShiftCommandsRequest>(
            request,
            crate::helpers::command_shift_typed,
        ),
        OP_COMMAND_SCALE_COMMANDS => decode_call::<osb_api::helper::CommandScaleCommandsRequest>(
            request,
            crate::helpers::command_scale_typed,
        ),
        OP_COMMAND_REVERSE_COMMANDS => decode_call::<
            osb_api::helper::CommandReverseCommandsRequest,
        >(request, crate::helpers::command_reverse_typed),
        OP_COMMAND_MERGE_COMMANDS => decode_call::<osb_api::helper::CommandMergeCommandsRequest>(
            request,
            crate::helpers::command_merge_typed,
        ),
        OP_COMMAND_SPLIT_COMMANDS => decode_call::<osb_api::helper::CommandSplitCommandsRequest>(
            request,
            crate::helpers::command_split_typed,
        ),
        OP_COMMAND_FLATTEN_COMMANDS => decode_call::<
            osb_api::helper::CommandFlattenCommandsRequest,
        >(request, crate::helpers::command_flatten_typed),
        OP_COMMAND_RANDOMIZE_COMMANDS => decode_call::<
            osb_api::helper::CommandRandomizeCommandsRequest,
        >(request, crate::helpers::command_randomize_typed),
        OP_COMMAND_FILTER_COMMANDS => decode_call::<osb_api::helper::CommandFilterCommandsRequest>(
            request,
            crate::helpers::command_filter_typed,
        ),
        OP_COMMAND_REMOVE_COMMANDS => decode_call::<osb_api::helper::CommandRemoveCommandsRequest>(
            request,
            crate::helpers::command_remove_typed,
        ),
        OP_COMMAND_MAP_COMMANDS => decode_call::<osb_api::helper::CommandMapCommandsRequest>(
            request,
            crate::helpers::command_map_typed,
        ),
        OP_COMMAND_DUPLICATE_COMMANDS => decode_call::<
            osb_api::helper::CommandDuplicateCommandsRequest,
        >(request, crate::helpers::command_duplicate_typed),
        OP_COMMAND_ALIGN_COMMANDS => decode_call::<osb_api::helper::CommandAlignCommandsRequest>(
            request,
            crate::helpers::command_align_typed,
        ),
        OP_COMMAND_QUANTIZE_COMMANDS => decode_call::<
            osb_api::helper::CommandQuantizeCommandsRequest,
        >(request, crate::helpers::command_quantize_typed),
        OP_COMMAND_SET_EASING => decode_call::<osb_api::helper::CommandSetEasingRequest>(
            request,
            crate::helpers::command_set_easing_typed,
        ),
        OP_COMMAND_APPLY_EASING => decode_call::<osb_api::helper::CommandApplyEasingRequest>(
            request,
            crate::helpers::command_apply_easing_typed,
        ),
        OP_COMMAND_APPLY_BEZIER => decode_call::<osb_api::helper::CommandApplyBezierRequest>(
            request,
            crate::helpers::command_apply_bezier_typed,
        ),
        OP_KEYFRAME_STAGGER => decode_call::<osb_api::helper::KeyframeStaggerRequest>(
            request,
            crate::helpers::keyframe_stagger_typed,
        ),
        OP_KEYFRAME_PULSE => decode_call::<osb_api::helper::KeyframePulseRequest>(
            request,
            crate::helpers::keyframe_pulse_typed,
        ),
        OP_KEYFRAME_SCATTER => decode_call::<osb_api::helper::KeyframeScatterRequest>(
            request,
            crate::helpers::keyframe_scatter_typed,
        ),
        OP_KEYFRAME_FLATTEN => decode_call::<osb_api::helper::KeyframeFlattenRequest>(
            request,
            crate::helpers::keyframe_flatten_typed,
        ),
        OP_KEYFRAME_SCALE_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeScaleKeyframesRequest,
        >(request, crate::helpers::keyframe_scale_typed),
        OP_KEYFRAME_OFFSET_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeOffsetKeyframesRequest,
        >(request, crate::helpers::keyframe_offset_typed),
        OP_KEYFRAME_MIRROR => decode_call::<osb_api::helper::KeyframeMirrorRequest>(
            request,
            crate::helpers::keyframe_mirror_typed,
        ),
        OP_KEYFRAME_RANDOMIZE => decode_call::<osb_api::helper::KeyframeRandomizeRequest>(
            request,
            crate::helpers::keyframe_randomize_typed,
        ),
        OP_KEYFRAME_REVERSE_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeReverseKeyframesRequest,
        >(request, crate::helpers::keyframe_reverse_typed),
        OP_KEYFRAME_REPEAT_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeRepeatKeyframesRequest,
        >(request, crate::helpers::keyframe_repeat_typed),
        OP_KEYFRAME_LOOP_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeLoopKeyframesRequest,
        >(request, crate::helpers::keyframe_loop_typed),
        OP_KEYFRAME_RESAMPLE_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeResampleKeyframesRequest,
        >(request, crate::helpers::keyframe_resample_typed),
        OP_KEYFRAME_SMOOTH_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeSmoothKeyframesRequest,
        >(request, crate::helpers::keyframe_smooth_typed),
        OP_KEYFRAME_SIMPLIFY_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeSimplifyKeyframesRequest,
        >(request, crate::helpers::keyframe_simplify_typed),
        OP_KEYFRAME_ALIGN_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeAlignKeyframesRequest,
        >(request, crate::helpers::keyframe_align_typed),
        OP_KEYFRAME_EASE_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeEaseKeyframesRequest,
        >(request, crate::helpers::keyframe_ease_typed),
        OP_KEYFRAME_MERGE_KEYFRAMES => decode_call::<
            osb_api::helper::KeyframeMergeKeyframesRequest,
        >(request, crate::helpers::keyframe_merge_typed),
        OP_STORYBOARD_FIELD_GET_SIZE_COMPACT => {
            to_json(&osb_runtime::common::StoryboardField::SIZE_COMPACT)
        }
        OP_STORYBOARD_FIELD_GET_SIZE_WIDESCREEN => {
            to_json(&osb_runtime::common::StoryboardField::SIZE_WIDESCREEN)
        }
        OP_STORYBOARD_FIELD_GET_BOUNDS_COMPACT => {
            to_json(&osb_runtime::common::StoryboardField::BOUNDS_COMPACT)
        }
        OP_STORYBOARD_FIELD_GET_BOUNDS_WIDESCREEN => {
            to_json(&osb_runtime::common::StoryboardField::BOUNDS_WIDESCREEN)
        }
        OP_OSU_PLAYFIELD_GET_SIZE => to_json(&osb_runtime::common::OsuPlayfield::SIZE),
        OP_OSU_PLAYFIELD_GET_CENTRE => to_json(&osb_runtime::common::OsuPlayfield::CENTRE),
        OP_OSU_PLAYFIELD_GET_PLAYFIELD_CENTRE => {
            to_json(&osb_runtime::common::OsuPlayfield::PLAYFIELD_CENTRE)
        }
        OP_OSU_PLAYFIELD_GET_OBJECT_RADIUS => to_json(&ScalarResult {
            value: osb_runtime::common::OsuPlayfield::OBJECT_RADIUS,
        }),
        OP_OSU_PLAYFIELD_GET_STORYBOARD_SIZE => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_SIZE)
        }
        OP_OSU_PLAYFIELD_GET_STORYBOARD_WIDESCREEN_SIZE => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_WIDESCREEN_SIZE)
        }
        OP_OSU_PLAYFIELD_GET_STORYBOARD_OFFSET => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_OFFSET)
        }
        OP_OSU_PLAYFIELD_GET_STORYBOARD_BOUNDS => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_BOUNDS)
        }
        OP_OSU_PLAYFIELD_GET_STORYBOARD_WIDESCREEN_BOUNDS => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS)
        }
        OP_OSU_PLAYFIELD_GET_HITOBJECT_STACKING_OFFSET => to_json(&ScalarResult {
            value: osb_runtime::common::OsuPlayfield::HITOBJECT_STACKING_OFFSET,
        }),
        OP_GENERATOR_CREATE_AUDIO => to_json(&osb_api::response::OkResult { ok: true }),
        OP_GENERATOR_BPM_AT => to_json(&ScalarResult { value: 0.0 }),
        OP_GENERATOR_BEAT_DURATION_AT => to_json(&ScalarResult { value: 0.0 }),
        OP_HELPERS_CALL | OP_HELPERS_KEYFRAMES => decode_call::<osb_api::helper::HelperRequest>(
            request,
            crate::helpers::helper_request,
        ),
        OP_HELPERS_COMMANDS => decode_call::<osb_api::helper::HelperRequest>(
            request,
            crate::helpers::storyboard_helper_request,
        ),
        OP_KEYFRAME_CALL => decode_call::<osb_api::helper::HelperRequest>(request, |request| {
            crate::helpers::namespace_helper_request(request, "keyframe")
        }),
        OP_TIMELINE_CALL => decode_call::<osb_api::helper::HelperRequest>(request, |request| {
            crate::helpers::namespace_helper_request(request, "timeline")
        }),
        OP_COLOR_CALL => decode_call::<osb_api::helper::HelperRequest>(request, |request| {
            crate::helpers::namespace_helper_request(request, "color")
        }),
        OP_COMMAND_CALL => decode_call::<osb_api::helper::HelperRequest>(request, |request| {
            crate::helpers::namespace_helper_request(request, "command")
        }),
        OP_ORIGIN_CALL => decode_call::<osb_api::helper::HelperRequest>(request, |request| {
            crate::helpers::namespace_helper_request(request, "origin")
        }),
        OP_EASING_CALL => decode_call::<osb_api::helper::HelperRequest>(request, |request| {
            crate::helpers::namespace_helper_request(request, "easing")
        }),
        _ => {
            return crate::math_ops::typed_dispatch(op_id, request)
                .or_else(|| super::runtime_typed::dispatch(op_id, request))
        }
    })
}

