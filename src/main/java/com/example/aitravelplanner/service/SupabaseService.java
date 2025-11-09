package com.example.aitravelplanner.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class SupabaseService {

    @Autowired
    private OkHttpClient okHttpClient;

    @Value("${supabase.url}")
    private String supabaseUrl;

    @Value("${supabase.anon.key}")
    private String supabaseAnonKey;

    @Value("${supabase.service.key}")
    private String supabaseServiceKey;

    private final ObjectMapper objectMapper = new ObjectMapper();

    // 用户注册
    public JsonNode registerUser(String email, String password) throws IOException {
        String url = supabaseUrl + "/auth/v1/signup";
        
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", email);
        requestBody.put("password", password);
        
        String jsonBody = objectMapper.writeValueAsString(requestBody);
        
        Request request = new Request.Builder()
                .url(url)
                .header("apikey", supabaseAnonKey)
                .header("Content-Type", "application/json")
                .post(RequestBody.create(jsonBody, MediaType.parse("application/json")))
                .build();
        
        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected response: " + response);
            }
            
            return objectMapper.readTree(response.body().string());
        }
    }

    // 用户登录
    public JsonNode loginUser(String email, String password) throws IOException {
        String url = supabaseUrl + "/auth/v1/token?grant_type=password";
        
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("email", email);
        requestBody.put("password", password);
        
        String jsonBody = objectMapper.writeValueAsString(requestBody);
        
        Request request = new Request.Builder()
                .url(url)
                .header("apikey", supabaseAnonKey)
                .header("Content-Type", "application/json")
                .post(RequestBody.create(jsonBody, MediaType.parse("application/json")))
                .build();
        
        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected response: " + response);
            }
            
            return objectMapper.readTree(response.body().string());
        }
    }

    // 获取用户信息
    public JsonNode getUserInfo(String accessToken) throws IOException {
        String url = supabaseUrl + "/auth/v1/user";
        
        Request request = new Request.Builder()
                .url(url)
                .header("apikey", supabaseAnonKey)
                .header("Authorization", "Bearer " + accessToken)
                .get()
                .build();
        
        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected response: " + response);
            }
            
            return objectMapper.readTree(response.body().string());
        }
    }

    // 插入数据到表中
    public JsonNode insertData(String table, Map<String, Object> data, String accessToken) throws IOException {
        String url = supabaseUrl + "/rest/v1/" + table;
        
        String jsonBody = objectMapper.writeValueAsString(data);
        
        Request request = new Request.Builder()
                .url(url)
                .header("apikey", supabaseAnonKey)
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .header("Prefer", "return=representation")
                .post(RequestBody.create(jsonBody, MediaType.parse("application/json")))
                .build();
        
        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected response: " + response);
            }
            
            return objectMapper.readTree(response.body().string());
        }
    }

    // 查询数据
    public JsonNode queryData(String table, String filters, String accessToken) throws IOException {
        String url = supabaseUrl + "/rest/v1/" + table;
        if (filters != null && !filters.isEmpty()) {
            url += "?" + filters;
        }
        
        Request request = new Request.Builder()
                .url(url)
                .header("apikey", supabaseAnonKey)
                .header("Authorization", "Bearer " + accessToken)
                .header("Accept", "application/json")
                .get()
                .build();
        
        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected response: " + response);
            }
            
            return objectMapper.readTree(response.body().string());
        }
    }
}