package com.xm.adorcam.utils.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SharedPreferencesUtils {
    private final String TAG = "SharedPreferencesUtils";
    private SharedPreferences.Editor mEditor;
    private SharedPreferences mSharedPreferences;

    public SharedPreferencesUtils(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getApplicationContext().getPackageName(), 0);
        this.mSharedPreferences = sharedPreferences;
        this.mEditor = sharedPreferences.edit();
    }

    public SharedPreferencesUtils(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.mSharedPreferences = sharedPreferences;
        this.mEditor = sharedPreferences.edit();
    }

    public void saveBoolean(String str, boolean z) {
        this.mEditor.putBoolean(str, z).commit();
    }

    public boolean getBoolean(String str, boolean z) {
        return this.mSharedPreferences.getBoolean(str, z);
    }

    public void saveInt(String str, int i) {
        this.mEditor.putInt(str, i).commit();
    }

    public int getInt(String str, int i) {
        return this.mSharedPreferences.getInt(str, i);
    }

    public void saveFloat(String str, float f) {
        this.mEditor.putFloat(str, f).commit();
    }

    public float getFloat(String str, float f) {
        return this.mSharedPreferences.getFloat(str, f);
    }

    public void saveString(String str, String str2) {
        this.mEditor.putString(str, str2).commit();
    }

    public String getString(String str, String str2) {
        return this.mSharedPreferences.getString(str, str2);
    }

    public String getString(String str) {
        return this.mSharedPreferences.getString(str, null);
    }

    public void saveLong(String str, long j) {
        this.mEditor.putLong(str, j).commit();
    }

    public long getLong(String str, long j) {
        return this.mSharedPreferences.getLong(str, j);
    }

    public long getLong(String str) {
        return this.mSharedPreferences.getLong(str, 0L);
    }

    public void saveObject(String str, Object obj) {
        saveString(str, new Gson().toJson(obj));
    }

    public <T> T getObject(String str, Class<T> cls) {
        String string = getString(str, "");
        if (string == null || string.isEmpty()) {
            return null;
        }
        try {
            return (T) new Gson().fromJson(string, (Class) cls);
        } catch (Exception e) {
            Log.d("SharedPreferencesUtils", e.toString());
            return null;
        }
    }

    public <T> void saveList(String str, List<T> list) {
        saveString(str, new Gson().toJson(list));
    }

    public <T> List<T> getList(String str, TypeToken<List<T>> typeToken) {
        String string = getString(str, "");
        if (string == null || string.isEmpty()) {
            return null;
        }
        try {
            return (List) new Gson().fromJson(string, typeToken.getType());
        } catch (Exception e) {
            Log.d("SharedPreferencesUtils", e.toString());
            return null;
        }
    }

    public void clearAll() {
        this.mEditor.clear();
        this.mEditor.commit();
    }

    public void clearKey(String str) {
        this.mEditor.remove(str);
        this.mEditor.commit();
    }
}
