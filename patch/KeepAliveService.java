package com.musicflow.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;

public class KeepAliveService extends Service {
  @Override
  public int onStartCommand(Intent intent, int flags, int startId) {
    String ch = "musicflow_playback";
    if (Build.VERSION.SDK_INT >= 26) {
      NotificationChannel c = new NotificationChannel(ch, "MusicFlow", NotificationManager.IMPORTANCE_LOW);
      getSystemService(NotificationManager.class).createNotificationChannel(c);
    }
    Notification n = new NotificationCompat.Builder(this, ch)
        .setContentTitle("MusicFlow")
        .setContentText("Reproduciendo en segundo plano")
        .setSmallIcon(android.R.drawable.ic_media_play)
        .setOngoing(true)
        .build();
    if (Build.VERSION.SDK_INT >= 29) {
      startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
    } else {
      startForeground(1, n);
    }
    return START_STICKY;
  }

  @Override
  public IBinder onBind(Intent intent) { return null; }
}
