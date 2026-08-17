package com.pact.automation.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pact.automation.models.User;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class UserServiceClient {

    private static final Logger logger =
            LoggerFactory.getLogger(UserServiceClient.class);

    private final String baseUrl;

    public UserServiceClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public User getUserById(int id) throws IOException {
        String url = baseUrl + "/users/" + id;
        logger.info("Calling User Service: {}", url);

        try (CloseableHttpClient client =
                     HttpClients.createDefault()) {

            HttpGet request = new HttpGet(url);
            try (CloseableHttpResponse response =
                         client.execute(request)) {

                if (response.getStatusLine()
                        .getStatusCode() != 200) {
                    throw new RuntimeException(
                            "Failed to get user: "
                                    + response.getStatusLine());
                }

                String json = new String(
                        response.getEntity()
                                .getContent()
                                .readAllBytes());

                ObjectMapper mapper = new ObjectMapper();
                return mapper.readValue(json, User.class);
            }
        }
    }
}