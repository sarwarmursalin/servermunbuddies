package com.nlbd.munbuddies.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class UserAvatarResponse extends Response{
    private long userId;
    private String userAvatarUrl;
}
