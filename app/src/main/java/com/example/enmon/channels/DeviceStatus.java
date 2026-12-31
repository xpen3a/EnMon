package com.example.enmon.channels;

import java.util.List;

public class DeviceStatus {
    public String id;
    public int uptime_s;
    public int limit_mA;
    public int total_mA;
    public boolean overload;
    public List<ChannelStatus> channels;
}
