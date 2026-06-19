package com.example.campuslifeassistant;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/**
 * RemindService: 课程提醒服务
 * 后台定时检查课程信息並推送提醒
 */
public class RemindService extends Service {
    private static final String TAG = "RemindService";
    private Timer timer;
    private NotificationHelper notificationHelper;
    private boolean hasNotified = false;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "RemindService created");
        notificationHelper = new NotificationHelper(this);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "RemindService started");
        startRemindTask();
        return START_STICKY;
    }

    /**
     * 启动提醒任务
     * 每隔 30 秒检查一次
     */
    private void startRemindTask() {
        if (timer != null) {
            return;
        }

        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                checkAndNotify();
            }
        }, 0, 30000); // 30 秒
    }

    /**
     * 检查并发送提醒
     */
    private void checkAndNotify() {
        Map<String, String> courseInfo = JsonHelper.getCourseInfo(RemindService.this);
        if (!courseInfo.isEmpty() && !hasNotified) {
            String courseTitle = courseInfo.get("title");
            String courseTime = courseInfo.get("time");
            String courseLocation = courseInfo.get("location");
            
            notificationHelper.showCourseNotification(courseTitle, courseTime, courseLocation);
            hasNotified = true;
            Log.d(TAG, "Course notification sent: " + courseTitle);
        }
    }

    /**
     * 过预置是否应驄提醒
     */
    private boolean shouldNotify(String courseTime) {
        // 简单判断（实际应用中易提级为解析时间并比较）
        return !courseTime.isEmpty();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        Log.d(TAG, "RemindService destroyed");
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
