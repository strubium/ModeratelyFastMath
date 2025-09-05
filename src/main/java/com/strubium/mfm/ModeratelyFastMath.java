package com.strubium.mfm;

/**
 * ModeratelyFastMath provides fast approximations of sin/cos using lookup tables.
 * Precision can be controlled by changing TABLE_SIZE.
 */
public class ModeratelyFastMath  {

    // Number of entries in the lookup table (higher = more precision)
    private static final int TABLE_SIZE = 16384; // must be power of two for masking
    private static final double TWO_PI = Math.PI * 2.0;
    private static final double INV_TWO_PI = TABLE_SIZE / TWO_PI; // precompute multiplier

    // Lookup tables
    private static final float[] SIN_TABLE = new float[TABLE_SIZE];
    private static final float[] COS_TABLE = new float[TABLE_SIZE];

    private static final float[] SIN_DELTA = new float[TABLE_SIZE];
    private static final float[] COS_DELTA = new float[TABLE_SIZE];

    // Bit mask for fast modulo operation
    private static final int MASK = TABLE_SIZE - 1;

    static {
        // First fill trig tables
        for (int i = 0; i < TABLE_SIZE; i++) {
            double angle = i * TWO_PI / TABLE_SIZE;
            SIN_TABLE[i] = (float) Math.sin(angle);
            COS_TABLE[i] = (float) Math.cos(angle);
        }
        // Then precompute deltas
        for (int i = 0; i < TABLE_SIZE; i++) {
            int i1 = (i + 1) & MASK;
            SIN_DELTA[i] = SIN_TABLE[i1] - SIN_TABLE[i];
            COS_DELTA[i] = COS_TABLE[i1] - COS_TABLE[i];
        }
    }

    /**
     * Dummy method, triggers static block if it did not run yet.
     */
    public static void init() {}

    /**
     * Returns fast approximation of sin(x) with interpolation.
     * @param radians input angle in radians
     * @return sine approximation
     */
    public static float sin(double radians) {
        double idx = radians * INV_TWO_PI;
        int base = (int) Math.floor(idx); // handles negatives correctly
        int i0 = base & MASK;
        float frac = (float) (idx - base);
        return Math.fma(frac, SIN_DELTA[i0], SIN_TABLE[i0]);
    }

    /**
     * Returns fast approximation of cos(x) with interpolation.
     * @param radians input angle in radians
     * @return cosine approximation
     */
    public static float cos(double radians) {
        double idx = radians * INV_TWO_PI;
        int base = (int) Math.floor(idx); // handles negatives correctly
        int i0 = base & MASK;
        float frac = (float) (idx - base);
        return Math.fma(frac, COS_DELTA[i0], COS_TABLE[i0]);
    }

    public static void sinCos(double radians, float[] out) {
        double idx = radians * INV_TWO_PI;
        int base = (int) Math.floor(idx); // handles negatives correctly
        int i0 = base & MASK;
        float frac = (float) (idx - base);

        out[0] = Math.fma(frac, SIN_DELTA[i0], SIN_TABLE[i0]); // sin
        out[1] = Math.fma(frac, COS_DELTA[i0], COS_TABLE[i0]); // cos
    }
}
