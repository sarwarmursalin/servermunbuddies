package com.nlbd.auth.dto.response;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class ValidateTokenResponseObj extends Response {
    private boolean isTokenValid;
}
