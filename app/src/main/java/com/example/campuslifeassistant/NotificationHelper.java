package com.example.campuslifeassistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;

/**
 * NotificationHelper: 通知辅助类
 * 负责创建和管理通知
 */
public class NotificationHelper {
    private static final String CHANNEL_ID_COURSE = "course_channel";
    private static final String CHANNEL_ID_NOTICE = "notice_channel";
    private static final int NOTIFICATION_ID_COURSE = 1001;
    private static final int NOTIFICATION_ID_NOTICE = 1002;

    private Context context;
    private NotificationManager notificationManager;

    public NotificationHelper(Context context) {
        this.context = context;
        this.notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        createNotificationChannels();
    }

    /**
     * 创建通知渠道 (API 26+)
     */
    private void createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            // 课程提醒渠道
            NotificationChannel courseChannel = new NotificationChannel(
                    CHANNEL_ID_COURSE,
                    "课程提醒",
                    NotificationManager.IMPORTANCE_HIGH
            );
            courseChannel.setDescription("课程时间提醒");
            notificationManager.createNotificationChannel(courseChannel);

            // 通知渠道
            NotificationChannel noticeChannel = new NotificationChannel(
                    CHANNEL_ID_NOTICE,
                    "校园通知",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            noticeChannel.setDescription("校园通知和公告");
            notificationManager.createNotificationChannel(noticeChannel);
        }
    }

    /**
     * 显示课程提醒通知
     */
    public void showCourseNotification(String courseTitle, String courseTime, String courseLocation) {
        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID_COURSE)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("课程提醒")
                .setContentText(courseTitle)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        // 扩展文本
        NotificationCompat.BigTextStyle bigTextStyle = new NotificationCompat.BigTextStyle()
                .bigText(String.format("课程: %s\n时间: %s\n位置: %s",
                        courseTitle, courseTime, courseLocation));
        builder.setStyle(bigTextStyle);

        notificationManager.notify(NOTIFICATION_ID_COURSE, builder.build());
    }

    /**
     * 显示校园通知
     */
    public void showNoticeNotification(String noticeTitle, String noticeContent) {
        Intent intent = new Intent(context, NoticeActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID_NOTICE)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(noticeTitle)
                .setContentText(noticeContent)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        notificationManager.notify(NOTIFICATION_ID_NOTICE, builder.build());
    }

    /**
     * 取消课程提醒
     */
    public void cancelCourseNotification() {
        notificationManager.cancel(NOTIFICATION_ID_COURSE);
    }

    /**
     * 取消通知
     */
    public void cancelNoticeNotification() {
        notificationManager.cancel(NOTIFICATION_ID_NOTICE);
    }
}
