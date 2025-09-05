package com.strubium.mfm;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;

import net.jafama.StrictFastMath;
import net.jafama.FastMath;


import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Benchmark comparing ModeratelyFastMath vs java.lang.Math.
 *
 * To run:
 *   mvn clean install
 *   java -jar target/benchmarks.jar
 */
@BenchmarkMode(Mode.Throughput) // ops per second
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
@Fork(1)                // only 1 forked JVM
@Warmup(iterations = 1) // warmup just 2 iterations
@Measurement(iterations = 1) // measure only 3 iterations
public class FastMathBenchmark {

    // Random angle for each iteration
    private float angle;

    @Setup(Level.Iteration)
    public void setup() {
        angle = ThreadLocalRandom.current().nextFloat(0f, (float) (Math.PI * 2));
    }

    // --- Math.sin / Math.cos ---

    @Benchmark
    public void mathSin(Blackhole bh) {
        bh.consume(Math.sin(angle));
    }

    @Benchmark
    public void mathCos(Blackhole bh) {
        bh.consume(Math.cos(angle));
    }

    // --- ModeratelyFastMath.sin / ModeratelyFastMath.cos ---

    @Benchmark
    public void fastSin(Blackhole bh) {
        bh.consume(ModeratelyFastMath.sin(angle));
    }

    @Benchmark
    public void fastCos(Blackhole bh) {
        bh.consume(ModeratelyFastMath.cos(angle));
    }

    // --- StrictFastMath.sin / StrictFastMath.cos ---

    @Benchmark
    public void jafamaStrictSin(Blackhole bh) {
        bh.consume(StrictFastMath.sin(angle));
    }

    @Benchmark
    public void jafamaStrictCos(Blackhole bh) {
        bh.consume(StrictFastMath.cos(angle));
    }

    @Benchmark
    public void jafamaSin(Blackhole bh) {
        bh.consume(FastMath.sin(angle));
    }

    @Benchmark
    public void jafamaCos(Blackhole bh) {
        bh.consume(FastMath.cos(angle));
    }

    @Benchmark
    public void eviCos(Blackhole bh){
        bh.consume(EvilFastMath.cos(angle));
    }

    @Benchmark
    public void eviSin(Blackhole bh){
        bh.consume(EvilFastMath.sin(angle));
    }

    @Benchmark
    public void evilSinCos(Blackhole bh) {
        EvilFastMath.sinCos(angle, out);
        bh.consume(out[0]);
        bh.consume(out[1]);
    }



    // --- Combined sin+cos test ---

    @Benchmark
    public void mathSinCos(Blackhole bh) {
        bh.consume(Math.sin(angle));
        bh.consume(Math.cos(angle));
    }

    private final float[] out = new float[2];

    @Benchmark
    public void fastSinCos(Blackhole bh) {
        ModeratelyFastMath.sinCos(angle, out);
        bh.consume(out[0]);
        bh.consume(out[1]);
    }

    @Benchmark
    public void jafamaSinCos(Blackhole bh) {
        bh.consume(StrictFastMath.sin(angle));
        bh.consume(StrictFastMath.cos(angle));
    }
}
