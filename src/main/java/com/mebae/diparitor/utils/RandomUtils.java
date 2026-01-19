package com.mebae.diparitor.utils;

import io.github.cdimascio.dotenv.Dotenv;

import java.util.*;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import java.util.stream.IntStream;

/**
 * Utility class that handles random behaviours.
 * <p>
 * The random generator is seeded with a value based on {@link System#nanoTime()} for reproducibility.
 * The generator type can be configured via the environment variable {@code GENERATOR_NAME}.
 * </p>
 */
public final class RandomUtils {
  private static final long SEED = System.nanoTime();
  private static final Dotenv DOTENV = Dotenv.load();
  private static final RandomGenerator GENERATOR =
    RandomGeneratorFactory.of(Objects.requireNonNull(DOTENV.get("GENERATOR_NAME"))).create(SEED);

  /**
   * Returns the seed used for the random generator.
   *
   * @return the seed value
   */
  public static long getSeed() {
    return SEED;
  }

  /**
   * Returns a random non-negative integer between 0 (inclusive) and upperBound (exclusive).
   *
   * @param upperBound the exclusive upper bound; must be at least 1
   * @return a random integer between 0 (inclusive) and upperBound (exclusive)
   * @throws IllegalArgumentException if upperBound is less than 1
   */
  public static int randomNonNegativeNumber(int upperBound) {
    if (upperBound < 1) {
      throw new IllegalArgumentException("Upper bound must be at least 1 to get a number");
    }
    return GENERATOR.nextInt(upperBound);
  }

  /**
   * Returns a random non-negative integer between 0 (inclusive) and upperBound (exclusive), excluding the specified exception.
   *
   * @param upperBound the exclusive upper bound; must be at least 2
   * @param exception  the value to exclude
   * @return a random integer between 0 (inclusive) and upperBound (exclusive), except {@code exception}
   * @throws IllegalArgumentException if upperBound is less than 2
   */
  public static int randomNonNegativeNumberExcept(int upperBound, int exception) {
    if (upperBound < 2) {
      throw new IllegalArgumentException("Upper bound must be at least 2 to get a number");
    }
    return pickRandom(IntStream.range(0, upperBound).filter(x -> x != exception).boxed().toList());
  }

  /**
   * Picks a random element from a non-empty collection.
   *
   * @param collection the collection to pick from; must not be empty
   * @return a randomly selected element from the collection
   * @throws IllegalArgumentException if the collection is empty
   */
  public static <T> T pickRandom(Collection<T> collection) {
    if (collection.isEmpty()) {
      throw new IllegalArgumentException("Cannot pick from an empty collection");
    }

    var randomIndex = GENERATOR.nextInt(collection.size());

    if (collection instanceof List<T> list) {
      return list.get(randomIndex);
    }

    return collection.stream().skip(randomIndex).findFirst().orElseThrow();
  }

  /**
   * Returns a new list containing all elements of the given list in a random shuffled order.
   *
   * @param list the original list to shuffle
   * @return an immutable list containing the elements in shuffled order
   */
  public static <T> List<T> newShuffledList(List<T> list) {
    var arrayList = new ArrayList<>(list);
    Collections.shuffle(arrayList, new Random(SEED));
    return List.copyOf(arrayList);
  }

  private RandomUtils() {
    throw new UnsupportedOperationException("Utility class cannot be instantiated");
  }
}
