package com.sanwariya999.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.ChartDayListModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.R;

import java.util.List;
import java.util.Locale;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MarketChartListActivity extends AppCompatActivity
{
    WebView webView;
    Dialog dialog;
    RelativeLayout wallet;
    public  TextView wallet_balanceToolbar;
    String marketid;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_market_chart_list);
        marketid= getIntent().getStringExtra("MarketId");
        progressBar = new ProgressBar(this);
        
        // Clear WebView cache immediately when activity starts
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            android.webkit.CookieManager.getInstance().removeAllCookies(null);
            android.webkit.CookieManager.getInstance().flush();
        }
        
        init();
        setToolbar();
        // First verify API has data, then load WebView
        verifyApiDataAndLoadChart();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Clear cache every time activity resumes
        if (webView != null) {
            webView.clearCache(true);
        }
    }

    private void init()
    {
        webView=findViewById(R.id.webview);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(true);
        initWebView();
    }
    
    private void verifyApiDataAndLoadChart() {
        progressBar.showDialog();
        
        // Call API to get fresh chart data
        ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
        Call<DataResponse> call = apiConfig.getMarketChartList(marketid);
        call.enqueue(new Callback<DataResponse>() {
            @Override
            public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                progressBar.hideDiaolg();
                if (response.isSuccessful() && response.body() != null) {
                    String status = response.body().getStatus();
                    if (status != null && status.equalsIgnoreCase("success")) {
                        List<List<ChartDayListModel>> apiData = response.body().getChartdaylistmodel();
                        
                        if (apiData != null && apiData.size() > 0) {
                            // Check if we have actual data
                            boolean hasData = false;
                            for (List<ChartDayListModel> weekData : apiData) {
                                if (weekData != null && weekData.size() > 0) {
                                    hasData = true;
                                    break;
                                }
                            }
                            
                            if (hasData) {
                                // Build HTML table from API data and load in WebView
                                buildChartFromApiData(apiData);
                            } else {
                                // API returned empty data
                                showNoDataMessage();
                            }
                        } else {
                            // API returned null or empty
                            showNoDataMessage();
                        }
                    } else {
                        // API returned failure status
                        showNoDataMessage();
                    }
                } else {
                    // Response not successful
                    showNoDataMessage();
                }
            }

            @Override
            public void onFailure(Call<DataResponse> call, Throwable t) {
                progressBar.hideDiaolg();
                Log.e("MarketChartListActivity", "API Error: " + t.getMessage(), t);
                showNoDataMessage();
            }
        });
    }
    
    private void buildChartFromApiData(List<List<ChartDayListModel>> apiData) {
        // Build HTML table ensuring EXACTLY 7 days per row, grouped by calendar week (Monâ†’Sun)
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html><html><head><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        html.append("<style>");
        html.append("table{border-collapse:separate;border-spacing:0;width:100%;background:#FFFFFF !important;}");
        html.append("table.modern-table{border-radius:12px !important;box-shadow:0 6px 14px rgba(0,0,0,0.06) !important;overflow:hidden !important;}");
        html.append("table.modern-table th,table.modern-table td{padding:10px 12px !important;border-bottom:1px solid #E6EEF8 !important;border-right:1px solid #E6EEF8 !important;font-size:14px !important;line-height:18px !important;color:#0B2850 !important;}");
        html.append("table.modern-table th{font-weight:700 !important;background:#F7FAFF !important;color:#0B2850 !important;}");
        html.append("table.modern-table thead th{position:sticky !important;top:0 !important;z-index:2 !important;box-shadow:0 1px 0 #E6EEF8 !important;}");
        html.append("table.modern-table tbody tr:nth-child(even){background:#FBFDFF !important;}");
        html.append("table.modern-table tbody tr:hover{background:#F1F6FF !important;}");
        html.append("table.modern-table td:first-child,table.modern-table th:first-child{position:sticky !important;left:0 !important;background:linear-gradient(90deg,#F7FAFF 0%,#FFFFFF 40%) !important;z-index:1 !important;}");
        html.append("table.modern-table thead th:first-child{z-index:3 !important;}");
        html.append("table.modern-table td.wknd,table.modern-table th.wknd{background:#FFF7F7 !important;color:#B71C1C !important;}");
        html.append("td.wknd{color:#B71C1C !important;}");
        html.append("</style></head><body>");
        html.append("<table class='modern-table'><thead><tr>");
        html.append("<th>Date</th><th>MON</th><th>TUE</th><th>WED</th><th>THU</th><th>FRI</th><th class='wknd'>SAT</th><th class='wknd'>SUN</th>");
        html.append("</tr></thead><tbody>");
        
        // 1) Flatten incoming data
        java.util.List<ChartDayListModel> allDays = new java.util.ArrayList<>();
        for (List<ChartDayListModel> week : apiData) {
            if (week != null) allDays.addAll(week);
        }

        // 2) Build map: formattedDate (dd MMM yy) -> item
        final SimpleDateFormat parseFmt = new SimpleDateFormat("dd MMM yy", Locale.ENGLISH);
        final SimpleDateFormat outFmt = new SimpleDateFormat("dd MMM yy", Locale.ENGLISH);
        java.util.Map<String, ChartDayListModel> dateKeyToItem = new java.util.HashMap<>();
        Date minDate = null, maxDate = null;
        for (ChartDayListModel d : allDays) {
            Date real = extractDate(d != null ? d.getDate() : null, parseFmt);
            if (real == null) continue;
            String key = outFmt.format(real);
            dateKeyToItem.put(key, d);
            if (minDate == null || real.before(minDate)) minDate = real;
            if (maxDate == null || real.after(maxDate)) maxDate = real;
        }

        if (minDate == null || maxDate == null) {
            html.append("<tr><td colspan='8'>No Chart Data Available</td></tr>");
        } else {
            // 3) Collect ALL weeks first, then reverse the entire list
            // This ensures proper chronological order (newest to oldest)
            java.util.List<String> allWeekRows = new java.util.ArrayList<>();
            
            java.util.Calendar mStart = java.util.Calendar.getInstance(java.util.Locale.ENGLISH);
            java.util.Calendar mEnd = java.util.Calendar.getInstance(java.util.Locale.ENGLISH);
            java.util.Calendar cursor = java.util.Calendar.getInstance(java.util.Locale.ENGLISH);
            
            // Start from oldest month (minDate) - we'll reverse later
            mStart.setTime(minDate);
            mStart.set(java.util.Calendar.DAY_OF_MONTH, 1);

            java.util.Calendar lastMonth = java.util.Calendar.getInstance(java.util.Locale.ENGLISH);
            lastMonth.setTime(maxDate);
            lastMonth.set(java.util.Calendar.DAY_OF_MONTH, 1);

            // Iterate from oldest to newest (normal order)
            while (!mStart.after(lastMonth)) {
                // month boundaries
                mEnd.setTime(mStart.getTime());
                mEnd.set(java.util.Calendar.DAY_OF_MONTH, mStart.getActualMaximum(java.util.Calendar.DAY_OF_MONTH));

                // find Monday on/before month start
                cursor.setTime(mStart.getTime());
                cursor.setFirstDayOfWeek(java.util.Calendar.MONDAY);
                int dow = cursor.get(java.util.Calendar.DAY_OF_WEEK);
                int delta = (dow == java.util.Calendar.MONDAY) ? 0 : ((dow == java.util.Calendar.SUNDAY) ? 6 : (dow - java.util.Calendar.MONDAY));
                cursor.add(java.util.Calendar.DAY_OF_MONTH, -delta);
                if (cursor.after(mStart)) {
                    cursor.add(java.util.Calendar.DAY_OF_MONTH, -7);
                }

                // generate week rows covering this month (oldest to newest within month)
                while (!cursor.after(mEnd)) {
                    java.util.Calendar weekStart = (java.util.Calendar) cursor.clone();
                    java.util.Calendar weekEnd = (java.util.Calendar) cursor.clone();
                    weekEnd.add(java.util.Calendar.DAY_OF_MONTH, 6);

                    // Build week row HTML
                    StringBuilder weekRow = new StringBuilder();
                    String dateRange = outFmt.format(weekStart.getTime()) + " To " + outFmt.format(weekEnd.getTime());
                    weekRow.append("<tr>");
                    weekRow.append("<td>").append(dateRange).append("</td>");

                    for (int i = 0; i < 7; i++) {
                        java.util.Calendar dayCal = (java.util.Calendar) weekStart.clone();
                        dayCal.add(java.util.Calendar.DAY_OF_MONTH, i);
                        boolean inThisMonth = !dayCal.getTime().before(mStart.getTime()) && !dayCal.getTime().after(mEnd.getTime());
                        String cellClass = (i == 5 || i == 6) ? " class='wknd'" : ""; // Sat, Sun
                        if (inThisMonth) {
                            String key = outFmt.format(dayCal.getTime());
                            ChartDayListModel item = dateKeyToItem.get(key);
                            if (item != null && hasData(item)) {
                                String panel1 = item.getPanelfirst() != null ? item.getPanelfirst() : "***";
                                String panel2 = item.getPanelsecond() != null ? item.getPanelsecond() : "***";
                                String panel3 = item.getPanelthird() != null ? item.getPanelthird() : "***";
                                weekRow.append("<td").append(cellClass).append(">");
                                weekRow.append(panel1).append("<br/>");
                                weekRow.append(panel2).append("<br/>");
                                weekRow.append(panel3);
                                weekRow.append("</td>");
                            } else {
                                weekRow.append("<td").append(cellClass).append(">***<br/>***<br/>***</td>");
                            }
                        } else {
                            // Outside this month → leave empty placeholders
                            weekRow.append("<td").append(cellClass).append(">***<br/>***<br/>***</td>");
                        }
                    }

                    weekRow.append("</tr>");
                    allWeekRows.add(weekRow.toString());

                    cursor.add(java.util.Calendar.DAY_OF_MONTH, 7); // next week
                }

                // move to first day of next month
                mStart.add(java.util.Calendar.MONTH, 1);
                mStart.set(java.util.Calendar.DAY_OF_MONTH, 1);
            }
            
            // Now reverse the entire list to show newest first
            for (int i = allWeekRows.size() - 1; i >= 0; i--) {
                html.append(allWeekRows.get(i));
            }
        }
        
        html.append("</tbody></table></body></html>");
        
        // Load HTML in WebView
        webView.loadDataWithBaseURL(null, html.toString(), "text/html", "UTF-8", null);
    }

    private Date extractDate(String raw, SimpleDateFormat parseFmt) {
        if (raw == null) return null;
        int openIdx = raw.indexOf('(');
        int closeIdx = raw.indexOf(')');
        if (openIdx == -1 || closeIdx == -1 || closeIdx <= openIdx + 1) return null;
        String onlyDate = raw.substring(openIdx + 1, closeIdx).trim();
        try {
            return parseFmt.parse(onlyDate);
        } catch (ParseException e) {
            return null;
        }
    }
    
    private List<ChartDayListModel> sortDaysByWeekOrder(List<ChartDayListModel> days) {
        List<ChartDayListModel> sorted = new java.util.ArrayList<>(days);
        java.util.Collections.sort(sorted, new java.util.Comparator<ChartDayListModel>() {
            @Override
            public int compare(ChartDayListModel d1, ChartDayListModel d2) {
                return Integer.compare(getDayOrder(d1.getDate()), getDayOrder(d2.getDate()));
            }
        });
        return sorted;
    }
    
    private int getDayOrder(String dateString) {
        if (dateString == null || dateString.isEmpty()) return 99;
        String dateLower = dateString.toLowerCase().trim();
        if (dateLower.startsWith("mon")) return 1;
        if (dateLower.startsWith("tue")) return 2;
        if (dateLower.startsWith("wed")) return 3;
        if (dateLower.startsWith("thu")) return 4;
        if (dateLower.startsWith("fri")) return 5;
        if (dateLower.startsWith("sat")) return 6;
        if (dateLower.startsWith("sun")) return 7;
        return 99;
    }
    
    private boolean hasData(ChartDayListModel day) {
        String first = day.getPanelfirst();
        String second = day.getPanelsecond();
        String third = day.getPanelthird();
        return (first != null && !first.trim().isEmpty() && !first.equals("0") && !first.equals("***")) ||
               (second != null && !second.trim().isEmpty() && !second.equals("0") && !second.equals("***")) ||
               (third != null && !third.trim().isEmpty() && !third.equals("0") && !third.equals("***"));
    }
    
    private String getWeekDateRange(List<ChartDayListModel> weekData) {
        if (weekData == null || weekData.isEmpty()) return "";

        // Parse dates like "Mon(03 Nov 25)" â†’ "03 Nov 25" â†’ Date
        SimpleDateFormat parseFmt = new SimpleDateFormat("dd MMM yy", Locale.ENGLISH);
        SimpleDateFormat outFmt = new SimpleDateFormat("dd MMM yy", Locale.ENGLISH);
        Date min = null;
        Date max = null;

        for (ChartDayListModel day : weekData) {
            String raw = day != null ? day.getDate() : null;
            if (raw == null) continue;

            String onlyDate = null;
            int openIdx = raw.indexOf('(');
            int closeIdx = raw.indexOf(')');
            if (openIdx != -1 && closeIdx != -1 && closeIdx > openIdx + 1) {
                onlyDate = raw.substring(openIdx + 1, closeIdx);
            }

            if (onlyDate == null || onlyDate.trim().isEmpty()) continue;

            try {
                Date d = parseFmt.parse(onlyDate.trim());
                if (d == null) continue;
                if (min == null || d.before(min)) min = d;
                if (max == null || d.after(max)) max = d;
            } catch (ParseException ignored) {
            }
        }

        if (min != null && max != null) {
            return outFmt.format(min) + " To " + outFmt.format(max);
        }
        if (min != null) {
            return outFmt.format(min);
        }

        // Fallback: return raw first value
        return weekData.get(0).getDate();
    }
    
    
    private void showNoDataMessage() {
        // Inject JavaScript to show "No Data Available" message
        String html = "<html><body style='text-align:center;padding:50px;font-size:20px;color:#666;'>No Chart Data Available</body></html>";
        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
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
        // Aggressively disable all caching
        webView.getSettings().setCacheMode(android.webkit.WebSettings.LOAD_NO_CACHE);
        
        // Clear all cache before setup
        webView.clearCache(true);
        webView.clearHistory();
        webView.clearFormData();
        
        webView.setWebChromeClient(new MyWebChromeClient(this));
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public android.webkit.WebResourceResponse shouldInterceptRequest(WebView view, android.webkit.WebResourceRequest request) {
                // Force no cache for all requests
                return super.shouldInterceptRequest(view, request);
            }
            
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                showProgressDialog();
                invalidateOptionsMenu();
            }
            
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                // Add multiple cache-busting parameters when navigating
                if (!url.contains("_t=")) {
                    long timestamp = System.currentTimeMillis();
                    long random = (long)(Math.random() * 1000000);
                    String separator = url.contains("?") ? "&" : "?";
                    url = url + separator + "_t=" + timestamp + "&nocache=" + timestamp + "&rand=" + random + "&force_reload=1";
                }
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


