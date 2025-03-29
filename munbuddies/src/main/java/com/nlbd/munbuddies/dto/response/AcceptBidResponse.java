package com.nlbd.munbuddies.dto.response;

import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import lombok.*;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class AcceptBidResponse extends Response {
    private TblServiceRequest serviceRequest;
}