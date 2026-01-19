package com.mebae.diparitor.model.domain.generator;

import java.util.List;
import java.util.Objects;

public record SwapPlayer(int matchIndex, int playerIndex, List<String> match, String player) {
  public SwapPlayer {
    Objects.requireNonNull(match);
    Objects.requireNonNull(player);

    if (match.isEmpty()) {
      throw new IllegalArgumentException("Match can't be empty.");
    }

    if (player.isEmpty()) {
      throw new IllegalArgumentException("Player must at least be 1 character long.");
    }

    if (matchIndex < 0) {
      throw new IllegalArgumentException("Match index can't be inferior to 0.");
    }

    if (playerIndex < 0 || playerIndex >= match.size()) {
      throw new IllegalArgumentException("Player index must have a value between 0 and the match size.");
    }
  }
}
