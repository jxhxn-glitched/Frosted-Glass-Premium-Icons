package com.gl1tched.frostedglassicons;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * Small, native help screen for the icon pack.
 *
 * The launcher reads icon definitions from appfilter.xml. This activity
 * only explains how to apply the pack; it does not apply icons itself.
 */
public final class MainActivity extends Activity {

    private static final int BACKGROUND = Color.rgb(12, 14, 18);
    private static final int SURFACE = Color.rgb(25, 29, 36);
    private static final int TEXT = Color.rgb(239, 242, 247);
    private static final int MUTED = Color.rgb(174, 183, 196);
    private static final int ACCENT = Color.rgb(151, 211, 230);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);
        getWindow().getDecorView().setSystemUiVisibility(0);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(32), dp(24), dp(28));
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        scroll.addView(page);

        TextView eyebrow = text("ICON PACK", 12, ACCENT);
        eyebrow.setLetterSpacing(0.18f);
        page.addView(eyebrow);

        TextView title = text("Frosted Glass Premium Icons", 28, TEXT);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(10), 0, dp(8));
        page.addView(title);

        TextView subtitle = text(
                "A complete dark glass icon set for your home screen.",
                15, MUTED);
        subtitle.setGravity(Gravity.CENTER);
        page.addView(subtitle);

        LinearLayout details = new LinearLayout(this);
        details.setOrientation(LinearLayout.VERTICAL);
        details.setPadding(dp(18), dp(18), dp(18), dp(18));
        details.setBackgroundColor(SURFACE);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        cardParams.topMargin = dp(28);
        page.addView(details, cardParams);

        TextView section = text("Apply with Lawnchair", 18, TEXT);
        details.addView(section);

        addStep(details, "1", "Long-press an empty area on your home screen.");
        addStep(details, "2", "Open Home settings, then General.");
        addStep(details, "3", "Choose Icon pack and select Frosted Glass Premium Icons.");

        TextView note = text(
                "Some launchers use different menus. Icon-pack support "
                + "depends on the launcher version.",
                13, MUTED);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        noteParams.topMargin = dp(18);
        details.addView(note, noteParams);

        TextView footer = text(
                "120 icons • Community launcher mappings",
                12, MUTED);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(24);
        page.addView(footer, footerParams);

        Button close = new Button(this);
        close.setText("Close");
        close.setTextColor(BACKGROUND);
        close.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(ACCENT));
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        buttonParams.topMargin = dp(20);
        page.addView(close, buttonParams);
        close.setOnClickListener(view -> finish());

        setContentView(scroll);
    }

    private void addStep(LinearLayout parent, String number, String message) {
        TextView step = text(number + "   " + message, 14, MUTED);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(16);
        parent.addView(step, params);
    }

    private TextView text(String value, float size, int color) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER_VERTICAL);
        return view;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
