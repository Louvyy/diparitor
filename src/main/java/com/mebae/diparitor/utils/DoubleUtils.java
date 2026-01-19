package com.mebae.diparitor.utils;

import java.util.List;

/**
 * Utility class for performing common operations on {@link Double} values.
 */
public final class DoubleUtils {
  /**
   * Computes the arithmetic average of a list of {@link Double} values.
   *
   * @param values the list of {@link Double} values; must not be empty
   * @return the arithmetic mean of the list
   * @throws java.util.NoSuchElementException if the list is empty
   */
  public static double computeAverage(List<Double> values) {
    return values.stream().mapToDouble(Double::doubleValue).average().orElseThrow();
  }

  /**
   * Computes the variance of a list of {@link Double} values.
   *
   * @param values the list of {@link Double} values; must not be empty
   * @return the variance of the list
   * @throws java.util.NoSuchElementException if the list is empty
   */
  public static double computeVariance(List<Double> values) {
    var mean = computeAverage(values);
    return values.stream().mapToDouble(v -> Math.pow(v - mean, 2)).average().orElseThrow();
  }

  private DoubleUtils() {
    throw new UnsupportedOperationException("Utility class cannot be instantiated");
  }
}
