package com.avya.creat;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Context;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.view.WindowManager;

public class MainActivity extends AppCompatActivity {

    private Button btnCheckScreen, btnCopyScreenCheck, btnShareScreenCheck, btnResetScreenCheck;
    private CardView resultCardScreenCheck;
    private TextView textResolution, textDPR, textRefreshRate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCheckScreen = findViewById(R.id.btnCheckScreen);
        btnCopyScreenCheck = findViewById(R.id.btnCopyScreenCheck);
        btnShareScreenCheck = findViewById(R.id.btnShareScreenCheck);
        btnResetScreenCheck = findViewById(R.id.btnResetScreenCheck);
        resultCardScreenCheck = findViewById(R.id.resultCardScreenCheck);
        textResolution = findViewById(R.id.textResolution);
        textDPR = findViewById(R.id.textDPR);
        textRefreshRate = findViewById(R.id.textRefreshRate);

        btnCheckScreen.setOnClickListener(v -> {
            DisplayMetrics metrics = new DisplayMetrics();
            WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
            Display display = wm.getDefaultDisplay();
            display.getRealMetrics(metrics);

            int width = metrics.widthPixels;
            int height = metrics.heightPixels;
            float dpr = metrics.density;
            float refreshRate = display.getRefreshRate();

            textResolution.setText("Resolution: " + width + " × " + height + " px");
            textDPR.setText("DPR: " + dpr);
            textRefreshRate.setText("Refresh Rate: " + String.format("%.1f Hz", refreshRate));
            resultCardScreenCheck.setVisibility(View.VISIBLE);
        });

        btnCopyScreenCheck.setOnClickListener(v -> {
            String result = textResolution.getText().toString() + "\n"
                    + textDPR.getText().toString() + "\n"
                    + textRefreshRate.getText().toString();
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                ClipData clip = ClipData.newPlainText("ScreenCheck Result", result);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(MainActivity.this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShareScreenCheck.setOnClickListener(v -> {
            String result = textResolution.getText().toString() + "\n"
                    + textDPR.getText().toString() + "\n"
                    + textRefreshRate.getText().toString();
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });

        btnResetScreenCheck.setOnClickListener(v -> {
            // Reset values only (do not hide the result card)
            textResolution.setText("Resolution: --");
            textDPR.setText("DPR: --");
            textRefreshRate.setText("Refresh Rate: --");
        });
    }
}
