package id.edunusa.easycube;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setAllowContentAccess(false);
        s.setTextZoom(100);
        webView.setWebViewClient(new WebViewClient());
        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        // Tutup panel Selesaikan / kembali dari Setting dulu, baru keluar.
        String js = "(function(){"
            + "var sp=document.getElementById('solvePanel');"
            + "if(sp && !sp.hidden){document.getElementById('btnSolveClose').click();return 'handled';}"
            + "var vs=document.getElementById('view-setting');"
            + "if(vs && !vs.hidden){document.getElementById('btnBack').click();return 'handled';}"
            + "return 'exit';})()";
        webView.evaluateJavascript(js, new android.webkit.ValueCallback<String>() {
            @Override public void onReceiveValue(String value) {
                if (value == null || value.contains("exit")) {
                    finish();
                }
            }
        });
    }
}
