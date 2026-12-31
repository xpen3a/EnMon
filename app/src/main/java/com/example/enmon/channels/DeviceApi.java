package com.example.enmon.channels;

import com.google.gson.Gson;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class DeviceApi {

    public interface StatusCallback {
        void onStatus(DeviceStatus status);
        void onError(String message);
    }

    private final OkHttpClient client = new OkHttpClient.Builder()
            .callTimeout(3, TimeUnit.SECONDS)
            .build();
    private final Gson gson = new Gson();
    private final String baseUrl;
    public DeviceApi(String ip) {
        this.baseUrl = "http://" + ip;
    }

    public void getStatus(StatusCallback callback) {
        Request request = new Request.Builder()
                .url(baseUrl + "/api/status")
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError("нет связи с устройством");
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                try (ResponseBody body = response.body()) {
                    DeviceStatus status = gson.fromJson(body.string(), DeviceStatus.class);
                    callback.onStatus(status);
                }
            }
        });
    }
}
