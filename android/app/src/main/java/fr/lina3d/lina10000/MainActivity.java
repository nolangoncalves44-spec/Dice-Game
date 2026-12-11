package fr.lina3d.lina10000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

// LINA 10 000 : affiche le jeu web (mis à jour depuis GitHub Pages) et lui donne les vibrations Android à force réglable.
public class MainActivity extends Activity {
    static final String URL = "https://nolangoncalves44-spec.github.io/Dice-Game/?app=android";
    WebView web;
    Vibrator vib;
    boolean amp;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        int bg = Color.parseColor("#0a0a0a");
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        if (Build.VERSION.SDK_INT >= 31) {
            VibratorManager vm = (VibratorManager) getSystemService(Context.VIBRATOR_MANAGER_SERVICE);
            vib = vm != null ? vm.getDefaultVibrator() : null;
        } else vib = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        amp = vib != null && vib.hasAmplitudeControl();
        web = new WebView(this);
        web.setBackgroundColor(bg);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        s.setUserAgentString(s.getUserAgentString() + " LinaApp/1");
        web.addJavascriptInterface(new Bridge(), "LinaAndroid");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                Uri u = r.getUrl();
                String h = u.getHost();
                if (h != null && h.endsWith("github.io")) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception e) { }
                return true;
            }
        });
        if (state != null) web.restoreState(state); else web.loadUrl(URL);
    }

    class Bridge {
        // ms : durée de l'impulsion ; force : 1 à 255
        @JavascriptInterface
        public void haptic(int ms, int force) {
            if (vib == null || !vib.hasVibrator()) return;
            ms = Math.max(1, Math.min(200, ms));
            force = Math.max(1, Math.min(255, force));
            try {
                if (amp) vib.vibrate(VibrationEffect.createOneShot(ms, force));
                else vib.vibrate(VibrationEffect.createOneShot(Math.max(2, ms * force / 255), VibrationEffect.DEFAULT_AMPLITUDE));   // sans réglage de force : impulsion plus courte
            } catch (Exception e) { }
        }

        @JavascriptInterface
        public boolean amplitude() { return amp; }
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed();   // le jeu gère le retour (accueil, confirmation)
    }

    @Override
    protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); if (web != null) web.saveState(out); }

    @Override
    protected void onPause() { super.onPause(); if (web != null) web.onPause(); }

    @Override
    protected void onResume() { super.onResume(); if (web != null) web.onResume(); }
}
