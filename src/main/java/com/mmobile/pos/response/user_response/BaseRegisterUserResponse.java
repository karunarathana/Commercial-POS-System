package com.mmobile.pos.response.user_response;

import com.mmobile.pos.model.UserModel;

public class BaseRegisterUserResponse {
    private String statusCode;
    private String msg;
    private UserModel data;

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

    public UserModel getData() {
        return data;
    }

    public void setData(UserModel data) {
        this.data = data;
    }
}
