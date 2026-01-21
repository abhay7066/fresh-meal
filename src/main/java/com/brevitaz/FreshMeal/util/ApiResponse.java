package com.brevitaz.FreshMeal.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T>{

    private boolean status ;
    private String message ;
    private T data ;

    public ApiResponse(boolean status , T data){

        this.data = data;
        this.status = status ;
    }

    public static <T> ApiResponse<T> response(boolean status , String message , T data){

            return new ApiResponse<>(status , message , data) ;
    }

    public static <T> ApiResponse<T> success( String message,T data ) {
        return new ApiResponse<>(true , message , data);
    }

    public static <T> ApiResponse<T> success(T data ) {
        return new ApiResponse<>(true  , data);
    }

    public static <T> ApiResponse<T> error(String message , T data){
        return new ApiResponse<>(false , message, data) ;
    }

}
