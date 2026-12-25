package com.chessvision.ai;

import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.move.Move;
import java.util.List;

public class ChessAnalyzer {

    public static String getEngineName() {
        return "Chess Rules Analyzer";
    }

    public static String getStatus() {
        return "Ready";
    }

    public static String analyze(Board board) {
        List<Move> moves = board.legalMoves();

        if (moves.isEmpty()) {
            if (board.isMated()) {
                return "CHECKMATE!";
            }
            return "STALEMATE!";
        }

        StringBuilder result = new StringBuilder();

        result.append("CHESS POSITION ANALYSIS\n\n");
        result.append("Turn: ").append(board.getSideToMove()).append("\n");
        result.append("Legal moves: ").append(moves.size()).append("\n\n");
        result.append("Available moves:\n");

        int limit = Math.min(moves.size(), 20);

        for (int i = 0; i < limit; i++) {
            result.append(i + 1)
                  .append(". ")
                  .append(moves.get(i))
                  .append("\n");
        }

        return result.toString();
    }
}