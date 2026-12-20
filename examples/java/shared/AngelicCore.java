package shared;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe2;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Keyframe4;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;

/** Shared constants, deterministic RNG, channels and geometry for the Angelic Layer pipeline. */
final class AngelicCore {
    private AngelicCore() {}

    static final double WIDTH = 854.0;
    static final double HEIGHT = 480.0;
    static final double BEAT = 454.545454545455;
    static final double INT_BEAT = 454.0;
    static final double AUDIO_DURATION = 321000.0;

    record Color(double r, double g, double b, double a) {
        Color4 toColor4() {
            return new Color4(r, g, b, a);
        }

        double[] rgba() {
            return new double[] {r, g, b, a};
        }
    }

    record Vec2(double x, double y) {}

    static final Color WHITE = new Color(1.0, 1.0, 1.0, 1.0);
    static final Color BLACK = new Color(0.0, 0.0, 0.0, 1.0);
    static final Color ANTIQUE_WHITE =
            new Color(250.0 / 255.0, 235.0 / 255.0, 215.0 / 255.0, 1.0);
    static final Color SMOKE = new Color(0.5266665, 0.8390663, 1.0, 1.0);
    static final Color BEIGE = new Color(0.9137547, 0.9137547, 0.9137547, 1.0);
    static final Color FEATHER1 = new Color(0.21321559, 0.2646741, 0.28693986, 1.0);
    static final Color ROYAL_BLUE = new Color(0.2549, 0.4118, 0.8824, 1.0);
    static final Color FEATHER_A_COLOR = new Color(0.7372549, 0.9333334, 1.0, 0.1);
    static final Color FEATHER_B_COLOR = new Color(0.7399999, 0.93500006, 1.0, 0.10333328);
    static final Color LYRICS_MIN = new Color(1.0, 1.0, 1.0, 1.0);
    static final Color LYRICS_MAX =
            new Color(120.0 / 255.0, 120.0 / 255.0, 120.0 / 255.0, 1.0);

    static Vector2 vec(double x, double y) {
        return new Vector2(x, y);
    }

    static Vector2 toVector(Vec2 value) {
        return new Vector2(value.x(), value.y());
    }

    static Color4 toColor4(Color color) {
        return color.toColor4();
    }

    static Color4 blackColor() {
        return new Color4(0.0, 0.0, 0.0, 1.0);
    }

    static Color4 whiteColor() {
        return new Color4(1.0, 1.0, 1.0, 1.0);
    }

    static Color4 antiqueWhiteColor() {
        return ANTIQUE_WHITE.toColor4();
    }

    static double deg(double value) {
        return (value * Math.PI) / 180.0;
    }

    static double[] rgba(Color color) {
        return color.rgba();
    }

    static double clamp(double value, double min, double max) {
        return Math.min(max, Math.max(min, value));
    }

    static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    static double jsRound(double value) {
        return Math.floor(value + 0.5);
    }

    static double trunc(double value) {
        return value < 0.0 ? Math.ceil(value) : Math.floor(value);
    }

    static String toFixed6(double value) {
        return new BigDecimal(value).setScale(6, RoundingMode.HALF_UP).toPlainString();
    }

    /** Deterministic 32-bit seeded RNG matching .NET's legacy System.Random. */
    static final class Rng {
        private final int[] seedArray = new int[56];
        private int inext = 0;
        private int inextp = 21;

        Rng(int seed) {
            int subtraction = seed == Integer.MIN_VALUE ? Integer.MAX_VALUE : Math.abs(seed);
            int mj = 161803398 - subtraction;
            seedArray[55] = mj;
            int mk = 1;
            for (int i = 1; i < 55; i++) {
                int index = (21 * i) % 55;
                seedArray[index] = mk;
                mk = mj - mk;
                if (mk < 0) {
                    mk += 2147483647;
                }
                mj = seedArray[index];
            }
            for (int k = 1; k < 5; k++) {
                for (int i = 1; i < 56; i++) {
                    seedArray[i] -= seedArray[1 + ((i + 30) % 55)];
                    if (seedArray[i] < 0) {
                        seedArray[i] += 2147483647;
                    }
                }
            }
        }

