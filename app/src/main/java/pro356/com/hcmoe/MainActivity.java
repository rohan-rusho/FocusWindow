package pro356.com.hcmoe;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextEnergyLevel, editTextTimeOfDay;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFocusWindowResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextEnergyLevel = findViewById(R.id.editTextEnergyLevel);
        editTextTimeOfDay = findViewById(R.id.editTextTimeOfDay);
        btnCalculate = findViewById(R.id.btnCalculateFocusWindow);
        btnCopy = findViewById(R.id.btnCopyFocusWindow);
        btnShare = findViewById(R.id.btnShareFocusWindow);
        btnReset = findViewById(R.id.btnResetFocusWindow);
        resultCard = findViewById(R.id.resultCardFocusWindow);
        textFocusWindowResult = findViewById(R.id.textFocusWindowResult);

        resultCard.setVisibility(View.VISIBLE);
        textFocusWindowResult.setText("Best focus window will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(v -> calculateFocusWindow());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateFocusWindow() {
        String energyStr = editTextEnergyLevel.getText().toString().trim();
        String timeStr = editTextTimeOfDay.getText().toString().trim();

        if (energyStr.isEmpty() || timeStr.isEmpty()) {
            Toast.makeText(this, "Enter energy level and time of day.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int energy = Integer.parseInt(energyStr);
            int hour = Integer.parseInt(timeStr);

            if (energy < 1 || energy > 10 || hour < 0 || hour > 23) {
                resultText = "Energy: 1–10, Time: 0–23 hour only.";
            } else if (energy >= 7 && ((hour >= 8 && hour <= 12) || (hour >= 14 && hour <= 17))) {
                resultText = "Best Focus Window:\nThis is your best focus window! Tackle key tasks now.";
            } else if (energy >= 5 && hour >= 8 && hour <= 18) {
                resultText = "Good Window:\nYou can get good work done. Prioritize mid-level tasks.";
            } else {
                resultText = "Low Window:\nFocus is low. Schedule deep work for a higher-energy time.";
            }

            textFocusWindowResult.setText(resultText);
            btnCopy.setVisibility(resultText.contains("Window:") ? View.VISIBLE : View.GONE);
            btnShare.setVisibility(resultText.contains("Window:") ? View.VISIBLE : View.GONE);

        } catch (NumberFormatException e) {
            resultText = "Please enter valid numbers.";
            textFocusWindowResult.setText(resultText);
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty() || !resultText.contains("Window:")) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FocusWindow Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty() || !resultText.contains("Window:")) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextEnergyLevel.setText("");
        editTextTimeOfDay.setText("");
        resultText = "";
        textFocusWindowResult.setText("Best focus window will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}