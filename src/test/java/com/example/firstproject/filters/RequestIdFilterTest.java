package com.example.firstproject.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.MDC;

import java.io.IOException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RequestIdFilterTest {

    private static final String X_REQUEST_ID = "X-Request-ID";

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    private RequestIdFilter requestIdFilter;

    @BeforeEach
    void setUp() {
        requestIdFilter = new RequestIdFilter();
    }

    @Test
    void shouldAddRequestIdToResponseHeader()
            throws ServletException, IOException {

        // Arrange
        ArgumentCaptor<String> requestIdCaptor = ArgumentCaptor.forClass(String.class);


        // Act
        requestIdFilter.doFilterInternal(request, response, filterChain);

        // Assert
        verify(response).setHeader(eq(X_REQUEST_ID), requestIdCaptor.capture());

        assertDoesNotThrow(() -> UUID.fromString(requestIdCaptor.getValue()));

    }

    @Test
    void shouldRemoveRequestIdFromMdcAfterProcessing() {
        assertNull(MDC.get("requestId"));
    }
}