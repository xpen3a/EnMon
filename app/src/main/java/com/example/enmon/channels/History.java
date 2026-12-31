package com.example.enmon.channels;

import android.content.Context;
import android.util.Log;

import com.google.gson.Gson;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class History {

    private static History instance;

    public static History get() {
        if (instance == null) instance = new History();
        return instance;
    }

    private static final String FILE_NAME = "history.json";

    private static class Saved {
        Map<Integer, List<Integer>> minutes = new HashMap<>();
        Map<Integer, Integer> lastMwh = new HashMap<>();
    }

    private Saved data = new Saved();
    private int seconds = 0;
    private File file;

    public synchronized void load(Context context) {
        file = new File(context.getFilesDir(), FILE_NAME);
        if (!file.exists()) return;
        try (Reader reader = new FileReader(file)) {
            Saved saved = new Gson().fromJson(reader, Saved.class);
            if (saved != null) data = saved;
        } catch (IOException e) {
            Log.e("History", "не удалось прочитать историю", e);
        }
    }

    private DeviceStatus last;

    public synchronized void add(DeviceStatus status) {
        if (status == null || status.channels == null) return;
        last = status;
        if (++seconds < 60) return;
        seconds = 0;

        for (ChannelStatus ch : status.channels) {
            Integer prev = data.lastMwh.get(ch.id);
            if (prev != null && ch.mWh >= prev) {
                List<Integer> list = data.minutes.get(ch.id);
                if (list == null) {
                    list = new ArrayList<>();
                    data.minutes.put(ch.id, list);
                }
                list.add(ch.mWh - prev);
            }
            data.lastMwh.put(ch.id, ch.mWh);
        }
        save();
    }

    public synchronized int channelCount() {
        return last == null ? 0 : last.channels.size();
    }

    public synchronized String channelName(int channelId) {
        if (last == null) return "Канал " + channelId;
        for (ChannelStatus ch : last.channels) {
            if (ch.id == channelId) return ch.name;
        }
        return "Канал " + channelId;
    }
    public synchronized int[] minutesOf(int channelId) {
        List<Integer> list = data.minutes.get(channelId);
        if (list == null) return new int[0];
        int[] result = new int[list.size()];
        for (int i = 0; i < result.length; i++) result[i] = list.get(i);
        return result;
    }

    private void save() {
        if (file == null) return;
        try (Writer writer = new FileWriter(file)) {
            new Gson().toJson(data, writer);
        } catch (IOException e) {
            Log.e("History", "не удалось сохранить историю", e);
        }
    }


}
