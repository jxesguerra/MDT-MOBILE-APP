package com.example.mdt_mobile_app;
import okhttp3.ResponseBody;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface ApiService {
    @POST("api/login")
    @Headers("Accept: application/json")
    Call<ResponseBody> postLogin(
            @Body User user
    );
    @POST("/api/info")
    Call<ResponseBody> postInfo(
            @Header("Authorization") String authToken,
            @Body User user
    );

    @POST("api/vehicle/search")
    @Headers("Accept: application/json")
    Call<ResponseBody> searchVehicle(
            @Header("Authorization") String authToken,
            @Body Map<String, String> body
    );

    @POST("api/forgot-password-ticket")
    @Headers("Accept: application/json")
    Call<ResponseBody> submitForgotPasswordTicket(
            @Body Map<String, String> body
    );
}
