
package com.mizanur.nexus;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class BookmarkManager {

    private static final String PREFS_NAME = "mizanur_nexus_bookmarks";
    private static final String KEY_BOOKMARKS = "saved_bookmarks";

    private final SharedPreferences preferences;

    public BookmarkManager(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static class Bookmark {
        private final String title;
        private final String url;

        public Bookmark(String title, String url) {
            this.title = title;
            this.url = url;
        }

        public String getTitle() {
            return title;
        }

        public String getUrl() {
            return url;
        }
    }

    public void addBookmark(String title, String url) {
        if (url == null || url.trim().isEmpty()) {
            return;
        }

        List<Bookmark> bookmarks = getBookmarks();

        for (Bookmark bookmark : bookmarks) {
            if (bookmark.getUrl().equals(url)) {
                return;
            }
        }

        String safeTitle = (title == null || title.trim().isEmpty())
                ? url : title.trim();

        bookmarks.add(new Bookmark(safeTitle, url.trim()));
        saveBookmarks(bookmarks);
    }

    public List<Bookmark> getBookmarks() {
        List<Bookmark> bookmarks = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(
                    preferences.getString(KEY_BOOKMARKS, "[]")
            );

            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);

                bookmarks.add(new Bookmark(
                        object.optString("title", "Website"),
                        object.optString("url", "")
                ));
            }

        } catch (JSONException exception) {
            exception.printStackTrace();
        }

        return bookmarks;
    }

    public void removeBookmark(String url) {
        List<Bookmark> bookmarks = getBookmarks();

        for (int i = bookmarks.size() - 1; i >= 0; i--) {
            if (bookmarks.get(i).getUrl().equals(url)) {
                bookmarks.remove(i);
            }
        }

        saveBookmarks(bookmarks);
    }

    public boolean isBookmarked(String url) {
        if (url == null) {
            return false;
        }

        for (Bookmark bookmark : getBookmarks()) {
            if (bookmark.getUrl().equals(url)) {
                return true;
            }
        }

        return false;
    }

    private void saveBookmarks(List<Bookmark> bookmarks) {
        JSONArray array = new JSONArray();

        try {
            for (Bookmark bookmark : bookmarks) {
                JSONObject object = new JSONObject();
                object.put("title", bookmark.getTitle());
                object.put("url", bookmark.getUrl());
                array.put(object);
            }

            preferences.edit()
                    .putString(KEY_BOOKMARKS, array.toString())
                    .apply();

        } catch (JSONException exception) {
            exception.printStackTrace();
        }
    }
}
