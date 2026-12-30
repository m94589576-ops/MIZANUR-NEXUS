
package com.mizanur.nexus;

import android.content.Context;
import android.content.SharedPreferences;

public final class SearchEngineManager {

    private static final String PREFS_NAME =
            "mizanur_nexus_settings";

    private static final String KEY_SEARCH_ENGINE =
            "default_search_engine";

    private SearchEngineManager() {
        // Utility class
    }

    public static SearchEngine getDefaultEngine(
            Context context) {

        if (context == null) {
            return SearchEngine.GOOGLE;
        }

        SharedPreferences preferences =
                context.getApplicationContext()
                        .getSharedPreferences(
                                PREFS_NAME,
                                Context.MODE_PRIVATE
                        );

        String savedName = preferences.getString(
                KEY_SEARCH_ENGINE,
                SearchEngine.GOOGLE.name()
        );

        return SearchEngine.fromName(savedName);
    }

    public static void setDefaultEngine(
            Context context,
            SearchEngine engine) {

        if (context == null || engine == null) {
            return;
        }

        SharedPreferences preferences =
                context.getApplicationContext()
                        .getSharedPreferences(
                                PREFS_NAME,
                                Context.MODE_PRIVATE
                        );

        preferences.edit()
                .putString(KEY_SEARCH_ENGINE, engine.name())
                .apply();
    }

    public static String getEngineName(Context context) {
        return getDefaultEngine(context).getDisplayName();
    }

    public static String createSearchUrl(
            Context context,
            String query) {

        if (query == null || query.trim().isEmpty()) {
            return "";
        }

        return getDefaultEngine(context).search(query);
    }
}
