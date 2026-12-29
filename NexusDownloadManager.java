public class NexusDownloadManager {
package com.mizanur.nexus;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.webkit.CookieManager;
import android.webkit.URLUtil;

public class NexusDownloadManager {

    private final Context context;
    private final DownloadManager downloadManager;

    public NexusDownloadManager(Context context) {
        this.context = context.getApplicationContext();

        downloadManager = (DownloadManager)
                this.context.getSystemService(Context.DOWNLOAD_SERVICE);
    }

    public long downloadFile(
            String url,
            String userAgent,
            String contentDisposition,
            String mimeType
    ) {
        if (url == null || url.trim().isEmpty()
                || downloadManager == null) {
            return -1;
        }

        try {
            DownloadManager.Request request =
                    new DownloadManager.Request(Uri.parse(url));

            request.setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
            );

            request.setAllowedOverMetered(true);
            request.setAllowedOverRoaming(false);

            String fileName = URLUtil.guessFileName(
                    url, contentDisposition, mimeType
            );

            request.setDestinationInExternalPublicDir(
                    Environment.DIRECTORY_DOWNLOADS,
                    fileName
            );

            if (mimeType != null && !mimeType.isEmpty()) {
                request.setMimeType(mimeType);
            }

            if (userAgent != null && !userAgent.isEmpty()) {
                request.addRequestHeader("User-Agent", userAgent);
            }

            String cookies = CookieManager.getInstance()
                    .getCookie(url);

            if (cookies != null && !cookies.isEmpty()) {
                request.addRequestHeader("Cookie", cookies);
            }

            return downloadManager.enqueue(request);

        } catch (Exception exception) {
            exception.printStackTrace();
            return -1;
        }
    }
}
