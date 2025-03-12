package com.nlbd.auth.dto.response;

import com.nlbd.auth.db.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class ListResponse extends Response {
    private List<? extends BaseEntity> list;
}
