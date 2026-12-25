package com.chessvision.ai;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private ChessBoard chessBoard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(16, 20, 16, 20);
        layout.setBackgroundColor(Color.rgb(16, 21, 34));

        TextView title = new TextView(this);
        title.setText("CHESS VISION AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your chess practice assistant");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        chessBoard = new ChessBoard(this);

        LinearLayout.LayoutParams boardParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0,
                        1
                );

        boardParams.setMargins(0, 20, 0, 20);
        layout.addView(chessBoard, boardParams);

        Button analyzeButton = new Button(this);
        analyzeButton.setText("ANALYZE POSITION");
        analyzeButton.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Position Analysis")
                        .setMessage(chessBoard.getAnalysis())
                        .setPositiveButton("OK", null)
                        .show()
        );

        layout.addView(analyzeButton);

        Button resetButton = new Button(this);
        resetButton.setText("NEW GAME");
        resetButton.setOnClickListener(v -> chessBoard.resetGame());
        layout.addView(resetButton);

        TextView footer = new TextView(this);
        footer.setText(
                "Rules analyzer ready\n" +
                "Stockfish is not connected yet"
        );
        footer.setTextColor(Color.LTGRAY);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 15, 0, 0);
        layout.addView(footer);

        setContentView(layout);
    }
}