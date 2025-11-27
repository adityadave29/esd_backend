package com.coursereg.coursereg.dto;

public class HeartbeatResponse {
    private String status;
    private long serverTimeMillis;

    public HeartbeatResponse() {}

    public HeartbeatResponse(String status, long serverTimeMillis) {
        this.status = status;
        this.serverTimeMillis = serverTimeMillis;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getServerTimeMillis() {
        return serverTimeMillis;
    }

    public void setServerTimeMillis(long serverTimeMillis) {
        this.serverTimeMillis = serverTimeMillis;
    }
}
