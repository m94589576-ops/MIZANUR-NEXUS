
package com.mizanur.nexus;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class HistoryManager {

    private static final String PREFS_NAME = "mizanur_nexus_history";
    private static final String KEY_HISTORY = "browser_history";
    private static final int MAX_HISTORY = 500;

    private final SharedPreferences preferences;

    public HistoryManager(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static class HistoryItem {
        private final String title;
        private final String url;
        private final long visitedAt;

        public HistoryItem(String title, String url, long visitedAt) {
            this.title = title;
            this.url = url;
            this.visitedAt = visitedAt;
        }

        public String getTitle() {
            return title;
        }

        public String getUrl() {
            return url;
        }

        public long getVisitedAt() {
            return visitedAt;
        }
    }

    public void addHistory(String title, String url) {
        if (url == null || url.trim().isEmpty()) {
            return;
        }

        List<HistoryItem> history = getHistory();

        String safeTitle = (title == null || title.trim().isEmpty())
                ? url : title.trim();

        history.add(0, new HistoryItem(
                safeTitle, url.trim(), System.currentTimeMillis()
        ));

        if (history.size() > MAX_HISTORY) {
            history = new ArrayList<>(
                    history.subList(0, MAX_HISTORY)
            );
        }

        saveHistory(history);
    }

    public List<HistoryItem> getHistory() {
        List<HistoryItem> history = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(
                    preferences.getString(KEY_HISTORY, "[]")
            );

            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);

                history.add(new HistoryItem(
                        object.optString("title", "Website"),
                        object.optString("url", ""),
                        object.optLong("visitedAt", 0)
                ));
            }

        } catch (JSONException exception) {
            exception.printStackTrace();
        }

        return history;
    }

    public void clearHistory() {
        preferences.edit().remove(KEY_HISTORY).apply();
    }

    private void saveHistory(List<HistoryItem> history) {
        JSONArray array = new JSONArray();

        try {
            for (HistoryItem item : history) {
                JSONObject object = new JSONObject();

                object.put("title", item.getTitle());
                object.put("url", item.getUrl());
                object.put("visitedAt", item.getVisitedAt());

                array.put(object);
            }

            preferences.edit()
                    .putString(KEY_HISTORY, array.toString())
                    .apply();

        } catch (JSONException exception) {
            exception.printStackTrace();
        }
    }
}
