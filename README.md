# ModeratelyFastMath
High-performance sine and cosine approximations for Java 21

## Features

* ModeratelyFastMath
  * Large lookup table with linear interpolation, very fast
* EvilFastMath
  * Lightweight polynomial-based sine and cosine approximations, extremely fast 

### Speed
* ModeratelyFastMath is about 1.7–2× faster than Math.
* EvilFastMath
  * EvilFastMath.sin is ~2.8× faster than Math.sin.
  * EvilFastMath.cos is not very strong (0.055 vs Math.cos 0.071).
  * EvilFastMath.sinCos is the fastest at ~0.255 ops/ns, roughly 3.5–4.5× faster than Math.sinCos (0.057 ops/ns).

### Error
* EvilFastMath has an error in the range of ~0.01–0.02 radians depending on the input.
* ModeratelyFastMath can get much lower error (≈ 1e-4 to 1e-5 radians).

### JMH Benchmark
I did a short benchmark so I can make sure I didn't make anything worse. I also compared this to Jafama

```
Benchmark                           Mode  Cnt  Score   Error   Units
FastMathBenchmark.eviCos           thrpt    3  0.055 ± 0.070  ops/ns
FastMathBenchmark.eviSin           thrpt    3  0.205 ± 0.657  ops/ns
FastMathBenchmark.evilSinCos       thrpt    3  0.255 ± 0.122  ops/ns
FastMathBenchmark.fastCos          thrpt    3  0.130 ± 0.039  ops/ns
FastMathBenchmark.fastSin          thrpt    3  0.128 ± 0.157  ops/ns
FastMathBenchmark.fastSinCos       thrpt    3  0.126 ± 0.074  ops/ns
FastMathBenchmark.jafamaCos        thrpt    3  0.073 ± 0.029  ops/ns
FastMathBenchmark.jafamaSin        thrpt    3  0.081 ± 0.058  ops/ns
FastMathBenchmark.jafamaSinCos     thrpt    3  0.071 ± 0.022  ops/ns
FastMathBenchmark.jafamaStrictCos  thrpt    3  0.073 ± 0.015  ops/ns
FastMathBenchmark.jafamaStrictSin  thrpt    3  0.082 ± 0.034  ops/ns
FastMathBenchmark.mathCos          thrpt    3  0.071 ± 0.015  ops/ns
FastMathBenchmark.mathSin          thrpt    3  0.073 ± 0.056  ops/ns
FastMathBenchmark.mathSinCos       thrpt    3  0.057 ± 0.025  ops/ns
```
