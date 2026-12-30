
package com.mizanur.nexus;

import java.util.UUID;

public class BrowserTab {

    private final String id;
    private String url;
    private String title;
    private final boolean privateTab;
    private boolean loading;
    private int progress;

    public BrowserTab(String url, boolean privateTab) {
        this.id = UUID.randomUUID().toString();
        this.url = url == null ? "" : url;
        this.title = "New Tab";
        this.privateTab = privateTab;
        this.loading = false;
        this.progress = 0;
    }

    public String getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url == null ? "" : url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
        }
    }

    public boolean isPrivateTab() {
        return privateTab;
    }

    public boolean isLoading() {
        return loading;
    }

    public void setLoading(boolean loading) {
        this.loading = loading;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = Math.max(0, Math.min(100, progress));
    }
}
