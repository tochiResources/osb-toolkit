use super::*;
struct NullHost;

impl ExprHost for NullHost {}

fn eval(source: &str) -> ExprResult<Value> {
    let ctx = ExprContext::default();
    let mut host = NullHost;
    evaluate(source, &ctx, &mut host, &ExprLimits::default())
}

fn eval_number(source: &str) -> f64 {
    eval(source).unwrap().to_number()
}

#[test]
fn evaluates_js_subset_arrays_objects_control_flow_and_functions() {
    assert_eq!(eval_number("1 + 2 * 3"), 7.0);
    assert_eq!(eval_number("2 ** 3 ** 2"), 512.0);
    assert_eq!(eval_number("(1 + 2) * 3"), 9.0);
    assert_eq!(eval("'a' + 1").unwrap(), Value::String("a1".into()));
    assert_eq!(eval("!false && true").unwrap(), Value::Bool(true));
    assert_eq!(eval("null ?? 4").unwrap(), Value::Number(4.0));
    assert_eq!(eval("true ? 1 : 2").unwrap(), Value::Number(1.0));
    assert_eq!(
        eval("[1, 2] + [3, 4]").unwrap(),
        Value::Array(vec![Value::Number(4.0), Value::Number(6.0)])
    );
    assert_eq!(
        eval("[1, 2, 3] * 2").unwrap(),
        Value::Array(vec![
            Value::Number(2.0),
            Value::Number(4.0),
            Value::Number(6.0)
        ])
    );
    assert_eq!(eval_number("[10, 20][1]"), 20.0);
    assert_eq!(eval("[1, 2, 3].length").unwrap().to_number(), 3.0);
    assert_eq!(eval("'abc'.length").unwrap().to_number(), 3.0);
    assert_eq!(
        eval("['a', 'b'].join('-')").unwrap(),
        Value::String("a-b".into())
    );
    assert_eq!(
        eval("'Hello'.toUpperCase()").unwrap(),
        Value::String("HELLO".into())
    );
    assert_eq!(
        eval("var o = {a: 2, b: 3}; o.a + o.b;")
            .unwrap()
            .to_number(),
        5.0
    );
    assert_eq!(
        eval("var sum = 0; for (var i = 0; i < 10; i++) { sum += i; } sum + 1;")
            .unwrap()
            .to_number(),
        46.0
    );
    assert_eq!(
        eval("var i = 0; var out = []; while (i < 3) { out[i] = i * i; i++; } out[2];")
            .unwrap()
            .to_number(),
        4.0
    );
    assert_eq!(
        eval("function add(a, b) { return a + b; } add(2, 3);")
            .unwrap()
            .to_number(),
        5.0
    );
    assert_eq!(
        eval("function fact(n) { return n <= 1 ? 1 : n * fact(n - 1); } fact(6);")
            .unwrap()
            .to_number(),
        720.0
    );
    assert_eq!(
        eval("var keys = ''; for (var k in {a: 1, b: 2}) { keys += k; } keys;").unwrap(),
        Value::String("ab".into())
    );
}

#[test]
fn evaluates_builtin_math_vector_color_time_path_and_random_helpers() {
    assert!((eval_number("Math.sin(Math.PI / 2)") - 1.0).abs() < 1e-9);
    assert_eq!(eval_number("Math.max(1, 5, 3)"), 5.0);
    assert_eq!(eval_number("Math.floor(1.9)"), 1.0);
    assert_eq!(
        eval("add([1, 2], [3, 4])").unwrap(),
        Value::Array(vec![Value::Number(4.0), Value::Number(6.0)])
    );
    assert_eq!(
        eval("sub([1, 2, 3], 1)").unwrap(),
        Value::Array(vec![
            Value::Number(0.0),
            Value::Number(1.0),
            Value::Number(2.0)
        ])
    );
    assert_eq!(eval_number("dot([1, 2], [3, 4])"), 11.0);
    assert_eq!(eval_number("length([3, 4])"), 5.0);
    assert!((eval_number("length(normalize([3, 4]))") - 1.0).abs() < 1e-9);
    assert_eq!(eval_number("linear(0.5, 0, 1, 0, 10)"), 5.0);
    assert_eq!(eval_number("ease(0.5, 0, 1, 0, 10)"), 5.0);
    assert!((eval_number("ease(0.25, 0, 1, 0, 1)") - 0.15625).abs() < 1e-9);
    assert_eq!(eval_number("clamp(5, 0, 3)"), 3.0);
    assert_eq!(
        eval("clamp([-1, 2, 9], 0, 5)").unwrap(),
        Value::Array(vec![
            Value::Number(0.0),
            Value::Number(2.0),
            Value::Number(5.0)
        ])
    );
    let rgb = eval("hslToRgb(rgbToHsl([1, 0.5, 0]))").unwrap();
    let rgb = rgb.as_numeric_array().unwrap();
    assert!((rgb[0] - 1.0).abs() < 1e-6);
    assert!((rgb[1] - 0.5).abs() < 1e-6);
    assert!(rgb[2].abs() < 1e-6);
    assert_eq!(eval_number("timeToFrames(1, 30)"), 30.0);
    assert_eq!(eval_number("framesToTime(30, 30)"), 1.0);
    assert_eq!(
        eval("timeToTimecode(61.5, 30)").unwrap(),
        Value::String("00:01:01:15".into())
    );
    let path = eval("createPath([[0, 0], [10, 0]], [], [], false)").unwrap();
    assert_eq!(
        eval("pointsOnPath(createPath([[0, 0], [10, 0]], [], [], false), 3).length")
            .unwrap()
            .to_number(),
        3.0
    );
    assert!(
        eval("pointsOnPath(createPath([[0, 0], [10, 0]], [], [], false), 1)[0][0]")
            .unwrap()
            .to_number()
            .abs()
            < 1e-9
    );
    let _ = path;

    // Deterministic random helpers.
    let a = eval_number("seedRandom(5); random()");
    let b = eval_number("seedRandom(5); random()");
    assert_eq!(a, b);
    assert!((0.0..1.0).contains(&a));
    let seq = eval("seedRandom(5); [random(), random()];").unwrap();
    let seq2 = eval("seedRandom(5); [random(), random()];").unwrap();
    assert_eq!(seq, seq2);
    assert_ne!(
        eval_number("seedRandom(5); random()"),
        eval_number("seedRandom(6); random()")
    );
    assert_eq!(eval_number("noise(0.5)"), eval_number("noise(0.5)"));
    assert!((-1.0..=1.0).contains(&eval_number("noise(0.5)")));
    assert!((0.0..1.0).contains(&eval_number("random(0, 1)")));
    assert!((-2.0..=2.0).contains(&eval_number("gaussRandom()")));
    let wiggle =
        eval("seedRandom(1); var a = wiggle(2, 10, 2); var b = wiggle(2, 10, 2); a == b").unwrap();
    assert!(wiggle.truthy());
}

