package com.strubium.mfm;

public class MFMTest {
    static final float easyAngle = 30f;
    static final float hardAngle = 30.232212f;

    public static void main(String[] args) {
        System.out.println(easyAngle +" Sin Test:");
        System.out.println(EvilFastMath.sin(easyAngle) + " Approx");
        System.out.println(ModeratelyFastMath.sin(easyAngle) + " Lookuptable");
        System.out.println(Math.sin(easyAngle)+ " Real math");

        System.out.println(hardAngle + " Sin Test:");
        System.out.println(EvilFastMath.sin(30.232212f) + " Approx");
        System.out.println(ModeratelyFastMath.sin(30.232212f) + " Lookuptable");
        System.out.println(Math.sin(30.232212f) + " Real math");

        System.out.println(easyAngle +" Cos Test:");
        System.out.println(EvilFastMath.cos(easyAngle) + " Approx");
        System.out.println(ModeratelyFastMath.cos(easyAngle) + " Lookuptable");
        System.out.println(Math.cos(easyAngle)+ " Real math");

        System.out.println(hardAngle + " Cos Test:");
        System.out.println(EvilFastMath.cos(30.232212f) + " Approx");
        System.out.println(ModeratelyFastMath.cos(30.232212f) + " Lookuptable");
        System.out.println(Math.cos(30.232212f) + " Real math");

        // --- Error analysis across 0..2π ---
        runErrorAnalysis(100000); // sample count
    }

    private static void runErrorAnalysis(int samples) {
        double step = (2 * Math.PI) / samples;

        double maxErrEvil = 0, sumErrEvil = 0;
        double maxErrLut = 0, sumErrLut = 0;

        for (int i = 0; i < samples; i++) {
            double angle = i * step;
            double real = Math.sin(angle);

            double evil = EvilFastMath.sin((float) angle);
            double lut = ModeratelyFastMath.sin(angle);

            double errEvil = Math.abs(evil - real);
            double errLut = Math.abs(lut - real);

            sumErrEvil += errEvil;
            sumErrLut += errLut;

            if (errEvil > maxErrEvil) maxErrEvil = errEvil;
            if (errLut > maxErrLut) maxErrLut = errLut;
        }

        System.out.println("\nError Analysis (0..2π, " + samples + " samples):");
        System.out.printf("EvilFastMath   -> avg: %.6f, max: %.6f%n",
                sumErrEvil / samples, maxErrEvil);
        System.out.printf("LookupTable    -> avg: %.6f, max: %.6f%n",
                sumErrLut / samples, maxErrLut);
    }
}
