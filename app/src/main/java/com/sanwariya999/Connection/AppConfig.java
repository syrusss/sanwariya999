package com.sanwariya999.Connection;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sanwariya999.Utils.AppConstants;
// Avoid direct BuildConfig import; use reflection to prevent package mismatch issues

import java.net.InetAddress;
import java.util.concurrent.TimeUnit;

import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AppConfig
{
    public static String BASE_URL = AppConstants.BASE_URL;
    public static String FALLBACK_BASE_URL = AppConstants.FALLBACK_BASE_URL;
    private static boolean isDebug() {
        try {
            Class<?> cls = Class.forName("com.sanwariya999.BuildConfig");
            java.lang.reflect.Field field = cls.getField("DEBUG");
            return field.getBoolean(null);
        } catch (Throwable t) {
            return false;
        }
    }
    public static Retrofit getRetrofit()
    {
        Gson gson = new GsonBuilder().setLenient().create();
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(isDebug() ? HttpLoggingInterceptor.Level.BASIC : HttpLoggingInterceptor.Level.NONE);
        
        // Custom DNS resolver to handle domain resolution issues
        Dns customDns = new Dns() {
            @Override
            public java.util.List<InetAddress> lookup(String hostname) throws java.net.UnknownHostException {
                if (hostname.equals(AppConstants.BASE_DOMAIN)) {
                    // Return the IP address directly
                    return java.util.Collections.singletonList(InetAddress.getByName(AppConstants.DNS_IP));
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
        interceptor.setLevel(isDebug() ? HttpLoggingInterceptor.Level.BASIC : HttpLoggingInterceptor.Level.NONE);
        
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


