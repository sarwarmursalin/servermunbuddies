package com.nlbd.auth.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class LoginRequest extends BaseRequest {
    private String userName;
    private String cellphoneNumber;
    @NonNull
    private String password;
}
