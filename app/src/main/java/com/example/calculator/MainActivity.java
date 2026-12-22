package com.example.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final Calc calc = new Calc();

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setFitsSystemWindows(true);

        TextView screen = new TextView(this);
        screen.setText("0");
        screen.setTextSize(48);
        screen.setGravity(Gravity.END | Gravity.BOTTOM);
        screen.setPadding(32, 32, 32, 32);
        root.addView(screen, new LinearLayout.LayoutParams(-1, 0, 1.5f));

        String[][] keys = {
            {"C", "⌫", "%", "÷"}, {"7", "8", "9", "×"}, {"4", "5", "6", "−"},
            {"1", "2", "3", "+"}, {"±", "0", ".", "="}};
        for (String[] line : keys) {
            LinearLayout row = new LinearLayout(this);
            for (String key : line) {
                Button b = new Button(this);
                b.setText(key);
                b.setTextSize(24);
                b.setOnClickListener(v -> {
                    calc.press(key);
                    screen.setText(calc.display());
                });
                row.addView(b, new LinearLayout.LayoutParams(0, -1, 1));
            }
            root.addView(row, new LinearLayout.LayoutParams(-1, 0, 1));
        }
        setContentView(root);
    }
}
