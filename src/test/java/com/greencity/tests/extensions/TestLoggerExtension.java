package com.greencity.tests.extensions;

import org.junit.jupiter.api.extension.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class TestLoggerExtension implements BeforeTestExecutionCallback, TestWatcher {

    private Logger loggerFor(ExtensionContext context) {
        Optional<Class<?>> testClass = context.getTestClass();
        if (testClass.isPresent()) {
            return LoggerFactory.getLogger(testClass.get());
        } else {
            return LoggerFactory.getLogger("UnknownTest");
        }
    }

    @Override
    public void beforeTestExecution(ExtensionContext context) throws Exception {
        Logger logger = loggerFor(context);
        String displayName = context.getDisplayName();
        logger.info("START TEST: {}", displayName);
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        Logger logger = loggerFor(context);
        logger.info("DISABLED TEST: {} - reason: {}", context.getDisplayName(), reason.orElse("none"));
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        Logger logger = loggerFor(context);
        logger.info("SUCCESS TEST: {}", context.getDisplayName());
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        Logger logger = loggerFor(context);
        logger.error("ABORTED TEST: " + context.getDisplayName(), cause);
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        Logger logger = loggerFor(context);
        logger.error("FAILED TEST: " + context.getDisplayName(), cause);
    }
}
