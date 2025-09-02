package com.isj.isj107.dto;

import lombok.Data;

@Data
public class ActionDTO {

    private String requestId;

    private String action;

    public ActionDTO() {
    }

    public ActionDTO(String requestId, String action) {
        this.requestId = requestId;
        this.action = action;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}
