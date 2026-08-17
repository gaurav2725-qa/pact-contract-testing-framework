package com.pact.automation.provider;

import au.com.dius.pact.provider.junit5.HttpTestTarget;
import au.com.dius.pact.provider.junit5.PactVerificationContext;
import au.com.dius.pact.provider.junit5.PactVerificationInvocationContextProvider;
import au.com.dius.pact.provider.junitsupport.Provider;
import au.com.dius.pact.provider.junitsupport.loader.PactFolder;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Provider("UserService")
@PactFolder("target/pacts")
public class UserServiceProviderTest {

    private static final Logger logger =
            LoggerFactory.getLogger(UserServiceProviderTest.class);

    private static final SimpleUserServiceApp app =
            new SimpleUserServiceApp();
    private static final int PORT = 8080;

    @BeforeAll
    static void startProvider() throws Exception {
        app.start(PORT);
        logger.info("Provider ready for Pact verification");
    }

    @AfterAll
    static void stopProvider() {
        app.stop();
    }

    @BeforeEach
    void setupTestTarget(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", PORT));
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void pactVerificationTestTemplate(
            PactVerificationContext context) {
        context.verifyInteraction();
    }
}