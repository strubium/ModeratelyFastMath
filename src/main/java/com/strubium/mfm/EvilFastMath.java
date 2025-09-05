package com.strubium.mfm;

public class EvilFastMath {

    // Constants
    private static final float PI = (float)Math.PI;
    private static final float TWO_PI = 2f * PI;

    /** Cheap and reasonably accurate sine approximation */
    public static float sin(float x) {
        // Wrap x into -PI..PI
        x = (x + PI) % TWO_PI - PI;

        float y = x < 0 ? -x : x;
        return x * (1.27323954f - 0.405284735f * y + 0.021f * x * x);
    }

    /** Cheap and reasonably accurate cosine approximation */
    public static float cos(float x) {
        // Wrap x into -PI..PI
        x = (x + PI) % TWO_PI - PI;

        float x2 = x * x;
        return 1.0f - 0.5f * x2 + 0.041666f * x2 * x2; // cheap Taylor-ish
    }

    /** Computes approximate sin and cos simultaneously, minimizing redundant work */
    public static void sinCos(float x, float[] out) {
        // Wrap x into -PI..PI once
        x = (x + PI) % TWO_PI - PI;

        float y = x < 0 ? -x : x;
        float x2 = x * x;

        // sin approximation
        out[0] = x * (1.27323954f - 0.405284735f * y + 0.021f * x2);

        // cos approximation
        out[1] = 1.0f - 0.5f * x2 + 0.041666f * x2 * x2;
    }
}
