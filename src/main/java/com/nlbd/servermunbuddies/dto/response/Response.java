package com.nlbd.servermunbuddies.dto.response;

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
        return Response.builder()
                .status(STATUS.ERROR)
                .statusCode(-200)
                .message(errorMessage)
                .build();
    }

    public static Response ok(String okMessage) {
        return Response.builder()
                .message(okMessage)
                .build();
    }
}
