package com.kolkataffplayResultAp.Connection;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.InetAddress;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AppConfig
{
    public static String BASE_URL = "https://matkajunction.online/Kalyan_AdminPanel/adminkolkataff/api/";
    public static String FALLBACK_BASE_URL = "https://matkajunction.online/Kalyan_AdminPanel/adminkolkataff/";
    ;
    public static Retrofit getRetrofit()
    {
        Gson gson = new GsonBuilder().setLenient().create();
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        
        // Custom DNS resolver to handle domain resolution issues
        Dns customDns = new Dns() {
            @Override
            public java.util.List<InetAddress> lookup(String hostname) throws java.net.UnknownHostException {
                if (hostname.equals("matkajunction.online")) {
                    // Return the IP address directly
                    return java.util.Collections.singletonList(InetAddress.getByName("31.97.235.30"));
                }
                // For other hosts, use default DNS
                return Dns.SYSTEM.lookup(hostname);
            }
        };
        
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(interceptor)
                .dns(customDns)
                .readTimeout(30, TimeUnit.SECONDS)
                .connectTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();
    }
    
    public static Retrofit getFallbackRetrofit()
    {
        Gson gson = new GsonBuilder().setLenient().create();
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(interceptor)
                .readTimeout(30, TimeUnit.SECONDS)
                .connectTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
        return new Retrofit.Builder()
                .baseUrl(FALLBACK_BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();
    }
}

