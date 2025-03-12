package com.nlbd.payment.dto.response;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder(toBuilder = true)
@Getter
@Setter
@ToString
public class Response
{
    public static final int SC_OK = 200;
    public static final int SC_INTERNAL_SERVER_ERROR = -1001;

    public enum STATUS
    {
        OK("OK"),
        ERROR("ERROR");

        STATUS(String s)
        {
        }
    }

    @Builder.Default
    private STATUS status = STATUS.OK;
    @Builder.Default
    private int statusCode = 200;
    @Builder.Default
    private String message = "OK";

    public static Response error(String errorMessage) {
        return error(errorMessage, -200);
    }

    public static Response error(String errorMessage, int statusCode) {
        return Response.builder()
                .status(STATUS.ERROR)
                .statusCode(statusCode)
                .message(errorMessage)
                .build();
    }

    public static Response ok(String okMessage) {
        return Response.builder()
                .message(okMessage)
                .build();
    }
}