        private double sample() {
            inext = inext + 1 >= 56 ? 1 : inext + 1;
            inextp = inextp + 1 >= 56 ? 1 : inextp + 1;
            int value = seedArray[inext] - seedArray[inextp];
            if (value == 2147483647) {
                value--;
            }
            if (value < 0) {
                value += 2147483647;
            }
            seedArray[inext] = value;
            return value * (1.0 / 2147483647.0);
        }

        double range(double min, double max) {
            return min + sample() * (max - min);
        }

        int nextInt(int min, int max) {
            if (max <= min) {
                return min;
            }
            return (int) trunc(sample() * (max - min)) + min;
        }

        double nextFloat(double min, double max) {
            return (double) (float) (min + sample() * (max - min));
        }
    }

    private static Rng rng = new Rng(0);

    static void seedRng(int seed) {
        rng = new Rng(seed);
    }

    static double rnd(double min, double max) {
        return rng.range(min, max);
    }

    static double rndf(double min, double max) {
        return rng.nextFloat(min, max);
    }

    static int ri(int min, int max) {
        return rng.nextInt(min, max);
    }

    /** A keyframed channel with linear interpolation; missing times use the fallback. */
    static final class Channel<T> {
        private final T fallback;
        private final TreeMap<Double, T> values = new TreeMap<>();

        Channel(T fallback) {
            this.fallback = fallback;
        }

        void add(double time, T value) {
            values.put(time, value);
        }

        int size() {
            return values.size();
        }

        @SuppressWarnings("unchecked")
        T valueAt(double time) {
            if (values.isEmpty()) {
                return fallback;
            }
            Map.Entry<Double, T> first = values.firstEntry();
            if (time <= first.getKey()) {
                return first.getValue();
            }
            Map.Entry<Double, T> last = values.lastEntry();
            if (time >= last.getKey()) {
                return last.getValue();
            }
            Map.Entry<Double, T> t0 = values.floorEntry(time);
            Map.Entry<Double, T> t1 = values.higherEntry(time);
            if (t0 == null || t1 == null) {
                return last.getValue();
            }
            double span = t1.getKey() - t0.getKey();
            double t = span == 0.0 ? 0.0 : (time - t0.getKey()) / span;
            T v0 = t0.getValue();
            T v1 = t1.getValue();
            if (v0 instanceof Double d0) {
                return (T) Double.valueOf(lerp(d0, (Double) v1, t));
            }
            if (v0 instanceof double[] a) {
                double[] b = (double[]) v1;
                double[] result = new double[a.length];
                for (int i = 0; i < a.length; i++) {
                    result[i] = lerp(a[i], b[i], t);
                }
                return (T) result;
            }
            return v0;
        }

        List<Map.Entry<Double, T>> entries() {
            return new ArrayList<>(values.entrySet());
        }
    }

    static final class Channel3 {
        final Channel<Double> x;
        final Channel<Double> y;
        final Channel<Double> z;

