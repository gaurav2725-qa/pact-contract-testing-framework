package com.pact.automation.consumer;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactBuilder;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import com.pact.automation.models.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(PactConsumerTestExt.class)
public class UserServiceConsumerTest {

    @Pact(consumer = "FrontendService",
            provider = "UserService")
    public V4Pact createPact(PactBuilder builder) {

        return (V4Pact) builder
                .expectsToReceiveHttpInteraction(
                        "a request for user with id 2",
                        http -> http
                                .withRequest(request -> request
                                        .path("/users/2")
                                        .method("GET"))
                                .willRespondWith(response -> response
                                        .status(200)
                                        .body("""
                                                {
                                                    "id": 2,
                                                    "email": "janet.weaver@reqres.in",
                                                    "firstName": "Janet",
                                                    "lastName": "Weaver"
                                                }
                                                """)))
                .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "createPact")
    void testGetUserById(MockServer mockServer)
            throws Exception {

        UserServiceClient client =
                new UserServiceClient(mockServer.getUrl());

        User user = client.getUserById(2);

        assertEquals(2, user.getId());
        assertEquals("janet.weaver@reqres.in",
                user.getEmail());
        assertEquals("Janet", user.getFirstName());
        assertEquals("Weaver", user.getLastName());
    }
}