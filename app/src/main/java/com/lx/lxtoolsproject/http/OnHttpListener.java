package com.lx.lxtoolsproject.http;

public interface OnHttpListener {
    void onSuccess();
    void onFail(Exception e);
}
