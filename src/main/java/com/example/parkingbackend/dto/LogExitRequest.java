package com.example.parkingbackend.dto;

public class LogExitRequest {

    private Long logId;
    private String outTime;

    public Long getLogId() { return logId; }
    public void setLogId(Long logId) { this.logId = logId; }

    public String getOutTime() { return outTime; }
    public void setOutTime(String outTime) { this.outTime = outTime; }
}
