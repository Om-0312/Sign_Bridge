package com.rakmo.sign.utils;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class SavedPhrasesManager {
    private static final String PREFS = "SavedPhrases";
    private static final String KEY_SET = "phrase_set";

    public static void addPhrase(Context ctx, String phrase) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = prefs.getStringSet(KEY_SET, new HashSet<>());
        set.add(phrase);
        prefs.edit().putStringSet(KEY_SET, set).apply();
    }

    public static Set<String> getAll(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return prefs.getStringSet(KEY_SET, new HashSet<>());
    }
}