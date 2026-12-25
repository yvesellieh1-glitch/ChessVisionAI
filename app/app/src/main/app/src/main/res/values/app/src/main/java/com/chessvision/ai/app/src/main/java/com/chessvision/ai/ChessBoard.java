package com.chessvision.ai;

import android.content.Context;
import android.app.AlertDialog;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;

import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.Piece;
import com.github.bhlangonijr.chesslib.Square;
import com.github.bhlangonijr.chesslib.move.Move;

import java.util.ArrayList;
import java.util.List;

public class ChessBoard extends View {

    private Board board;
    private Paint paint;
    private Square selected;
    private List<Move> legalMoves;

    private final String[][] pieces = {
        {"♜","♞","♝","♛","♚","♝","♞","♜"},
        {"♟","♟","♟","♟","♟","♟","♟","♟"},
        {"","","","","","","",""},
        {"","","","","","","",""},
        {"","","","","","","",""},
        {"","","","","","","",""},
        {"♙","♙","♙","♙","♙","♙","♙","♙"},
        {"♖","♘","♗","♕","♔","♗","♘","♖"}
    };

    public ChessBoard(Context context) {
        super(context);
        board = new Board();
        paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        legalMoves = board.legalMoves();
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float size = Math.min(getWidth(), getHeight());
        float cell = size / 8f;
        float left = (getWidth() - size) / 2f;
        float top = (getHeight() - size) / 2f;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                float x = left + col * cell;
                float y = top + row * cell;

                boolean light = (row + col) % 2 == 0;

                paint.setColor(light
                    ? Color.rgb(240, 217, 181)
                    : Color.rgb(181, 136, 99));

                canvas.drawRect(x, y, x + cell, y + cell, paint);

                Square square = getSquare(row, col);
                Piece piece = board.getPiece(square);

                if (selected == square) {
                    paint.setColor(Color.argb(110, 255, 230, 0));
                    canvas.drawRect(x, y, x + cell, y + cell, paint);
                }

                if (piece != Piece.NONE) {
                    String symbol = getSymbol(piece);

                    paint.setTextAlign(Paint.Align.CENTER);
                    paint.setTextSize(cell * 0.72f);
                    paint.setTypeface(android.graphics.Typeface.DEFAULT);

                    boolean white = piece.toString().startsWith("WHITE");

                    paint.setColor(white
                        ? Color.WHITE
                        : Color.rgb(25, 25, 25));

                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(1.5f);
                    paint.setStrokeColorSafe(Color.BLACK);

                    canvas.drawText(
                        symbol,
                        x + cell / 2,
                        y + cell * 0.76f,
                        paint
                    );

                    paint.setStyle(Paint.Style.FILL);
                }

                if (selected != null && isLegalDestination(square)) {
                    paint.setColor(Color.argb(120, 0, 100, 0));
                    canvas.drawCircle(
                        x + cell / 2,
                        y + cell / 2,
                        cell * 0.12f,
                        paint
                    );
                }
            }
        }
    }

    private Square getSquare(int row, int col) {
        String file = "ABCDEFGH";
        int rank = 8 - row;
        return Square.valueOf(
            file.charAt(col) + String.valueOf(rank)
        );
    }

    private String getSymbol(Piece piece) {
        switch (piece.toString()) {
            case "WHITE_KING": return "♔";
            case "WHITE_QUEEN": return "♕";
            case "WHITE_ROOK": return "♖";
            case "WHITE_BISHOP": return "♗";
            case "WHITE_KNIGHT": return "♘";
            case "WHITE_PAWN": return "♙";
            case "BLACK_KING": return "♚";
            case "BLACK_QUEEN": return "♛";
            case "BLACK_ROOK": return "♜";
            case "BLACK_BISHOP": return "♝";
            case "BLACK_KNIGHT": return "♞";
            case "BLACK_PAWN": return "♟";
            default: return "";
        }
    }

    private boolean isLegalDestination(Square square) {
        for (Move move : legalMoves) {
            if (move.getFrom() == selected &&
                move.getTo() == square) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() != MotionEvent.ACTION_UP) {
            return true;
        }

        float size = Math.min(getWidth(), getHeight());
        float cell = size / 8f;
        float left = (getWidth() - size) / 2f;
        float top = (getHeight() - size) / 2f;

        int col = (int) ((event.getX() - left) / cell);
        int row = (int) ((event.getY() - top) / cell);

        if (row < 0 || row > 7 || col < 0 || col > 7) {
            return true;
        }

        Square square = getSquare(row, col);
        Piece piece = board.getPiece(square);

        if (selected == null) {
            if (piece != Piece.NONE) {
                selected = square;
            }
        } else {
            Move chosen = null;

            for (Move move : legalMoves) {
                if (move.getFrom() == selected &&
                    move.getTo() == square) {
                    chosen = move;
                    break;
                }
            }

            if (chosen != null) {
                board.doMove(chosen);
                selected = null;
                legalMoves = board.legalMoves();
            } else if (piece != Piece.NONE) {
                selected = square;
            } else {
                selected = null;
            }
        }

        invalidate();
        return true;
    }

    public void resetGame() {
        board = new Board();
        selected = null;
        legalMoves = board.legalMoves();
        invalidate();
    }

    public void showAnalysis() {
        String analysis = ChessAnalyzer.analyze(board);

        new AlertDialog.Builder(getContext())
            .setTitle("Position Analysis")
            .setMessage(analysis)
            .setPositiveButton("OK", null)
            .show();
    }
}