        Channel3(Channel<Double> x, Channel<Double> y, Channel<Double> z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    static Channel3 channel3() {
        return new Channel3(
                new Channel<>(0.0),
                new Channel<>(0.0),
                new Channel<>(0.0));
    }

    static List<Keyframe3> positionKeys(Channel3 channel) {
        TreeSet<Double> times = new TreeSet<>();
        for (Map.Entry<Double, Double> entry : channel.x.entries()) {
            times.add(entry.getKey());
        }
        for (Map.Entry<Double, Double> entry : channel.y.entries()) {
            times.add(entry.getKey());
        }
        for (Map.Entry<Double, Double> entry : channel.z.entries()) {
            times.add(entry.getKey());
        }
        List<Keyframe3> keys = new ArrayList<>();
        for (double time : times) {
            keys.add(
                    new Keyframe3(
                            time,
                            List.of(
                                    channel.x.valueAt(time),
                                    channel.y.valueAt(time),
                                    channel.z.valueAt(time))));
        }
        return keys;
    }

    private static List<Double> doubleList(double[] values) {
        List<Double> list = new ArrayList<>(values.length);
        for (double value : values) {
            list.add(value);
        }
        return list;
    }

    static List<Keyframe2> vector2Keys(Channel<double[]> channel) {
        List<Keyframe2> keys = new ArrayList<>();
        for (Map.Entry<Double, double[]> entry : channel.entries()) {
            keys.add(new Keyframe2(entry.getKey(), doubleList(entry.getValue())));
        }
        return keys;
    }

    static List<Keyframe1> scalarKeys(Channel<Double> channel) {
        List<Keyframe1> keys = new ArrayList<>();
        for (Map.Entry<Double, Double> entry : channel.entries()) {
            keys.add(new Keyframe1(entry.getKey(), entry.getValue()));
        }
        return keys;
    }

    static List<Keyframe4> colorKeys(Channel<double[]> channel) {
        List<Keyframe4> keys = new ArrayList<>();
        for (Map.Entry<Double, double[]> entry : channel.entries()) {
            keys.add(new Keyframe4(entry.getKey(), doubleList(entry.getValue())));
        }
        return keys;
    }

    static List<Keyframe3> vector3Keys(Channel<double[]> channel) {
        List<Keyframe3> keys = new ArrayList<>();
        for (Map.Entry<Double, double[]> entry : channel.entries()) {
            keys.add(new Keyframe3(entry.getKey(), doubleList(entry.getValue())));
        }
        return keys;
    }

    /** Adds a short keyed impulse (with optional hold/reset), as the 3D effects use. */
    static void setHelperScalar(
            Channel<Double> channel,
            double time,
            double duration,
            double value,
            double resetDuration,
            boolean holdReset) {
        double delay = duration < 10.0 ? 10.0 : duration;
        double previous = channel.valueAt(time);
        if (channel.size() > 0) {
            channel.add(time, previous);
        }
        channel.add(time + 8.0 + delay, value);
        if (resetDuration > 0.0 && holdReset) {
            channel.add(time + 8.0 + delay + resetDuration, value);
        }
        if (resetDuration > 0.0) {
            channel.add(
                    time + 8.0 + delay + resetDuration + (holdReset ? 10.0 : 0.0),
                    previous);
        }
    }

    static void setHelperScalar(
            Channel<Double> channel, double time, double duration, double value) {
        setHelperScalar(channel, time, duration, value, 0.0, false);
    }

    static void setHelperVector(
            Channel<double[]> channel,
            double time,
            double duration,
            double[] value,
            double resetDuration,
            boolean holdReset) {
        double delay = duration < 10.0 ? 10.0 : duration;
        double[] previous = channel.valueAt(time);
        if (channel.size() > 0) {
            channel.add(time, previous);
        }
        channel.add(time + 8.0 + delay, value);
        if (resetDuration > 0.0 && holdReset) {
            channel.add(time + 8.0 + delay + resetDuration, value);
        }
        if (resetDuration > 0.0) {
            channel.add(
                    time + 8.0 + delay + resetDuration + (holdReset ? 10.0 : 0.0),
                    previous);
        }
    }

    static double[] rgbToHsl(Color color) {
        double max = Math.max(color.r(), Math.max(color.g(), color.b()));
        double min = Math.min(color.r(), Math.min(color.g(), color.b()));
        double l = (max + min) / 2.0;
        if (max == min) {
            return new double[] {0.0, 0.0, l, color.a()};
        }
        double d = max - min;
        double s = l > 0.5 ? d / (2.0 - max - min) : d / (max + min);
        double h = 0.0;
        if (max == color.r()) {
            h = (color.g() - color.b()) / d + (color.g() < color.b() ? 6.0 : 0.0);
        } else if (max == color.g()) {
            h = (color.b() - color.r()) / d + 2.0;
        } else {
            h = (color.r() - color.g()) / d + 4.0;
        }
        return new double[] {h / 6.0, s, l, color.a()};
    }

    private static double hue(double p, double q, double t) {
        double value = t;
        if (value < 0.0) {
            value += 1.0;
        }
        if (value > 1.0) {
            value -= 1.0;
        }
        if (value < 1.0 / 6.0) {
            return p + (q - p) * 6.0 * value;
        }
        if (value < 1.0 / 2.0) {
            return q;
        }
        if (value < 2.0 / 3.0) {
            return p + (q - p) * (2.0 / 3.0 - value) * 6.0;
        }
        return p;
    }

    static Color hslToRgb(double h, double s, double l, double a) {
        if (s == 0.0) {
            return new Color(l, l, l, a);
        }
        double q = l < 0.5 ? l * (1.0 + s) : l + s - l * s;
        double p = 2.0 * l - q;
        return new Color(
                hue(p, q, h + 1.0 / 3.0),
                hue(p, q, h),
                hue(p, q, h - 1.0 / 3.0),
                a);
    }

    private static final double SCREEN_LEFT = -106.6667;
    private static final double SCREEN_RIGHT = 746.6666;
    private static final double SCREEN_TOP = 0.0;
    private static final double SCREEN_BOTTOM = 480.0;
    private static final double SCREEN_CENTER_X = (SCREEN_LEFT + SCREEN_RIGHT) / 2.0;
    private static final double SCREEN_CENTER_Y = (SCREEN_TOP + SCREEN_BOTTOM) / 2.0;
    private static final double SCREEN_HALF_X = (SCREEN_RIGHT - SCREEN_LEFT) / 2.0;
    private static final double SCREEN_HALF_Y = (SCREEN_BOTTOM - SCREEN_TOP) / 2.0;

    private static Vec2 originVector(OsbOrigin origin, double w, double h) {
        return switch (origin) {
            case TOP_LEFT -> new Vec2(0.0, 0.0);
            case TOP_CENTRE -> new Vec2(-w / 2.0, 0.0);
            case TOP_RIGHT -> new Vec2(-w, 0.0);
            case CENTRE_LEFT -> new Vec2(0.0, -h / 2.0);
            case CENTRE -> new Vec2(-w / 2.0, -h / 2.0);
            case CENTRE_RIGHT -> new Vec2(-w, -h / 2.0);
            case BOTTOM_LEFT -> new Vec2(0.0, -h);
            case BOTTOM_CENTRE -> new Vec2(-w / 2.0, -h);
            case BOTTOM_RIGHT -> new Vec2(-w, -h);
        };
    }

    /** Whether a moving sprite's oriented box ever intersects the screen bounds. */
    static boolean inScreenBounds(
            double sizeWidth,
            double sizeHeight,
            Vec2 start,
            Vec2 end,
            double rotation,
            Vec2 scale,
            OsbOrigin origin,
            double duration) {
        double w = sizeWidth * scale.x();
        double h = sizeHeight * scale.y();
        Vec2 offset = originVector(origin, w, h);
        double cos = Math.abs(Math.cos(rotation));
        double sin = Math.abs(Math.sin(rotation));
        double halfW = w / 2.0;
        double halfH = h / 2.0;
        for (double t = 0.0; t < duration; t += 200.0) {
            double progress = duration == 0.0 ? 0.0 : t / duration;
            double cx = lerp(start.x(), end.x(), progress) + offset.x() + w / 2.0;
            double cy = lerp(start.y(), end.y(), progress) + offset.y() + h / 2.0;
            double dx = cx - SCREEN_CENTER_X;
            double dy = cy - SCREEN_CENTER_Y;
            if (Math.abs(dx) > halfW * cos + halfH * sin + SCREEN_HALF_X) {
                continue;
            }
            if (Math.abs(dy) > halfW * sin + halfH * cos + SCREEN_HALF_Y) {
                continue;
            }
            if (Math.abs(dx * cos + dy * sin)
                    > SCREEN_HALF_X * cos + SCREEN_HALF_Y * sin + halfW) {
                continue;
            }
            if (Math.abs(-dx * sin + dy * cos)
                    > SCREEN_HALF_X * sin + SCREEN_HALF_Y * cos + halfH) {
                continue;
            }
            return true;
        }
        return false;
    }
}
