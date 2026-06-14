package com.example.tictactoe;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button[] buttons = new Button[9];
    String[] board = new String[9];

    boolean playerX = true;
    int count = 0;

    TextView status;
    Button reset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        status = findViewById(R.id.statusText);
        reset = findViewById(R.id.resetBtn);

        buttons[0] = findViewById(R.id.b1);
        buttons[1] = findViewById(R.id.b2);
        buttons[2] = findViewById(R.id.b3);
        buttons[3] = findViewById(R.id.b4);
        buttons[4] = findViewById(R.id.b5);
        buttons[5] = findViewById(R.id.b6);
        buttons[6] = findViewById(R.id.b7);
        buttons[7] = findViewById(R.id.b8);
        buttons[8] = findViewById(R.id.b9);

        for (int i = 0; i < 9; i++) {
            final int index = i;

            buttons[i].setOnClickListener(v -> {

                if (board[index] != null) return;

                board[index] = playerX ? "X" : "O";
                buttons[index].setText(board[index]);
                count++;

                if (checkWin()) {
                    status.setText("Player " + board[index] + " WINS 🎉");
                    status.setTextColor(Color.BLACK);
                    disableButtons();
                }
                else if (count == 9) {
                    status.setText("MATCH DRAW 🤝");
                    status.setTextColor(Color.BLACK);
                }
                else {
                    playerX = !playerX;
                    status.setText("Player " + (playerX ? "X" : "O") + "'s Turn");
                }
            });
        }

        reset.setOnClickListener(v -> resetGame());
    }

    private boolean checkWin() {

        int[][] win = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for (int[] w : win) {
            if (board[w[0]] != null &&
                    board[w[0]].equals(board[w[1]]) &&
                    board[w[1]].equals(board[w[2]])) {
                return true;
            }
        }
        return false;
    }

    private void disableButtons() {
        for (Button b : buttons) {
            b.setEnabled(false);
        }
    }

    private void resetGame() {
        board = new String[9];
        playerX = true;
        count = 0;

        status.setText("Player X's Turn");

        for (Button b : buttons) {
            b.setText("");
            b.setEnabled(true);
        }
    }
}