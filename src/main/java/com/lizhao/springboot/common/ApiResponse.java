package com.lizhao.springboot.common;

public class ApiResponse<T> {
  private int code;
  private T data;
  private boolean success;
  private String message;

  public ApiResponse() {}

  public ApiResponse(int code, T data, boolean success, String message) {
    this.code = code;
    this.data = data;
    this.success = success;
    this.message = message;
  }

  public static <T> ApiResponse<T> ok(T data) {
    return new ApiResponse<>(200, data, true, "请求成功");
  }

  public static <T> ApiResponse<T> error(int code, String message) {
    return new ApiResponse<>(code, null, false, message);
  }

  public static <T> ApiResponse<T> notFound(String message) {
    return error(404, message);
  }

  public int getCode() {
    return code;
  }

  public void setCode(int code) {
    this.code = code;
  }

  public T getData() {
    return data;
  }

  public void setData(T data) {
    this.data = data;
  }

  public boolean isSuccess() {
    return success;
  }

  public void setSuccess(boolean success) {
    this.success = success;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}

