package com.nlbd.auth.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ValidateTokenRequest extends BaseRequest {
    private String token;
}
