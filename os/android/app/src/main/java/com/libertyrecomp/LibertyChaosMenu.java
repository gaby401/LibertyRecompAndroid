package com.libertyrecomp;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;

/** Reference for retail GTA IV phone cheats. No guest memory writes or input injection. */
final class LibertyChaosMenu {
    private LibertyChaosMenu() {}
    private static final String[] LABELS = {
        "Health, armor and weapons", "Health and armor", "Weapons set 1",
        "Weapons set 2", "Remove wanted level", "Raise wanted level",
        "Change weather", "Spawn Annihilator", "Spawn Comet",
        "Spawn Turismo", "Spawn NRG-900", "Spawn Sanchez",
        "Spawn SuperGT", "Spawn Cognoscenti", "Spawn FBI Buffalo", "Spawn Jetmax"
    };
    private static final String[] NUMBERS = {
        "482-555-0100", "362-555-0100", "486-555-0150",
        "486-555-0100", "267-555-0100", "267-555-0150",
        "468-555-0100", "359-555-0100", "227-555-0175",
        "227-555-0147", "625-555-0100", "625-555-0150",
        "227-555-0168", "227-555-0142", "227-555-0100", "938-555-0100"
    };

    static void install(Activity activity) {
        if (activity.isFinishing()) return;
        Button button = new Button(activity);
        button.setText("MOD");
        button.setContentDescription("Open Liberty Chaos cheat reference");
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xCC243A56));
        button.setAlpha(0.85f);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        float density = activity.getResources().getDisplayMetrics().density;
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                Math.round(64 * density), Math.round(44 * density),
                Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        params.topMargin = Math.round(12 * density);
        button.setOnClickListener(v -> show(activity));
        activity.addContentView(button, params);
    }

    private static void show(Activity activity) {
        String[] rows = new String[LABELS.length];
        for (int i = 0; i < rows.length; i++) rows[i] = LABELS[i] + "  •  " + NUMBERS[i];
        new AlertDialog.Builder(activity)
                .setTitle("Liberty Chaos — Story mode")
                .setItems(rows, (dialog, which) -> new AlertDialog.Builder(activity)
                        .setTitle(LABELS[which])
                        .setMessage("Dial " + NUMBERS[which] + " on Niko's in-game phone. "
                                + "Cheats may affect achievements. Use a separate save. "
                                + "This reference does not execute cheats automatically.")
                        .setPositiveButton("OK", null).show())
                .setNegativeButton("Close", null)
                .show();
    }
}
