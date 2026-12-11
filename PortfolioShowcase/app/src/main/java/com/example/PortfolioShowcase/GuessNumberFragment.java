package com.example.PortfolioShowcase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class GuessNumberFragment extends Fragment {

    private int secretNumber;
    private int strikesRemaining;
    private int totalScore;

    private TextView tvStrikes;
    private TextView tvScore;
    private TextView tvFeedback;
    private EditText etGuessInput;
    private Button btnSubmitGuess;
    private Button btnNewGame;
    private ImageView ivStatusImage;

    public GuessNumberFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_guess_number, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvStrikes = view.findViewById(R.id.tv_strikes);
        tvScore = view.findViewById(R.id.tv_score);
        tvFeedback = view.findViewById(R.id.tv_feedback);
        etGuessInput = view.findViewById(R.id.et_guess_input);
        btnSubmitGuess = view.findViewById(R.id.btn_submit_guess);
        btnNewGame = view.findViewById(R.id.btn_new_game);
        ivStatusImage = view.findViewById(R.id.iv_status_image);

        // Initialize total score to 0
        totalScore = 0;

        // Start a fresh game round
        startNewGame(false);

        btnSubmitGuess.setOnClickListener(v -> processGuess());
        btnNewGame.setOnClickListener(v -> startNewGame(true));
    }

    private void startNewGame(boolean resetScore) {
        secretNumber = (int) (Math.random() * 100) + 1;
        strikesRemaining = 10;
        if (resetScore) {
            totalScore = 0;
        }

        updateUI();
        tvFeedback.setText("I'm thinking of a number between 1 and 100. Enter your guess!");
        ivStatusImage.setImageResource(R.drawable.ic_game_playing);
        btnSubmitGuess.setEnabled(true);
        etGuessInput.setText("");
    }

    private void processGuess() {
        String inputText = etGuessInput.getText().toString().trim();
        if (inputText.isEmpty()) {
            tvFeedback.setText("Please enter a valid number guess!");
            return;
        }

        int userGuess;
        try {
            userGuess = Integer.parseInt(inputText);
        } catch (NumberFormatException e) {
            tvFeedback.setText("Invalid input! Please enter a number.");
            return;
        }

        if (userGuess < 1 || userGuess > 100) {
            tvFeedback.setText("Please enter a number between 1 and 100!");
            return;
        }

        if (userGuess > secretNumber) {
            strikesRemaining--;
            tvFeedback.setText("Too high! Try a lower number.");
            checkGameOver();
        } else if (userGuess < secretNumber) {
            strikesRemaining--;
            tvFeedback.setText("Too low! Try a higher number.");
            checkGameOver();
        } else {
            // Correct Guess!
            int roundPoints = 50 + (strikesRemaining * 5);
            totalScore += roundPoints;

            ivStatusImage.setImageResource(R.drawable.ic_game_win);
            tvFeedback.setText("🎉 You got it! Correct number: " + secretNumber + "\nAwarded " + roundPoints + " pts (" + (strikesRemaining * 5) + " strike bonus)!");

            // Automatically reset for next round while preserving total score
            secretNumber = (int) (Math.random() * 100) + 1;
            strikesRemaining = 10;
            updateUI();
            etGuessInput.setText("");
        }
    }

    private void checkGameOver() {
        if (strikesRemaining <= 0) {
            strikesRemaining = 0;
            updateUI();
            tvFeedback.setText("❌ Game Over! The secret number was " + secretNumber + ". Tap 'New Game' to play again!");
            ivStatusImage.setImageResource(R.drawable.ic_game_over);
            btnSubmitGuess.setEnabled(false);
        } else {
            updateUI();
        }
    }

    private void updateUI() {
        tvStrikes.setText(strikesRemaining + " / 10");
        tvScore.setText(totalScore + " pts");
    }
}
