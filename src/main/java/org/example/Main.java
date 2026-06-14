package org.example;


import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.cookie.BasicCookieStore;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

public class Main {

    private static final String URL = "http://94.198.50.185:7081/api/users";

    public static void main(String[] args) {
        BasicCookieStore cookieStore = new BasicCookieStore();
        try (CloseableHttpClient httpClient = HttpClientBuilder.create()
                .setDefaultCookieStore(cookieStore)
                .build()) {

            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(httpClient);
            RestTemplate restTemplate = new RestTemplate(factory);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            StringBuilder resultCode = new StringBuilder();
            ResponseEntity<User[]> getResponse = restTemplate.exchange(URL, HttpMethod.GET, null, User[].class);

            User newUser = new User(3L, "James", "Brown", (byte) 31);
            ResponseEntity<String> postResponse = restTemplate.exchange(URL, HttpMethod.POST, new HttpEntity<>(newUser, headers), String.class);
            resultCode.append(postResponse.getBody());


            User updatedUser = new User(3L, "Thomas", "Shelby", (byte) 31);
            ResponseEntity<String> putResponse = restTemplate.exchange(
                    URL, HttpMethod.PUT, new HttpEntity<>(updatedUser, headers), String.class);
            resultCode.append(putResponse.getBody());


            ResponseEntity<String> deleteResponse = restTemplate.exchange(
                    URL + "/3", HttpMethod.DELETE,
                    new HttpEntity<>(headers), String.class);

            resultCode.append(deleteResponse.getBody());

            System.out.println(resultCode + "результат");


        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
