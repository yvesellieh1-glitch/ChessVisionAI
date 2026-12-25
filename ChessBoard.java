package com.chessvision.ai;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;

import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.Square;
import com.github.bhlangonijr.chesslib.Piece;
import com.github.bhlangonijr.chesslib.move.Move;

import java.util.List;

public class ChessBoard extends View {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private Board game = new Board();

    private int selectedRow = -1;
    private int selectedCol = -1;

    private final int light = Color.rgb(240, 217, 181);
    private final int dark = Color.rgb(181, 136, 99);

    public ChessBoard(Context context) {
        super(context);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float size = Math.min(getWidth(), getHeight()) / 8f;
        float startX = (getWidth() - size * 8) / 2f;
        float startY = (getHeight() - size * 8) / 2f;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                paint.setColor((row + col) % 2 == 0 ? light : dark);

                float left = startX + col * size;
                float top = startY + row * size;

                canvas.drawRect(
                    left, top,
                    left + size, top + size,
                    paint
                );

                if (row == selectedRow && col == selectedCol) {
                    paint.setColor(Color.YELLOW);
                    canvas.drawRect(
                        left, top,
                        left + size, top + size,
                        paint
                    );
                }

                Piece piece = game.getPiece(squareAt(row, col));
                String symbol = getSymbol(piece);

                if (!symbol.isEmpty()) {
                    paint.setColor(
                        piece.getPieceSide().toString().equals("WHITE")
                            ? Color.WHITE : Color.BLACK
                    );

                    paint.setTextSize(size * 0.72f);
                    paint.setTextAlign(Paint.Align.CENTER);

                    canvas.drawText(
                        symbol,
                        left + size / 2f,
                        top + size * 0.76f,
                        paint
                    );
                }
            }
        }
    }

    private Square squareAt(int row, int col) {
        return Square.valueOf(
            "" + (char)('A' + col) + (8 - row)
        );
    }

    private String getSymbol(Piece piece) {
        switch (piece) {
            case WHITE_KING: return "♔";
            case WHITE_QUEEN: return "♕";
            case WHITE_ROOK: return "♖";
            case WHITE_BISHOP: return "♗";
            case WHITE_KNIGHT: return "♘";
            case WHITE_PAWN: return "♙";

            case BLACK_KING: return "♚";
            case BLACK_QUEEN: return "♛";
            case BLACK_ROOK: return "♜";
            case BLACK_BISHOP: return "♝";
            case BLACK_KNIGHT: return "♞";
            case BLACK_PAWN: return "♟";

            default: return "";
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() != MotionEvent.ACTION_UP) {
            return true;
        }

        float size = Math.min(getWidth(), getHeight()) / 8f;
        float startX = (getWidth() - size * 8) / 2f;
        float startY = (getHeight() - size * 8) / 2f;

        int col = (int)((event.getX() - startX) / size);
        int row = (int)((event.getY() - startY) / size);

        if (row < 0 || row > 7 || col < 0 || col > 7) {
            return true;
        }

        if (selectedRow == -1) {
            selectedRow = row;
            selectedCol = col;
        } else {
            Square from = squareAt(selectedRow, selectedCol);
            Square to = squareAt(row, col);

            List<Move> moves = game.legalMoves();

            for (Move move : moves) {
                if (move.getFrom() == from && move.getTo() == to) {
                    game.doMove(move);
                    break;
                }
            }

            selectedRow = -1;
            selectedCol = -1;
        }

        invalidate();
        return true;
    }

    public void resetGame() {
        game = new Board();
        selectedRow = -1;
        selectedCol = -1;
        invalidate();
    }

    public String getAnalysis() {
        return ChessAnalyzer.analyze(game);
    }
}