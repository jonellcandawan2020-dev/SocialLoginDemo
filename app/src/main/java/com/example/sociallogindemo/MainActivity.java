package com.example.sociallogindemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.*;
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
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        return t;
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }

    // Draw the Facebook mark as artwork instead of relying on a clipped text glyph.
    private class FacebookMark extends View {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        FacebookMark() { super(MainActivity.this); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float cx = getWidth()/2f, cy = getHeight()/2f, r = dp(32);
            p.setStyle(Paint.Style.FILL);
            p.setColor(blue);
            c.drawCircle(cx, cy, r, p);
            p.setColor(Color.WHITE);
            p.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
            p.setTextSize(dp(79));
            p.setTextAlign(Paint.Align.CENTER);
            Paint.FontMetrics fm = p.getFontMetrics();
            float baseline = cy - (fm.ascent + fm.descent)/2f + dp(10);
            c.drawText("f", cx, baseline, p);
        }
    }

    // Draw the Meta infinity mark and wordmark independently so neither can be clipped.
    private class MetaMark extends View {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        MetaMark() { super(MainActivity.this); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float d = getResources().getDisplayMetrics().density;
            float h = getHeight(), left = (getWidth() - dp(112))/2f;
            p.setColor(Color.rgb(230,235,240));
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(dp(3.2f));
            p.setStrokeCap(Paint.Cap.ROUND);
            p.setStrokeJoin(Paint.Join.ROUND);
            Path infinity = new Path();
            infinity.moveTo(left + dp(20), h/2f);
            infinity.cubicTo(left + dp(8), h/2f - dp(15), left + dp(1), h/2f - dp(2), left + dp(9), h/2f + dp(8));
            infinity.cubicTo(left + dp(17), h/2f + dp(18), left + dp(26), h/2f - dp(16), left + dp(34), h/2f - dp(7));
            infinity.cubicTo(left + dp(43), h/2f + dp(4), left + dp(33), h/2f + dp(17), left + dp(25), h/2f + dp(8));
            c.drawPath(infinity, p);
            p.setStyle(Paint.Style.FILL);
            p.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
            p.setTextSize(dp(21));
            p.setTextAlign(Paint.Align.LEFT);
            c.drawText("Meta", left + dp(47), h/2f - (p.ascent()+p.descent())/2f, p);
        }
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
        e.setPadding(dp(17), 0, dp(17), 0);
        e.setBackground(shape(Color.rgb(25,43,51), dp(20), Color.rgb(69,91,104), dp(2)));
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
        page.setPadding(dp(16), 0, dp(16), dp(18));
        scroll.addView(page, new ScrollView.LayoutParams(-1, -1));

        addSpace(page, 1.45f);

        FacebookMark facebook = new FacebookMark();
        page.addView(facebook, new LinearLayout.LayoutParams(dp(72), dp(72)));

        addSpace(page, 1.0f);

        EditText email = field("Mobile number or email address", false);
        page.addView(email, new LinearLayout.LayoutParams(-1, dp(60)));

        LinearLayout.LayoutParams fieldGap = new LinearLayout.LayoutParams(-1, dp(60));
        fieldGap.topMargin = dp(13);
        EditText password = field("Password", true);
        page.addView(password, fieldGap);

        LinearLayout.LayoutParams loginGap = new LinearLayout.LayoutParams(-1, dp(54));
        loginGap.topMargin = dp(13);
        TextView login = label("Log In", 17, Color.WHITE, false);
        login.setBackground(shape(blue, dp(40), 0, 0));
        page.addView(login, loginGap);
        login.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only — Facebook sign-in is not available.", Toast.LENGTH_SHORT).show());

        LinearLayout.LayoutParams forgotGap = new LinearLayout.LayoutParams(-1, dp(42));
        forgotGap.topMargin = dp(8);
        TextView forgot = label("Forgotten Password?", 15, Color.WHITE, true);
        page.addView(forgot, forgotGap);
        forgot.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only.", Toast.LENGTH_SHORT).show());

        addSpace(page, 1.0f);

        TextView create = label("Create new account", 17, blue, false);
        create.setBackground(shape(Color.TRANSPARENT, dp(40), blue, dp(2)));
        page.addView(create, new LinearLayout.LayoutParams(-1, dp(48)));
        create.setOnClickListener(v ->
                Toast.makeText(this, "Demo screen only.", Toast.LENGTH_SHORT).show());

        addSpace(page, 0.20f);

        MetaMark meta = new MetaMark();
        page.addView(meta, new LinearLayout.LayoutParams(dp(132), dp(40)));

        addSpace(page, 0.20f);
        setContentView(scroll);
    }
}