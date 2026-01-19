package com.mebae.diparitor.view.console;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
// TODO JAVADOC
public final class Console {
  static private int playerMaxNameLength(List<Map<String, String>> tournamentPairing) {
    return tournamentPairing.stream().flatMap(match -> match.values().stream())
      .map(String::length).max(Integer::compareTo).orElseThrow();
  }

  static private int powerMaxNameLength(List<Map<String, String>> tournamentPairing) {
    return tournamentPairing.stream().flatMap(match -> match.keySet().stream())
      .map(String::length).max(Integer::compareTo).orElseThrow();
  }

  public static String tournamentPairing(List<Map<String, String>> tournamentPairing) {
    var matchLabelPrefix = "Match ";
    var matchLabelSuffix = " : ";
    var matchLabelLength = matchLabelPrefix.length() + matchLabelSuffix.length();
    var matchCount = tournamentPairing.size();
    var maxMatchIndexLength = String.valueOf(matchCount).length();
    var maxMatchLength = matchLabelLength + maxMatchIndexLength; // "Match XX : "
    var cellWidth = Math.max(playerMaxNameLength(tournamentPairing), powerMaxNameLength(tournamentPairing));
    var sortedPowers =
      tournamentPairing.getFirst().keySet().stream().sorted().toList();
    var sb = new StringBuilder();

    sb.append(" ".repeat(maxMatchLength));
    sb.append(sortedPowers.stream().map(p -> String.format("%-" + cellWidth + "s", p))
      .collect(Collectors.joining(" | ")));
    sb.append("\n");

    sb.append(" ".repeat(maxMatchLength));
    sb.append(
      sortedPowers.stream().map(p -> "-".repeat(cellWidth)).collect(Collectors.joining("-+-")));
    sb.append("\n");

    for (var i = 0; i < matchCount; i++) {
      var match = tournamentPairing.get(i);
      sb.append(matchLabelPrefix).append(String.format("%-" + maxMatchIndexLength + "d", i))
        .append(matchLabelSuffix);

      for (int j = 0; j < sortedPowers.size(); j++) {
        if (j > 0) {
          sb.append(" | ");
        }
        var player = match.get(sortedPowers.get(j));
        sb.append(String.format("%-" + cellWidth + "s", player));
      }
      sb.append("\n");
    }
    return sb.toString();
  }

  private Console() {
    throw new UnsupportedOperationException("Utility class cannot be instantiated");
  }
}
