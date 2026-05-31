package com.example.guessthenumber;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class GameActivity extends AppCompatActivity {

    
    private TextView instr_txt;
    private EditText guess_input;
    private Button submit_btn;
    private Button play_again_btn;
    private TextView result_txt;
    private TextView attempts_txt;
    private TextView remaining_txt;

    private int targNum;
    private int attempts;
    private int maxAttempts;
    private boolean gameOver;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // apply the language locale before loading layout
        LocaleHelper.setLocale(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        instr_txt     = findViewById(R.id.instr_txt);
        guess_input   = findViewById(R.id.guess_input);
        submit_btn    = findViewById(R.id.submit_btn);
        play_again_btn = findViewById(R.id.play_again_btn);
        result_txt    = findViewById(R.id.result_txt);
        attempts_txt  = findViewById(R.id.attempts_txt);
        remaining_txt = findViewById(R.id.remaining_txt);

        setupGame();

        // submit button listener
        submit_btn.setOnClickListener(v -> checkGuess());

        // play again listener
        play_again_btn.setOnClickListener(v -> setupGame());
    }

     private void setupGame() {

        // read difficulty preference
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);
        String difficulty = prefs.getString("GameLevel", "easy");

        int max;
        int min = 1;

         // Set max number range and attempt limit based on difficulty
        if (difficulty.equals("hard")) {
            max = 100;
            maxAttempts = 12;
            instr_txt.setText(getString(R.string.instructions_hard));
        } else if (difficulty.equals("medium")) {
            max = 50;
            maxAttempts = 8;
            instr_txt.setText(getString(R.string.instructions_medium));
        } else {
            max = 10;
            maxAttempts = 5;
            instr_txt.setText(getString(R.string.instructions_easy));
        }

        // generate the random target number
        targNum = new Random().nextInt(max - min + 1) + min;

        // reset state
        attempts = 0;
        gameOver = false;

        // reset ui
        guess_input.setText("");
        guess_input.setEnabled(true);
        submit_btn.setEnabled(true);
        result_txt.setText("");

        play_again_btn.setVisibility(View.GONE);

        updateCounters();


    }

    private void checkGuess()  {

        if (gameOver) return;

        String gText = guess_input.getText().toString().trim();


        // basic empty-input error handling
        if (gText.isEmpty()) {
            result_txt.setText(getString(R.string.error_empty_input));
            return;
        }

        try {
            int uGuess = Integer.parseInt(gText);

            // count this as an attempt
            attempts++;
            updateCounters();

             if (uGuess > targNum) {
                result_txt.setText(getString(R.string.lower));
                guess_input.setText("");

            } else if (uGuess < targNum) {
                result_txt.setText(getString(R.string.higher));
                guess_input.setText("");

            } else {

                // correct guess 

                result_txt.setText(getString(R.string.correct));
                endGame(true);
                return;
            }

            // check if player ended all attempts
            if (attempts >= maxAttempts) {

                result_txt.setText(
                    getString(R.string.game_over) + "\n" +
                    getString(R.string.answer_reveal, targNum)
                );

                endGame(false);
             }

        } catch (NumberFormatException e) {
            result_txt.setText(getString(R.string.error_empty_input));
        }
    }



    // locks the ui and surfaces the play again button
    private void endGame(boolean won) {


        gameOver = true;

        guess_input.setEnabled(false);
        submit_btn.setEnabled(false);

        play_again_btn.setVisibility(View.VISIBLE);

        // On win, show full remaining count as zero
        if (won) remaining_txt.setText(getString(R.string.attempts_remaining, 0));
        
    }


    
    // updates remaining attempts counter
    @SuppressLint("StringFormatInvalid")
    private void updateCounters() {

        int remaining = maxAttempts - attempts;

        attempts_txt.setText(getString(R.string.attempts_label, attempts));

        remaining_txt.setText(getString(R.string.attempts_remaining, remaining));
   
     }
}
