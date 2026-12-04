package com.nightfall.quest;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private LinearLayout root;
    private final int purple = Color.rgb(174, 92, 255);
    private final int pale = Color.rgb(225, 196, 255);
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(5894 | 1024 | 512);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(12, 6, 23));
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 22, 28, 24);
        scroll.addView(root);
        setContentView(scroll);

        TextView heading = label("NIGHTFALL", 36, pale, true);
        heading.setGravity(Gravity.CENTER);
        root.addView(heading, new LinearLayout.LayoutParams(-1, 58));
        TextView sub = label("QUEST 2  •  ADB-STYLE VISUAL DEMO  •  V1.0", 13, purple, true);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub, new LinearLayout.LayoutParams(-1, 34));
        divider();

        section("VISUAL EFFECTS");
        toggle("Rainbow accents");
        toggle("Neon glow");
        toggle("Particle overlay (demo)");
        divider();

        section("MOVEMENT SETTINGS");
        slider("Movement preset (visual only)");
        slider("Sensitivity (visual only)");
        divider();

        section("CUSTOMIZATION");
        slider("Neon intensity");
        toggle("Compact menu layout");
        divider();

        section("ADB-STYLE CONSOLE");
        status = label("STATUS: DEMO MODE — NO ADB CONNECTION", 13, pale, true);
        root.addView(status);
        button("CHECK DEVICE STATUS", () -> status.setText("STATUS: LOCAL DEMO RUNNING"));
        button("CONNECT", () -> status.setText("ADB: NOT CONNECTED — EXTERNAL AUTHORIZED ADB REQUIRED"));
        button("DISCONNECT", () -> status.setText("STATUS: DISCONNECTED"));
        TextView note = label("This app is a standalone visual demo. Controls do not change Gorilla Tag or player movement.", 12, Color.LTGRAY, false);
        note.setPadding(4, 18, 4, 8);
        root.addView(note);
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(Gravity.CENTER_VERTICAL);
        return t;
    }
    private void section(String name) {
        TextView t = label(name, 19, pale, true);
        t.setPadding(2, 14, 2, 8); root.addView(t);
    }
    private void divider() {
        TextView line = new TextView(this);
        line.setBackgroundColor(Color.rgb(105, 42, 166));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 2);
        p.setMargins(0, 12, 0, 8); root.addView(line, p);
    }
    private void toggle(String name) {
        Switch s = new Switch(this); s.setText(name); s.setTextColor(Color.WHITE);
        s.setTextSize(16); s.setPadding(4, 7, 4, 7);
        s.setThumbTintList(android.content.res.ColorStateList.valueOf(pale));
        s.setTrackTintList(android.content.res.ColorStateList.valueOf(purple));
        root.addView(s, new LinearLayout.LayoutParams(-1, 52));
    }
    private void slider(String name) {
        TextView t = label(name, 15, Color.WHITE, false); t.setPadding(4, 8, 4, 0); root.addView(t);
        SeekBar b = new SeekBar(this); b.setMax(100); b.setProgress(50);
        b.setProgressTintList(android.content.res.ColorStateList.valueOf(purple));
        b.setThumbTintList(android.content.res.ColorStateList.valueOf(pale));
        root.addView(b, new LinearLayout.LayoutParams(-1, 42));
    }
    private void button(String text, Runnable action) {
        Button b = new Button(this); b.setText(text); b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        GradientDrawable bg = new GradientDrawable(); bg.setColor(Color.rgb(91, 35, 145)); bg.setCornerRadius(18);
        b.setBackground(bg); b.setOnClickListener(v -> action.run());
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, 54); p.setMargins(0, 6, 0, 6); root.addView(b, p);
    }
}
