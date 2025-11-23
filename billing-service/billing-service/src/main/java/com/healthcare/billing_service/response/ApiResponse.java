package com.healthcare.billing_service.response;

import org.springframework.http.HttpStatusCode;

public class ApiResponse<T>  {

    private final String status;
    private final String massage;
    private final T data;


    public ApiResponse(String status, String massage, T data) {
        this.status = status;
        this.massage = massage;
        this.data = data;
    }


    public static  <T> ApiResponse<T> success(String massage,T data){
        return  new ApiResponse<>("Success", massage, data);
    }


    public static <T> ApiResponse<T> error(String massage,T data){
        return new ApiResponse<>("Error", massage, data);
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
