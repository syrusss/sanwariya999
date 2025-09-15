package com.kolkataffplayResultAp.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.R;

public class MarketChartListActivity extends AppCompatActivity
{
    WebView webView;
    Dialog dialog;
    RelativeLayout wallet;
    public  TextView wallet_balanceToolbar;
    String marketid;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_market_chart_list);
        marketid= getIntent().getStringExtra("MarketId");
        init();
        setToolbar();
    }

    private void init()
    {
        webView=findViewById(R.id.webview);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);

        webView.getSettings().setDisplayZoomControls(true);
        initWebView();
        webView.loadUrl("http://matkajunction.online/AdminPanel/adminkolkataff/chart.php?market_id="+marketid);
    }

    public void showProgressDialog()
    {
        if (isFinishing()) {
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.JELLY_BEAN_MR1 && isDestroyed()) {
            return;
        }
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        dialog = new Dialog(this);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        }
        dialog.setTitle(null);
        dialog.setContentView(R.layout.progress_dialog);
        dialog.show();
    }
    private void hideProgressDialog()
    {
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            } catch (Exception ignored) {
            } finally {
                dialog = null;
            }
        }
    }
    private void initWebView()
    {
        webView.setWebChromeClient(new MyWebChromeClient(this));
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                showProgressDialog();
                invalidateOptionsMenu();
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                webView.loadUrl(url);
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                hideProgressDialog();
                injectModernTableStyles();
                invalidateOptionsMenu();
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                hideProgressDialog();
                invalidateOptionsMenu();
            }
        });
        webView.clearCache(true);
        webView.clearHistory();
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setHorizontalScrollBarEnabled(false);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            webView.getSettings().setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
        }
    }

    private void injectModernTableStyles()
    {
        String css =
                "table{border-collapse:separate;border-spacing:0;width:100%;background:#FFFFFF !important;}"+
                "table.modern-table{border-radius:12px !important;box-shadow:0 6px 14px rgba(0,0,0,0.06) !important;overflow:hidden !important;}"+
                "table.modern-table th,table.modern-table td{padding:10px 12px !important;border-bottom:1px solid #E6EEF8 !important;border-right:1px solid #E6EEF8 !important;font-size:14px !important;line-height:18px !important;color:#0B2850 !important;}"+
                "table.modern-table th{font-weight:700 !important;background:#F7FAFF !important;color:#0B2850 !important;}"+
                "table.modern-table thead th{position:sticky !important;top:0 !important;z-index:2 !important;box-shadow:0 1px 0 #E6EEF8 !important;}"+
                "table.modern-table tbody tr:nth-child(even){background:#FBFDFF !important;}"+
                "table.modern-table tbody tr:hover{background:#F1F6FF !important;}"+
                "table.modern-table td:first-child,table.modern-table th:first-child{position:sticky !important;left:0 !important;background:linear-gradient(90deg,#F7FAFF 0%,#FFFFFF 40%) !important;z-index:1 !important;}"+
                "table.modern-table thead th:first-child{z-index:3 !important;}"+
                "table.modern-table td.wknd,table.modern-table th.wknd{background:#FFF7F7 !important;color:#B71C1C !important;}"+
                "table.modern-table .section-divider td{border-top:2px solid #FFA54C !important;}";

        String js =
                "(function(){"+
                "var tables=document.querySelectorAll('table');"+
                "if(!tables.length){return;}"+
                "var style=document.createElement('style');style.type='text/css';style.appendChild(document.createTextNode('"+css.replace("\\n"," ").replace("\"","\\\"")+"'));document.head.appendChild(style);"+
                "tables.forEach(function(t){t.classList.add('modern-table');});"+
                "var headRow=null;var headerCells=null;var t=tables[0];"+
                "if(t.tHead&&t.tHead.rows.length){headRow=t.tHead.rows[0];}else{headRow=t.rows[0];}"+
                "if(headRow){headerCells=headRow.querySelectorAll('th,td');var weekendIdx=[];"+
                "for(var i=0;i<headerCells.length;i++){var txt=(headerCells[i].textContent||'').trim().toLowerCase();if(txt==='sat'||txt==='saturday'||txt==='sun'||txt==='sunday'){weekendIdx.push(i);headerCells[i].classList.add('wknd');}}"+
                "if(weekendIdx.length){var rows=t.querySelectorAll('tr');rows.forEach(function(r){weekendIdx.forEach(function(idx){if(r.children&&r.children[idx]){r.children[idx].classList.add('wknd');}});});}"+
                "}"+
                "setTimeout(function(){var ev=new Event('scroll');window.dispatchEvent(ev);},50);"+
                "})();";

        // Try both evaluateJavascript and loadUrl fallback for older implementations
        try {
            webView.evaluateJavascript(js, null);
        } catch (Throwable ignore) {
            webView.loadUrl("javascript:" + js);
        }
    }

    @Override
    protected void onDestroy() {
        hideProgressDialog();
        super.onDestroy();
    }

    public void setToolbar()
    {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        wallet = toolbar.findViewById(R.id.wallet);
        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_arrow_back_24);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        wallet_balanceToolbar = toolbar.findViewById(R.id.wallet_balanceToolbar);
        ((TextView) toolbar.findViewById(R.id.toolbarTitle)).setText(getString(R.string.marketchart));
        wallet.setVisibility(View.GONE);

    }
    @Override
    public boolean onSupportNavigateUp()
    {
        onBackPressed();
        return true;
    }

    private class MyWebChromeClient extends WebChromeClient {
        Context context;

        public MyWebChromeClient(Context context) {
            super();
            this.context = context;
        }


    }
}
