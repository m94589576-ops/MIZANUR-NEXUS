
package com.mizanur.nexus;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private ProgressBar progressBar;
    private TextView urlText;

    private SearchEngineManager searchEngineManager;
    private TabManager tabManager;
    private BookmarkManager bookmarkManager;
    private HistoryManager historyManager;
    private NexusDownloadManager nexusDownloadManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        searchEngineManager = new SearchEngineManager(this);
        tabManager = new TabManager();
        bookmarkManager = new BookmarkManager(this);
        historyManager = new HistoryManager(this);
        nexusDownloadManager = new NexusDownloadManager(this);

        createBrowserView();
        setupBackButton();

        tabManager.createTab(
                "https://www.google.com",
                false
        );

        webView.loadUrl(tabManager.getCurrentTab().getUrl());
    }

    private void createBrowserView() {

        android.widget.LinearLayout root =
                new android.widget.LinearLayout(this);

        root.setOrientation(
                android.widget.LinearLayout.VERTICAL
        );

        root.setBackgroundColor(
                android.graphics.Color.rgb(5, 7, 13)
        );

        urlText = new TextView(this);
        urlText.setTextColor(
                android.graphics.Color.WHITE
        );
        urlText.setTextSize(15);
        urlText.setPadding(20, 16, 20, 16);
        urlText.setText("MIZANUR NEXUS");

        progressBar = new ProgressBar(
                this, null,
                android.R.attr.progressBarStyleHorizontal
        );

        progressBar.setMax(100);
        progressBar.setProgressTintList(
                android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.rgb(34, 228, 255)
                )
        );

        webView = new WebView(this);

        WebSettings settings = webView.getSettings();

        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(true);

        webView.setBackgroundColor(
                android.graphics.Color.WHITE
        );

        webView.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(
                    WebView view,
                    String url
            ) {
                return false;
            }

            @Override
            public void onPageFinished(
                    WebView view,
                    String url
            ) {
                super.onPageFinished(view, url);

                urlText.setText(url);

                BrowserTab tab = tabManager.getCurrentTab();

                if (tab != null && !tab.isPrivateTab()) {
                    tab.setUrl(url);
                    tab.setTitle(view.getTitle());
                    historyManager.addHistory(
                            view.getTitle(), url
                    );
                }
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(
                    WebView view,
                    int newProgress
            ) {
                progressBar.setProgress(newProgress);

                progressBar.setVisibility(
                        newProgress == 100
                                ? View.GONE
                                : View.VISIBLE
                );
            }
        });

        webView.setDownloadListener(
                (url, userAgent, contentDisposition, mimeType, contentLength) -> {

                    nexusDownloadManager.downloadFile(
                            url,
                            userAgent,
                            contentDisposition,
                            mimeType
                    );
                }
        );

        root.addView(urlText);

        root.addView(
                progressBar,
                new android.widget.LinearLayout.LayoutParams(
                        android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                        4
                )
        );

        root.addView(
                webView,
                new android.widget.LinearLayout.LayoutParams(
                        android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
                        0,
                        1
                )
        );

        setContentView(root);
    }

    public void searchOrOpen(String input) {

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        String text = input.trim();
        String url;

        if (text.matches("(?i)^https?://.*")) {
            url = text;
        } else if (text.matches(
                "(?i)^([a-z0-9-]+\\.)+[a-z]{2,}(/.*)?$"
        )) {
            url = "https://" + text;
        } else {
            url = searchEngineManager.createSearchUrl(text);
        }

        webView.loadUrl(url);
    }

    public void goHome() {
        webView.loadUrl("https://www.google.com");
    }

    public void reloadPage() {
        webView.reload();
    }

    public void stopLoading() {
        webView.stopLoading();
    }

    public void goForward() {
        if (webView.canGoForward()) {
            webView.goForward();
        }
    }

    public void addCurrentBookmark() {
        bookmarkManager.addBookmark(
                webView.getTitle(),
                webView.getUrl()
        );
    }

    private void setupBackButton() {

        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        if (webView != null
                                && webView.canGoBack()) {
                            webView.goBack();
                        } else {
                            finish();
                        }
                    }
                }
        );
    }

    @Override
    protected void onDestroy() {

        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }
}
