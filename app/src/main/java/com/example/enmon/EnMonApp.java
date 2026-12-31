package com.example.enmon;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.example.enmon.channels.DeviceApi;
import com.example.enmon.channels.DeviceStatus;
import com.example.enmon.channels.History;


public class EnMonApp extends Application {

    private static final String DEVICE_IP = "ip"; //TODO: paste your ip

    private final Handler handler = new Handler(Looper.getMainLooper());
    private DeviceApi api;

    private final Runnable poll = new Runnable() {
        @Override
        public void run() {
            api.getStatus(new DeviceApi.StatusCallback() {
                @Override
                public void onStatus(DeviceStatus status) {
                    History.get().add(status);
                }

                @Override
                public void onError(String message) {
                    Log.d("EnergoMon", "ошибка: " + message);
                }
            });
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        History.get().load(this);
        api = new DeviceApi(DEVICE_IP);
        handler.post(poll);
    }
}
