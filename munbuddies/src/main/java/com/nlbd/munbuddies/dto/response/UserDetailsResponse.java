package com.nlbd.munbuddies.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class UserDetailsResponse extends Response{
    private String userType;
    private Object userDetails;
    private Object user;
}
