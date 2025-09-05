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
