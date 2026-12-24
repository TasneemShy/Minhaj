package com.example.minhaj.config;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpRequest;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponse;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.net.URI;
import java.util.List;

// Every Problem Details error documents the called path as "instance" (see README, Error format).
// Spring filled it in by itself until Framework 7.1 (Boot 4.2) removed that, so it is set here.
@Configuration
public class ProblemInstanceConfig implements WebMvcConfigurer {

    @Override
    public void addErrorResponseInterceptors(List<ErrorResponse.Interceptor> interceptors) {
        interceptors.add(new RequestPathInstance());
    }

    private static final class RequestPathInstance implements ErrorResponse.Interceptor {

        @Override
        public void handleError(ProblemDetail detail, @Nullable ErrorResponse errorResponse) {
            // Spring calls the variant below, which also gets the request
        }

        @Override
        public void handleError(ProblemDetail detail, @Nullable ErrorResponse errorResponse, HttpRequest request) {
            if (detail.getInstance() == null) {
                detail.setInstance(URI.create(request.getURI().getRawPath()));
            }
        }
    }
}
