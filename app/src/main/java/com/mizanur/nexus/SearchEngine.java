
package com.mizanur.nexus;

import java.net.URLEncoder;
import java.io.UnsupportedEncodingException;

public enum SearchEngine {

    GOOGLE("Google", "https://www.google.com/search?q="),
    BING("Microsoft Bing", "https://www.bing.com/search?q="),
    DUCKDUCKGO("DuckDuckGo", "https://duckduckgo.com/?q="),
    BRAVE("Brave Search", "https://search.brave.com/search?q="),
    YAHOO("Yahoo", "https://search.yahoo.com/search?p="),
    ECOSIA("Ecosia", "https://www.ecosia.org/search?q=");

    private final String displayName;
    private final String searchUrl;

    SearchEngine(String displayName, String searchUrl) {
        this.displayName = displayName;
        this.searchUrl = searchUrl;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getSearchUrl() {
        return searchUrl;
    }

    public String search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return searchUrl;
        }

        try {
            String encodedQuery = URLEncoder.encode(
                query.trim(),
                "UTF-8"
            );

            return searchUrl + encodedQuery;

        } catch (UnsupportedEncodingException exception) {
            throw new IllegalStateException(
                "UTF-8 encoding is not supported", exception
            );
        }
    }

    public static SearchEngine fromName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return GOOGLE;
        }

        try {
            return SearchEngine.valueOf(
                name.trim().toUpperCase()
            );
        } catch (IllegalArgumentException exception) {
            return GOOGLE;
        }
    }
}
