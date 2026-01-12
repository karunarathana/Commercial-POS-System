package com.mmobile.pos.response.user_response;

import com.mmobile.pos.model.UserModel;

import java.util.List;

public class BaseAllUserResponse {
    private String statusCode;
    private String msg;
    private List<UserModel> data;

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public List<UserModel> getData() {
        return data;
    }

    public void setData(List<UserModel> data) {
        this.data = data;
    }
}
