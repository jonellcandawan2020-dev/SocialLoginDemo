package com.example.sociallogindemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.*;

public class MainActivity extends Activity {
    private final int blue = Color.rgb(24,119,242);
    private final int pale = Color.rgb(230,235,240);

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().setNavigationBarColor(Color.rgb(12,31,39));
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                View.SYSTEM_UI_FLAG_FULLSCREEN);
        buildScreen();
    }

    private GradientDrawable shape(int color, int radius, int stroke, int strokeWidth) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        if (stroke != 0) d.setStroke(strokeWidth, stroke);
        return d;
    }

    private TextView label(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private void addGap(LinearLayout parent, int height) {
        parent.addView(new View(this), new LinearLayout.LayoutParams(1, height));
    }

    private EditText field(String hint, boolean isPassword) {
        EditText e = new EditText(this);
        e.setSingleLine(true);
        e.setTextSize(16);
        e.setTextColor(Color.WHITE);
        e.setHintTextColor(Color.rgb(139,151,160));
        e.setHint(hint);
        e.setPadding(17, 0, 17, 0);
        e.setBackground(shape(Color.rgb(25,43,51), 20, Color.rgb(69,91,104), 2));
        if (isPassword) e.setInputType(129);
        else e.setInputType(33);
        return e;
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackground(new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(28,29,34), Color.rgb(14,31,47), Color.rgb(9,43,37)}));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(17, 0, 17, 24);
        scroll.addView(page, new ScrollView.LayoutParams(-1, -1));

        addGap(page, 122);

        TextView logo = label("f", 76, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        logo.setPadding(0, 0, 0, 8);
        logo.setBackground(shape(blue, 100, 0, 0));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(63, 63);
        page.addView(logo, lp);

        addGap(page, 64);

        EditText email = field("Mobile number or email address", false);
        page.addView(email, new LinearLayout.LayoutParams(-1, 62));

        addGap(page, 13);

        EditText password = field("Password", true);
        page.addView(password, new LinearLayout.LayoutParams(-1, 62));

        addGap(page, 13);

        TextView login = label("Log In", 17, Color.WHITE, false);
        login.setBackground(shape(blue, 40, 0, 0));
        page.addView(login, new LinearLayout.LayoutParams(-1, 46));
        login.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only — Facebook sign-in is not available.", Toast.LENGTH_SHORT).show());

        addGap(page, 17);

        TextView forgot = label("Forgotten Password?", 15, Color.WHITE, true);
        page.addView(forgot, new LinearLayout.LayoutParams(-1, 36));
        forgot.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only.", Toast.LENGTH_SHORT).show());

        addGap(page, 87);

        TextView create = label("Create new account", 17, blue, false);
        create.setBackground(shape(Color.TRANSPARENT, 40, blue, 2));
        page.addView(create, new LinearLayout.LayoutParams(-1, 47));
        create.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only.", Toast.LENGTH_SHORT).show());

        addGap(page, 20);

        TextView meta = label("∞ Meta", 21, pale, true);
        page.addView(meta, new LinearLayout.LayoutParams(-1, 34));

        setContentView(scroll);
    }
}