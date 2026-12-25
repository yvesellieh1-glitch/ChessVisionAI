package com.chessvision.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private ChessBoard chessBoard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 20, 16, 20);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(16, 21, 34));

        TextView title = new TextView(this);
        title.setText("CHESS VISION AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Chess Practice & Position Analyzer");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        chessBoard = new ChessBoard(this);
        LinearLayout.LayoutParams boardParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1
            );
        boardParams.setMargins(0, 20, 0, 20);
        root.addView(chessBoard, boardParams);

        Button analyze = new Button(this);
        analyze.setText("ANALYZE POSITION");
        analyze.setOnClickListener(v -> chessBoard.showAnalysis());
        root.addView(analyze);

        Button reset = new Button(this);
        reset.setText("NEW GAME");
        reset.setOnClickListener(v -> chessBoard.resetGame());
        root.addView(reset);

        TextView footer = new TextView(this);
        footer.setText("Chess rules analyzer ready");
        footer.setTextColor(Color.LTGRAY);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 12, 0, 0);
        root.addView(footer);

        setContentView(root);
    }
}