#[test]
fn enforces_budgets_depth_loops_errors_and_unsupported_features() {
    assert!(matches!(eval("while (true) {}"), Err(ExprError::LoopLimit)));
    assert!(matches!(
        eval("for (var i = 0; i < 999999; i++) {}"),
        Err(ExprError::LoopLimit)
    ));
    let limits = ExprLimits {
        max_fuel: 20,
        ..ExprLimits::default()
    };
    let mut host = NullHost;
    let result = evaluate(
        "var sum = 0; for (var i = 0; i < 10; i++) sum += i; sum;",
        &ExprContext::default(),
        &mut host,
        &limits,
    );
    assert!(matches!(result, Err(ExprError::Budget(_))));
    let deep = format!("{}1{}", "(".repeat(80), ")".repeat(80));
    assert!(matches!(eval(&deep), Err(ExprError::Parse { .. })));
    let limits = ExprLimits {
        max_call_depth: 3,
        ..ExprLimits::default()
    };
    let mut host = NullHost;
    let result = evaluate(
        "function f(n) { return n == 0 ? 0 : f(n - 1); } f(10);",
        &ExprContext::default(),
        &mut host,
        &limits,
    );
    assert!(matches!(result, Err(ExprError::CallDepth)));
    assert!(matches!(eval("eval('1')"), Err(ExprError::Unsupported(_))));
    assert!(matches!(
        eval("sampleImage([0, 0])"),
        Err(ExprError::Unsupported(_))
    ));
    assert!(matches!(
        eval("unknownIdentifier"),
        Err(ExprError::UnknownIdentifier(_))
    ));
    assert!(matches!(eval("1 +"), Err(ExprError::Parse { .. })));
    assert!(matches!(
        eval("'unterminated"),
        Err(ExprError::Parse { .. })
    ));
    assert!(matches!(eval("1 / / 2"), Err(ExprError::Parse { .. })));
}

struct CountingHost {
    calls: usize,
}

impl ExprHost for CountingHost {
    fn global(&mut self, name: &str, _ctx: &ExprContext) -> ExprResult<Option<Value>> {
        self.calls += 1;
        Ok(
            (name == "thisComp")
                .then(|| Value::object([("__kind", Value::String("thing".into()))])),
        )
    }

    fn member(
        &mut self,
        _receiver: &Value,
        property: &str,
        _ctx: &ExprContext,
    ) -> ExprResult<Option<Value>> {
        self.calls += 1;
        Ok((property == "width").then_some(Value::Number(640.0)))
    }
}

#[test]
fn memo_host_caches_repeated_queries_and_counts_hits() {
    let mut host = MemoHost::new(CountingHost { calls: 0 });
    let value = evaluate(
        "thisComp.width + thisComp.width",
        &ExprContext::default(),
        &mut host,
        &ExprLimits::default(),
    )
    .unwrap();
    assert_eq!(value.to_number(), 1280.0);
    assert!(
        host.hits() >= 2,
        "hits={} misses={}",
        host.hits(),
        host.misses()
    );
    let direct = host
        .member(
            &Value::object([("__kind", Value::String("thing".into()))]),
            "width",
            &ExprContext::default(),
        )
        .unwrap();
    assert_eq!(direct.unwrap().to_number(), 640.0);
    assert!(host.hits() >= 3);
}
