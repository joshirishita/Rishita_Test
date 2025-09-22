package com.Rishita_project.Rishita_Project.Service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
public class StartupService implements CommandLineRunner {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void run(String... args) throws Exception {

        // Step 1: API URL
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        // Step 2: Prepare request body
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Rishita Joshi");
        requestBody.put("regNo", "0537CS221111");
        requestBody.put("email", "rishitajoshi215@gmail.com");

        // Step 3: Prepare headers for generateWebhook API
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        // 👇 Add API key or token if required
        // headers.add("Authorization", "Bearer YOUR_API_KEY_OR_TOKEN");
        // OR
        // headers.add("x-api-key", "YOUR_API_KEY");

        HttpEntity<Map<String, String>> request = new HttpEntity<>(requestBody, headers);

        // Step 4: Call generateWebhook API
        ResponseEntity<Map> response;
        try {
            response = restTemplate.postForEntity(url, request, Map.class);
        } catch (Exception e) {
            System.out.println("❌ Error calling generateWebhook API: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        System.out.println("🔹 Raw response from generateWebhook: " + response.getBody());

        // Extract webhook + token
        String webhookUrl = (String) response.getBody().get("webhook");
        String accessToken = (String) response.getBody().get("accessToken");

        System.out.println("✅ Extracted webhook: " + webhookUrl);
        System.out.println("✅ Extracted token: " + accessToken);

        // Step 5: Prepare solution payload
        Map<String, String> solution = new HashMap<>();
        solution.put("answer", "SELECT * FROM students;");

        // Step 6: Prepare headers for webhook call
        HttpHeaders solHeaders = new HttpHeaders();
        solHeaders.setContentType(MediaType.APPLICATION_JSON);
        solHeaders.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        solHeaders.add("Authorization", "Bearer " + accessToken);

        HttpEntity<Map<String, String>> solReq = new HttpEntity<>(solution, solHeaders);

        // Optional: Print headers for debugging
        solReq.getHeaders().forEach((key, value) -> System.out.println(key + " : " + value));

        // Step 7: Call webhook API
        try {
            ResponseEntity<String> solRes = restTemplate.exchange(
                    webhookUrl,
                    HttpMethod.POST,
                    solReq,
                    String.class
            );

            System.out.println("✅ Response from webhook: " + solRes.getStatusCode() + " | " + solRes.getBody());

        } catch (HttpClientErrorException.Unauthorized e) {
            System.out.println("❌ Unauthorized error: check token or headers!");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("❌ Error while calling webhook: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
