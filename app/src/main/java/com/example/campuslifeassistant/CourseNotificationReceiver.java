package com.example.campuslifeassistant;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/**
 * CourseNotificationReceiver: 提醒接收器
 * 接收来自不同源的浪这事件
 */
public class CourseNotificationReceiver extends BroadcastReceiver {
    private static final String TAG = "CourseReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        Log.d(TAG, "Received broadcast: " + action);

        if ("com.example.campuslifeassistant.COURSE_REMINDER".equals(action)) {
            String courseTitle = intent.getStringExtra("course_title");
            String courseTime = intent.getStringExtra("course_time");
            String courseLocation = intent.getStringExtra("course_location");

            NotificationHelper helper = new NotificationHelper(context);
            helper.showCourseNotification(courseTitle, courseTime, courseLocation);
        }
    }
}
