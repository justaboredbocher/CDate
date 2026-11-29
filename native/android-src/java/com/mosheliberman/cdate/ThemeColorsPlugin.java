package com.mosheliberman.cdate;

import android.content.res.Resources;
import android.os.Build;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * App version 11: the phone's own colour scheme (Android 12+ "Wallpaper & style" / Material You).
 * get() returns the five tonal palettes Android builds from the user's chosen wallpaper colours and style
 * (accent1/2/3, neutral1/2), each as tone -> "#rrggbb". They follow whatever the user picked in the settings.
 * Older Android versions answer {ok:false}.
 */
@CapacitorPlugin(name = "ThemeColors")
public class ThemeColorsPlugin extends Plugin {
    private static final int[] TONES = {0, 10, 50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000};
    private static final String[] PALS = {"accent1", "accent2", "accent3", "neutral1", "neutral2"};

    @PluginMethod
    public void get(PluginCall call) {
        JSObject r = new JSObject();
        r.put("sdk", Build.VERSION.SDK_INT);
        if (Build.VERSION.SDK_INT < 31) {
            r.put("ok", false);
            call.resolve(r);
            return;
        }
        Resources res = getContext().getResources();
        boolean any = false;
        for (String p : PALS) {
            JSObject pal = new JSObject();
            for (int t : TONES) {
                int id = res.getIdentifier("system_" + p + "_" + t, "color", "android");
                if (id == 0) continue;
                try {
                    int c = getContext().getColor(id);
                    pal.put(String.valueOf(t), String.format("#%06x", c & 0xffffff));
                    any = true;
                } catch (Exception ignored) {
                }
            }
            r.put(p, pal);
        }
        r.put("ok", any);
        call.resolve(r);
    }
}
