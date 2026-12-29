
package com.mizanur.nexus;

import java.util.ArrayList;
import java.util.List;

public class TabManager {

    private final List<BrowserTab> tabs = new ArrayList<>();
    private int currentIndex = -1;

    public BrowserTab createTab(String url, boolean privateTab) {
        BrowserTab tab = new BrowserTab(url, privateTab);
        tabs.add(tab);
        currentIndex = tabs.size() - 1;
        return tab;
    }

    public BrowserTab getCurrentTab() {
        if (currentIndex < 0 || currentIndex >= tabs.size()) {
            return null;
        }
        return tabs.get(currentIndex);
    }

    public List<BrowserTab> getTabs() {
        return new ArrayList<>(tabs);
    }

    public int getTabCount() {
        return tabs.size();
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public BrowserTab switchTo(int index) {
        if (index < 0 || index >= tabs.size()) {
            return null;
        }

        currentIndex = index;
        return tabs.get(currentIndex);
    }

    public BrowserTab switchTo(String id) {
        for (int i = 0; i < tabs.size(); i++) {
            if (tabs.get(i).getId().equals(id)) {
                currentIndex = i;
                return tabs.get(i);
            }
        }
        return null;
    }

    public BrowserTab closeTab(int index) {
        if (index < 0 || index >= tabs.size()) {
            return null;
        }

        tabs.remove(index);

        if (tabs.isEmpty()) {
            currentIndex = -1;
            return null;
        }

        if (index < currentIndex) {
            currentIndex--;
        } else if (index == currentIndex) {
            currentIndex = Math.min(index, tabs.size() - 1);
        }

        return getCurrentTab();
    }

    public BrowserTab closeTab(String id) {
        for (int i = 0; i < tabs.size(); i++) {
            if (tabs.get(i).getId().equals(id)) {
                return closeTab(i);
            }
        }
        return getCurrentTab();
    }

    public void closeAllTabs() {
        tabs.clear();
        currentIndex = -1;
    }
}
