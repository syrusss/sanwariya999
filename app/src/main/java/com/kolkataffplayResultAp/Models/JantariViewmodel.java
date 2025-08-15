package com.kolkataffplayResultAp.Models;

import android.view.View;

public class JantariViewmodel {
    View viewtext;
    View viewetxt;

    public JantariViewmodel(View viewtext, View viewetxt) {
        this.viewtext = viewtext;
        this.viewetxt = viewetxt;
    }

    public View getViewtext() {
        return viewtext;
    }

    public View getViewetxt() {
        return viewetxt;
    }
}
