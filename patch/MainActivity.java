package com.musicflow.app;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    try {
      ContextCompat.startForegroundService(this, new Intent(this, KeepAliveService.class));
    } catch (Exception e) {}
  }

  /* Mantener el WebView activo al pasar a segundo plano para que siga sonando */
  @Override
  public void onPause() {
    super.onPause();
    try {
      if (getBridge() != null && getBridge().getWebView() != null) {
        getBridge().getWebView().onResume();
        getBridge().getWebView().resumeTimers();
      }
    } catch (Exception e) {}
  }
}
