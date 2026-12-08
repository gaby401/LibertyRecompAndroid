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
        button.setContentDescription("Open Liberty Chaos story trainer");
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
        new AlertDialog.Builder(activity).setTitle("LIBERTY CHAOS | Story trainer")
                .setItems(new String[]{"Player • Health, armor, cash", "Police • Wanted level", "Weapons • Phone codes", "Vehicles • Phone codes", "World • Weather code", "All phone cheats"}, (dialog, which) -> {
                    switch (which) {
                        case 0: actions(activity, "Player", new String[]{"Full health + armor", "Restore health", "Add armor", "Add $10,000"}, new String[]{"heal_armor", "heal", "armor", "cash"}); break;
                        case 1: actions(activity, "Police", new String[]{"Clear wanted level", "Set 3 stars", "Set 6 stars"}, new String[]{"clear_wanted", "wanted_3", "wanted_6"}); break;
                        case 2: references(activity, "Weapons", 0, 4); break;
                        case 3: references(activity, "Vehicles", 7, 16); break;
                        case 4: references(activity, "World", 6, 7); break;
                        default: showReference(activity);
                    }
                }).setNegativeButton("Resume game", null).show();
    }

    private static void actions(Activity activity, String title, String[] labels, String[] commands) {
        new AlertDialog.Builder(activity).setTitle(title + " | Direct actions")
                .setItems(labels, (dialog, which) -> queue(activity, commands[which]))
                .setNegativeButton("Back", (dialog, which) -> show(activity)).show();
    }

    private static void references(Activity activity, String title, int from, int to) {
        String[] rows = new String[to - from];
        for (int i = from; i < to; i++) rows[i - from] = LABELS[i] + "  •  " + NUMBERS[i];
        new AlertDialog.Builder(activity).setTitle(title + " | Manual phone codes")
                .setItems(rows, (dialog, which) -> {
                    int i = from + which;
                    new AlertDialog.Builder(activity).setTitle(LABELS[i])
                            .setMessage("Dial " + NUMBERS[i] + " on Niko's phone. Use a separate save.")
                            .setPositiveButton("OK", null).show();
                }).setNegativeButton("Back", (dialog, which) -> show(activity)).show();
    }

    private static void queue(Activity activity, String action) {
        java.io.File root = activity.getExternalFilesDir(null);
        if (root == null) root = activity.getFilesDir();
        java.io.File request = new java.io.File(root, "chaos_request.txt");
        java.io.File result = new java.io.File(root, "chaos_result.txt");
        if (request.exists()) {
            android.widget.Toast.makeText(activity, "Previous request pending", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }
        java.io.File temp = new java.io.File(root, "chaos_request.tmp");
        try {
            java.nio.file.Files.deleteIfExists(result.toPath());
            java.nio.file.Files.write(temp.toPath(), action.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            java.nio.file.Files.move(temp.toPath(), request.toPath(), java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            android.widget.Toast.makeText(activity, "Requested — return to free roam", android.widget.Toast.LENGTH_SHORT).show();
            android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
            handler.postDelayed(new Runnable() {
                int checks = 0;
                @Override public void run() {
                    if (activity.isFinishing() || activity.isDestroyed()) return;
                    if (result.isFile()) {
                        try {
                            String message = new String(java.nio.file.Files.readAllBytes(result.toPath()), java.nio.charset.StandardCharsets.UTF_8);
                            if (!message.isEmpty()) {
                                android.widget.Toast.makeText(activity, message, android.widget.Toast.LENGTH_LONG).show();
                                return;
                            }
                        } catch (java.io.IOException ignored) {}
                    }
                    if (++checks < 20) handler.postDelayed(this, 250);
                    else android.widget.Toast.makeText(activity, "No response yet — check game state", android.widget.Toast.LENGTH_LONG).show();
                }
            }, 250);
        } catch (java.io.IOException e) {
            android.widget.Toast.makeText(activity, "Cannot queue action: " + e.getMessage(), android.widget.Toast.LENGTH_LONG).show();
        }
    }

    private static void showReference(Activity activity) {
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
