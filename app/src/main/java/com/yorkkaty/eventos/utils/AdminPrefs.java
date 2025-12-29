package com.yorkkaty.eventos.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class AdminPrefs {
    private static final String PREFS = "ek_prefs";
    private static final String KEY_IS_ADMIN = "is_admin";

    // 👇 Correo del administrador oficial
    private static final String ADMIN_EMAIL = "Yorkat@gmail.com";

    // Lee si el modo admin está activo
    public static boolean isAdmin(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_IS_ADMIN, false);
    }

    // Guarda/actualiza el modo admin, solo si el correo coincide
    public static void setAdmin(Context ctx, String email, boolean value) {
        if (email != null && email.equalsIgnoreCase(ADMIN_EMAIL)) {
            SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            sp.edit().putBoolean(KEY_IS_ADMIN, value).apply();
        }
    }

    // Devuelve el correo oficial admin (para validaciones en otras Activities)
    public static String getAdminEmail() {
        return ADMIN_EMAIL;
    }
}


