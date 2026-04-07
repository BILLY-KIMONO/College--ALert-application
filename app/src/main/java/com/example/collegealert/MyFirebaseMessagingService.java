package com.example.collegealert;

import android.app.NotificationChannel;

import android.app.NotificationManager;

import android.app.PendingIntent;

import android.content.Intent;

import android.os.Build;

import android.util.Log;

import androidx.core.app.NotificationCompat;

import androidx.core.app.NotificationManagerCompat;

import com.google.firebase.messaging.FirebaseMessagingService;

import com.google.firebase.messaging.RemoteMessage;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    private static final String CHANNEL_ID = "college_alert_channel";

    @Override

    public void onCreate() {

        super.onCreate();

        createNotificationChannel();

    }

    @Override

    public void onMessageReceived(RemoteMessage remoteMessage) {

        super.onMessageReceived(remoteMessage);

        String title = "College Alert";

        String body = "New campus event available.";

        if (remoteMessage.getNotification() != null) {

            title = remoteMessage.getNotification().getTitle() != null ? remoteMessage.getNotification().getTitle() : title;

            body = remoteMessage.getNotification().getBody() != null ? remoteMessage.getNotification().getBody() : body;

        }

        showNotification(title, body);

    }

    @Override

    public void onNewToken(String token) {

        super.onNewToken(token);

        Log.d("FCMToken", "New token: " + token);

    }

    private void showNotification(String title, String body) {

        Intent intent = new Intent(this, MainActivity.class);

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)

                .setSmallIcon(android.R.drawable.ic_dialog_info)

                .setContentTitle(title)

                .setContentText(body)

                .setPriority(NotificationCompat.PRIORITY_HIGH)

                .setContentIntent(pendingIntent)

                .setAutoCancel(true);

        NotificationManagerCompat manager = NotificationManagerCompat.from(this);

        manager.notify((int) System.currentTimeMillis(), builder.build());

    }

    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "College Alerts", NotificationManager.IMPORTANCE_HIGH);

            channel.setDescription("Campus event notifications");

            NotificationManager manager = getSystemService(NotificationManager.class);

            if (manager != null) {

                manager.createNotificationChannel(channel);

            }

        }

    }

}