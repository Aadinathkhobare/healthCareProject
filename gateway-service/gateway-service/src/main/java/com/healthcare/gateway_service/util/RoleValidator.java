package com.healthcare.gateway_service.util;

public class RoleValidator {

    public static boolean isAccessAllowed(String path ,String role){

        path= path.toLowerCase();

        if ("admin".equalsIgnoreCase(role)){
            return  true;
        }

        if ("doctor".equalsIgnoreCase(role)){
            return path.contains("/doctor/") || path.contains("/billing/");
        }

        if ("patient".equalsIgnoreCase(role)){
            return path.contains("/patient/") || path.contains("/billing/");
        }
        return false;


    }
}
