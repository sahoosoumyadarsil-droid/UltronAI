package com.sahoosoumyadarsil.ultron;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public final class MainActivity extends Activity {
    private static final String SERVER_URL = "server_url";
    private static final int MEDIA_PERMISSION_REQUEST = 41;

    private WebView webView;
    private Uri serverUri;
    private PermissionRequest pendingPermissionRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(Color.rgb(4, 5, 6));
        window.setNavigationBarColor(Color.rgb(4, 5, 6));

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.rgb(4, 5, 6));

        TextView serverButton = new TextView(this);
        serverButton.setText("ULTRON  ·  CHANGE SERVER");
        serverButton.setTextColor(Color.rgb(0, 229, 255));
        serverButton.setTextSize(12);
        serverButton.setGravity(Gravity.CENTER_VERTICAL);
        serverButton.setPadding(dp(18), 0, dp(18), 0);
        serverButton.setBackgroundColor(Color.rgb(10, 13, 16));
        serverButton.setOnClickListener(view -> showServerDialog(false));
        layout.addView(serverButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(4, 5, 6));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri target = request.getUrl();
                if (sameOrigin(serverUri, target)) return false;
                if (request.isForMainFrame() && request.hasGesture()) openExternal(target);
                return true;
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Uri target = Uri.parse(url);
                if (sameOrigin(serverUri, target)) return false;
                return true;
            }

            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                if (!sameOrigin(serverUri, Uri.parse(url))) view.stopLoading();
            }
        });
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onPermissionRequest(PermissionRequest request) {
                runOnUiThread(() -> requestMediaPermissions(request));
            }

            @Override
            public void onPermissionRequestCanceled(PermissionRequest request) {
                if (pendingPermissionRequest == request) pendingPermissionRequest = null;
            }
        });
        layout.addView(webView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        setContentView(layout);

        String savedUrl = getPreferences(MODE_PRIVATE).getString(SERVER_URL, "");
        Uri savedUri = parseServerUrl(savedUrl);
        if (savedUri != null) {
            serverUri = savedUri;
            webView.loadUrl(serverUri.toString());
        } else {
            showServerDialog(true);
        }
    }

    private void showServerDialog(boolean required) {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);
        input.setHint("https://your-device.your-tailnet.ts.net");
        input.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_VARIATION_URI);
        input.setText(serverUri == null ? "" : serverUri.toString());
        input.setSelection(input.length());
        int padding = dp(20);
        LinearLayout container = new LinearLayout(this);
        container.setPadding(padding, dp(8), padding, 0);
        container.addView(input);

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle("Connect to your ULTRON computer")
                .setMessage("Enter the HTTPS address from Tailscale Serve. HTTP connections are not supported.")
                .setView(container)
                .setPositiveButton("Connect", null);
        if (!required) builder.setNegativeButton("Cancel", null);
        AlertDialog dialog = builder.create();
        dialog.setCancelable(!required);
        dialog.setOnShowListener(ignored -> dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setOnClickListener(view -> {
                    Uri url = parseServerUrl(input.getText().toString().trim());
                    if (url == null) {
                        input.setError("Enter a valid HTTPS server URL");
                        return;
                    }
                    serverUri = url;
                    getPreferences(MODE_PRIVATE).edit().putString(SERVER_URL, url.toString()).apply();
                    webView.loadUrl(url.toString());
                    dialog.dismiss();
                }));
        dialog.show();
    }

    private void requestMediaPermissions(PermissionRequest request) {
        if (!sameOrigin(serverUri, Uri.parse(request.getOrigin().toString()))) {
            request.deny();
            return;
        }

        List<String> needed = new ArrayList<>();
        for (String resource : request.getResources()) {
            if (PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(resource)
                    && checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
                needed.add(Manifest.permission.RECORD_AUDIO);
            } else if (PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(resource)
                    && checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                needed.add(Manifest.permission.CAMERA);
            }
        }

        if (needed.isEmpty()) {
            request.grant(allowedResources(request.getResources()));
            return;
        }
        if (pendingPermissionRequest != null) pendingPermissionRequest.deny();
        pendingPermissionRequest = request;
        requestPermissions(needed.toArray(new String[0]), MEDIA_PERMISSION_REQUEST);
    }

    private String[] allowedResources(String[] resources) {
        List<String> allowed = new ArrayList<>();
        for (String resource : resources) {
            if (PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(resource)
                    && checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                allowed.add(resource);
            } else if (PermissionRequest.RESOURCE_VIDEO_CAPTURE.equals(resource)
                    && checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                allowed.add(resource);
            }
        }
        return allowed.toArray(new String[0]);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != MEDIA_PERMISSION_REQUEST || pendingPermissionRequest == null) return;
        PermissionRequest request = pendingPermissionRequest;
        pendingPermissionRequest = null;
        String[] allowed = allowedResources(request.getResources());
        if (allowed.length > 0) request.grant(allowed);
        else request.deny();
    }

    private void openExternal(Uri target) {
        String scheme = target.getScheme();
        if (!"https".equalsIgnoreCase(scheme)) return;
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, target));
        } catch (android.content.ActivityNotFoundException ignored) {
            Toast.makeText(this, "No app can open this link", Toast.LENGTH_SHORT).show();
        }
    }

    private static Uri parseServerUrl(String value) {
        try {
            Uri uri = Uri.parse(value);
            String scheme = uri.getScheme();
            if (uri.getHost() == null || uri.getHost().isEmpty()
                    || uri.getUserInfo() != null || uri.getFragment() != null
                    || uri.getQuery() != null
                    || (uri.getPath() != null && !uri.getPath().isEmpty() && !"/".equals(uri.getPath()))
                    || !"https".equalsIgnoreCase(scheme)) {
                return null;
            }
            return uri;
        } catch (RuntimeException ignored) {
            return null;
        }
    }

    private static boolean sameOrigin(Uri first, Uri second) {
        return first != null && second != null
                && first.getScheme() != null && second.getScheme() != null
                && first.getHost() != null && second.getHost() != null
                && first.getScheme().equalsIgnoreCase(second.getScheme())
                && first.getHost().equalsIgnoreCase(second.getHost())
                && effectivePort(first) == effectivePort(second);
    }

    private static int effectivePort(Uri uri) {
        return uri.getPort() == -1 ? 443 : uri.getPort();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (pendingPermissionRequest != null) pendingPermissionRequest.deny();
        if (webView != null) webView.destroy();
        super.onDestroy();
    }
}
