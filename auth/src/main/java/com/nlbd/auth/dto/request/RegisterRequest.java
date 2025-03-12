package com.nlbd.auth.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class RegisterRequest extends BaseRequest {
    @NonNull
    private String userName;
    @NonNull
    private String password;
    @NonNull
    private String cellphoneNumber;
    private String fullName;
    private String nickName;
}
