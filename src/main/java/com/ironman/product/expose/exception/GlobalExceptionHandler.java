package com.ironman.product.expose.exception;

import com.ironman.product.exception.ApplicationException;
import com.ironman.product.model.api.ExceptionDetailResponse;
import com.ironman.product.model.api.ExceptionResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static com.ironman.product.exception.ApplicationException.ExceptionType;
import static com.ironman.product.util.Constant.*;
import static jakarta.ws.rs.core.Response.Status;

@ApplicationScoped
public class GlobalExceptionHandler {

    @Provider
    public static class ConstraintViolationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

        @Override
        public Response toResponse(ConstraintViolationException exception) {
            var details = exception.getConstraintViolations()
                    .stream()
                    .map(violation -> new ExceptionDetailResponse()
                            .component(getFieldName(violation))
                            .message(violation.getMessage()))
                    .toList();

            ExceptionResponse response = createExceptionResponse(MESSAGE_INVALID_INPUT_DATA, details);

            return Response.status(Status.BAD_REQUEST)
                    .entity(response)
                    .build();
        }

        @RequiredArgsConstructor
        @Getter
        private enum SkipRule {
            NONE(0),
            TWO_NODES(1),
            THREE_OR_MORE_NODES(2);

            private final int skipCount;

            public static SkipRule fromNodeCount(int nodeCount) {
                if (nodeCount >= 3) return THREE_OR_MORE_NODES;
                if (nodeCount == 2) return TWO_NODES;
                return NONE;
            }
        }

        private static String getFieldName(ConstraintViolation<?> violation) {
            var nodeNames = StreamSupport
                    .stream(violation.getPropertyPath().spliterator(), false)
                    .map(Path.Node::getName)
                    .filter(n -> n != null && !n.isEmpty())
                    .toList();

            int skipCount = SkipRule
                    .fromNodeCount(nodeNames.size())
                    .getSkipCount();

            String propertyPath = nodeNames.stream()
                    .skip(skipCount)
                    .collect(Collectors.joining("."));

            return propertyPath.isEmpty() ? "request" : propertyPath;
        }
    }


    @Provider
    public static class ApplicationExceptionMapper implements ExceptionMapper<ApplicationException> {

        @Override
        public Response toResponse(ApplicationException exception) {
            var detail = new ExceptionDetailResponse()
                    .component(exception.getComponent())
                    .message(exception.getMessage());

            String message = messageFromExceptionType(exception.getExceptionType());
            ExceptionResponse response = createExceptionResponse(message, List.of(detail));

            Status status = mapToJaxRsExceptionType(exception.getExceptionType());
            return Response.status(status)
                    .entity(response)
                    .build();
        }
    }

    private static ExceptionResponse createExceptionResponse(String message, List<ExceptionDetailResponse> details) {
        return new ExceptionResponse()
                .message(message)
                .details(details);
    }

    private static String messageFromExceptionType(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case BAD_REQUEST -> MESSAGE_INVALID_INPUT_DATA;
            case NOT_FOUND -> MESSAGE_RESOURCE_NOT_FOUND;
            case INTERNAL_SERVER_ERROR -> MESSAGE_INTERNAL_ERROR;
            default -> MESSAGE_UNEXPECTED_ERROR;
        };
    }

    private static Status mapToJaxRsExceptionType(ExceptionType exceptionType) {
        return switch (exceptionType) {
            case BAD_REQUEST -> Status.BAD_REQUEST;
            case NOT_FOUND -> Status.NOT_FOUND;
            default -> Status.INTERNAL_SERVER_ERROR;
        };
    }
}
