package com.healthcare.user_service.response;

public class ApiResponse<T> {
    private String status;

    private  String massage;

    private T data;

    public ApiResponse(String status, String massage, T data){
        this.status= status;
        this.massage=massage;
        this.data=data;

    }

    public static  <T> ApiResponse<T> success(String massage, T data){
        return  new ApiResponse<>("success", massage, data);

    }

    public static <T> ApiResponse<T> error(String massage){
        return new ApiResponse<>("error", massage, null);

    }

    public static <T> ApiResponse<T> error(String massage, T data){
        return new ApiResponse<>("error", massage, data);
    }

    public String getStatus() {
        return status;
    }

    public String getMassage() {
        return massage;
    }

    public T getData() {
        return data;
    }
}
