package com.nlbd.auth.dto.response;

import com.nlbd.auth.db.entity.TblUser;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class GetUserResponse extends Response{
    private TblUser user;
}
