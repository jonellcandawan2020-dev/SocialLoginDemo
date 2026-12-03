package com.example.sociallogindemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;

public class MainActivity extends Activity {
    private EditText username, password;
    private int blue = Color.rgb(24,119,242);

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        buildScreen();
    }

    private GradientDrawable rounded(int color, int radius, int strokeColor) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        if (strokeColor != 0) d.setStroke(2, strokeColor);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(28, 36, 28, 24);
        page.setBackgroundColor(Color.WHITE);
        scroll.addView(page);

        TextView logo = text("facebook", 38, blue, true);
        logo.setGravity(Gravity.CENTER);
        page.addView(logo, new LinearLayout.LayoutParams(-1, 80));

        TextView welcome = text("Welcome back", 18, Color.rgb(75,85,99), false);
        welcome.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(-1, 42);
        wp.bottomMargin = 28;
        page.addView(welcome, wp);

        username = new EditText(this);
        username.setSingleLine(true);
        username.setTextSize(16);
        username.setHint("Username or email");
        username.setPadding(18, 14, 18, 14);
        username.setBackground(rounded(Color.WHITE, 14, Color.rgb(210,216,223)));
        page.addView(username, new LinearLayout.LayoutParams(-1, 58));

        password = new EditText(this);
        password.setSingleLine(true);
        password.setTextSize(16);
        password.setHint("Password");
        password.setInputType(129);
        password.setPadding(18, 14, 18, 14);
        password.setBackground(rounded(Color.WHITE, 14, Color.rgb(210,216,223)));
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-1, 58);
        pp.topMargin = 14;
        page.addView(password, pp);

        Button login = new Button(this);
        login.setText("Log In");
        login.setTextColor(Color.WHITE);
        login.setTextSize(16);
        login.setAllCaps(false);
        login.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        login.setBackground(rounded(blue, 14, 0));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, 54);
        bp.topMargin = 20;
        page.addView(login, bp);

        TextView forgot = text("Forgot password?", 14, blue, false);
        forgot.setGravity(Gravity.CENTER);
        page.addView(forgot, new LinearLayout.LayoutParams(-1, 54));

        TextView note = text("DEMO LOGIN ONLY • No credentials are sent or stored", 11,
                Color.rgb(110,119,129), false);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1, 48);
        np.topMargin = 18;
        page.addView(note, np);

        login.setOnClickListener(v -> {
            ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE))
                    .hideSoftInputFromWindow(password.getWindowToken(), 0);
            String u = username.getText().toString().trim();
            String p = password.getText().toString();
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Enter a demo username and password.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Demo only: login is not connected to Facebook.", Toast.LENGTH_LONG).show();
            }
        });
        forgot.setOnClickListener(v ->
                Toast.makeText(this, "This demo has no password recovery service.", Toast.LENGTH_SHORT).show());

        setContentView(scroll);
    }
}
