package com.kolkataffplayResultAp.Classes;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.ViewGroup;
import android.view.Window;

import com.kolkataffplayResultAp.R;


public class ProgressBar {
    Activity activity;
    Dialog dialog;

    public ProgressBar(Activity activity) {
        this.activity = activity;
    }
    public void showDialog(){

//        GeometricProgressView progressView = (GeometricProgressView) findViewById(R.id.progress);
//        progressView.setType(TYPE.KITE);
//        progressView.setNumberOfAngles(6);
//        progressView.setColor(Color.parseColor("#00897b"));
//        progressView.setDuration(1000);
//        progressView.setFigurePadding(getResources().getDimensionPixelOffset(R.dimen.figure_padding));

        dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.progrss_bar_row);

        dialog.getWindow().setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.show();
    }
    public void hideDiaolg(){
        if (dialog != null) {
            try {
                if (dialog.isShowing()) {
                    dialog.hide();
                }
                dialog.dismiss();
            } catch (Exception ignored) {
                // No-op: dialog may already be dismissed or window is gone
            } finally {
                dialog = null;
            }
        }
    }
}
