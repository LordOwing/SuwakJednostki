package com.example.suwakjednostki;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvKg, tvLbs;
    SeekBar seekKg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvKg = findViewById(R.id.tvKg);
        tvLbs = findViewById(R.id.tvLbs);
        seekKg = findViewById(R.id.seekKg);

        seekKg.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvKg.setText("Waga: " + progress + " kg");
                double lbs = progress * 2.20462;
                tvLbs.setText(String.format("%.2f lbs", lbs));
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
}
