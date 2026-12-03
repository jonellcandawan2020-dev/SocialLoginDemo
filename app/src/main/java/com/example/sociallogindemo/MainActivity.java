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

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().setNavigationBarColor(Color.rgb(10,35,39));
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
        t.setGravity(Gravity.CENTER);
        t.setIncludeFontPadding(true);
        if (bold) t.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        else t.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
        return t;
    }

    private void addSpace(LinearLayout parent, float weight) {
        parent.addView(new Space(this), new LinearLayout.LayoutParams(1, 0, weight));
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
        e.setInputType(isPassword ? 129 : 33);
        return e;
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setClipToPadding(false);
        scroll.setBackground(new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(28,29,34), Color.rgb(14,31,47), Color.rgb(9,43,37)}));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(16, 0, 16, 18);
        scroll.addView(page, new ScrollView.LayoutParams(-1, -1));

        // Weighted spaces keep the composition aligned to the full screen height.
        addSpace(page, 1.45f);

        TextView logo = label("f", 58, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        logo.setIncludeFontPadding(true);
        logo.setPadding(0, 2, 0, 0);
        logo.setBackground(shape(blue, 100, 0, 0));
        page.addView(logo, new LinearLayout.LayoutParams(64, 64));

        addSpace(page, 1.0f);

        EditText email = field("Mobile number or email address", false);
        page.addView(email, new LinearLayout.LayoutParams(-1, 60));

        LinearLayout.LayoutParams fieldGap = new LinearLayout.LayoutParams(-1, 60);
        fieldGap.topMargin = 13;
        EditText password = field("Password", true);
        page.addView(password, fieldGap);

        LinearLayout.LayoutParams loginGap = new LinearLayout.LayoutParams(-1, 54);
        loginGap.topMargin = 13;
        TextView login = label("Log In", 17, Color.WHITE, false);
        login.setBackground(shape(blue, 40, 0, 0));
        page.addView(login, loginGap);
        login.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only — Facebook sign-in is not available.", Toast.LENGTH_SHORT).show());

        LinearLayout.LayoutParams forgotGap = new LinearLayout.LayoutParams(-1, 42);
        forgotGap.topMargin = 8;
        TextView forgot = label("Forgotten Password?", 15, Color.WHITE, true);
        page.addView(forgot, forgotGap);
        forgot.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only.", Toast.LENGTH_SHORT).show());

        addSpace(page, 1.0f);

        TextView create = label("Create new account", 17, blue, false);
        create.setBackground(shape(Color.TRANSPARENT, 40, blue, 2));
        page.addView(create, new LinearLayout.LayoutParams(-1, 48));
        create.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only.", Toast.LENGTH_SHORT).show());

        addSpace(page, 0.20f);

        TextView meta = label("∞ Meta", 21, Color.rgb(230,235,240), true);
        page.addView(meta, new LinearLayout.LayoutParams(-1, 36));

        addSpace(page, 0.20f);
        setContentView(scroll);
    }
}