package com.example.airbagsafety.network;

import com.example.airbagsafety.models.EmergencyContacts;
import com.example.airbagsafety.models.FallEvent;
import com.example.airbagsafety.models.Trip;
import com.example.airbagsafety.models.User;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiService {

    @GET("Login/{useremail}/{password}")
    Call<List<User>> loginWithUrl(
            @Path("useremail") String userEmail,
            @Path("password") String password
    );

    @GET("Registration/{firstname}/{lastname}/{phonern}/{homeadres}/{medicalillnesses}/{bloodtype}/{weight}/{height}/{birthdate}/{password}/{useremail}")
    Call<ResponseBody> registerWithUrl(
            @Path("firstname") String firstName,
            @Path("lastname") String lastName,
            @Path("phonern") String phoneNumber,
            @Path("homeadres") String homeAddress,
            @Path("medicalillnesses") String medicalIllnesses,
            @Path("bloodtype") String bloodType,
            @Path("weight") String weight,
            @Path("height") String height,
            @Path("birthdate") String birthDate,
            @Path("password") String password,
            @Path("useremail") String userEmail
    );

    @GET("add_emergency_contact/{phonenr}/{belonguser}/{fn}/{ln}/{relationuser}")
    Call<Void> addEmergencyContact(
            @Path("phonenr") String phoneNr,
            @Path("belonguser") int belongUser,
            @Path("fn") String firstName,
            @Path("ln") String lastName,
            @Path("relationuser") String relationUser
    );

    @GET("trips/{id}")
    Call<List<Trip>> getPreviousTrips(@Path("id") int userId);

    @GET("fall_events/{id}")
    Call<List<FallEvent>> getFallEvents(@Path("id") int userId);

    @GET("GetLatestFallEvent/{userid}")
    Call<List<FallEvent>> getLatestFallEvent(@Path("userid") int userId);

    @GET("get_emergency_contacts/{uservar}")
    Call<List<EmergencyContacts>> getEmergencyContacts(@Path("uservar") int userId);

    @GET("update_fall_sos_sent/{fallId}")
    Call<ResponseBody> updateFallSosSent(@Path("fallId") int fallId);

    @GET("get_unsent_falls/{userid}")
    Call<List<FallEvent>> getUnsentFalls(@Path("userid") int userId);
}
