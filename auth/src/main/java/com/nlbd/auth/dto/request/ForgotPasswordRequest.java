package com.nlbd.auth.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class ForgotPasswordRequest extends BaseRequest {
    @NonNull
    private String userName;
}
