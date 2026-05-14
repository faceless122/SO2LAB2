package camel;

/**
 * Random number generator for object variations.
 * Author: Frank Kofi Awen- Camel Lab
 * Date: 2026
 */
public class RandomNumber {
    public static int between(int min, int max) {
        return (int) (Math.random() * ((max - min) + 1) + min);
    }
}