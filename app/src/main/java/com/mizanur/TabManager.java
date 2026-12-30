
package com.mizanur.nexus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TabManager {

    private final List<BrowserTab> tabs;
    private int currentIndex;

    public TabManager() {
        tabs = new ArrayList<>();
        currentIndex = -1;

        createTab("", false);
    }

    public BrowserTab createTab(String url, boolean privateTab) {

        BrowserTab newTab = new BrowserTab(url, privateTab);

        tabs.add(newTab);
        currentIndex = tabs.size() - 1;

        return newTab;
    }

    public BrowserTab getCurrentTab() {

        if (currentIndex < 0 || currentIndex >= tabs.size()) {
            return null;
        }

        return tabs.get(currentIndex);
    }

    public List<BrowserTab> getTabs() {
        return Collections.unmodifiableList(
                new ArrayList<>(tabs)
        );
    }

    public int getTabCount() {
        return tabs.size();
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public boolean switchTo(int index) {

        if (index < 0 || index >= tabs.size()) {
            return false;
        }

        currentIndex = index;
        return true;
    }

    public boolean switchTo(String tabId) {

        if (tabId == null) {
            return false;
        }

        for (int i = 0; i < tabs.size(); i++) {

            if (tabs.get(i).getId().equals(tabId)) {
                currentIndex = i;
                return true;
            }
        }

        return false;
    }

    public boolean closeTab(int index) {

        if (index < 0 || index >= tabs.size()) {
            return false;
        }

        tabs.remove(index);

        if (tabs.isEmpty()) {
            currentIndex = -1;
            createTab("", false);
            return true;
        }

        if (index < currentIndex) {
            currentIndex--;
        } else if (index == currentIndex) {
            currentIndex = Math.min(index, tabs.size() - 1);
        }

        return true;
    }

    public boolean closeTab(String tabId) {

        if (tabId == null) {
            return false;
        }

        for (int i = 0; i < tabs.size(); i++) {

            if (tabs.get(i).getId().equals(tabId)) {
                return closeTab(i);
            }
        }

        return false;
    }

    public void closeAllTabs() {

        tabs.clear();
        currentIndex = -1;

        createTab("", false);
    }
}
