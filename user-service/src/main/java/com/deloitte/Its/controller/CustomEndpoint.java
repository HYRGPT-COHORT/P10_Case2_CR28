package com.deloitte.Its.controller;
 
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
 
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;
 
@Component
@Endpoint(id = "custom")
public class CustomEndpoint {
 
    private final Map<String, Object> customData = new ConcurrentHashMap<>();
 
    public CustomEndpoint() {
        // Initialize with some default data
        customData.put("status", "active");
        customData.put("requestCount", 0);
        customData.put("lastAccessTime", System.currentTimeMillis());
    }
 
    @ReadOperation
    public Map<String, Object> getAllData() {
        return customData;
    } 
    @ReadOperation
    public Object getDataByKey(@Selector String key) {
        return customData.getOrDefault(key, "Key not found");
    }
 
    @WriteOperation
    public String updateData(String key, String value) {
        customData.put(key, value);
        return "Data updated successfully: " + key + " = " + value;
    }
 
    @WriteOperation
    public String incrementCounter() {
        Integer count = (Integer) customData.getOrDefault("requestCount", 0);
        customData.put("requestCount", count + 1);
        customData.put("lastAccessTime", System.currentTimeMillis());
        return "Counter incremented to: " + (count + 1);
    }
}