package com.nlbd.munbuddies.dto;

import lombok.Data;

@Data
public class User {
    private Long id;
    private String email;
    private String fullName;
    private String nickName;
    private String cellphoneNumber;
    private String profilePicture;
    private Boolean enabled;
}
