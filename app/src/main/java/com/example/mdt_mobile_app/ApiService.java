package com.example.mdt_mobile_app;
import okhttp3.ResponseBody;
import java.util.Map;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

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

    @POST("api/license/search")
    @Headers("Accept: application/json")
    Call<ResponseBody> searchLicense(
            @Header("Authorization") String authToken,
            @Body Map<String, String> body
    );

    @POST("api/forgot-password-ticket")
    @Headers("Accept: application/json")
    Call<ResponseBody> submitForgotPasswordTicket(
            @Body Map<String, String> body
    );
    @POST("api/ticket/create")
    @Headers("Accept: application/json")
    Call<ResponseBody> createTicket(
            @Header("Authorization") String authToken,
            @Body Map<String, Object> ticketData  // Change String to Object here
    );
}
