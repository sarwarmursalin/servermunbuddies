// File: TaskerRatingResponse.java
package com.nlbd.munbuddies.dto.response;

import com.nlbd.munbuddies.db.entity.TblServiceRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class RatingResponse extends Response {
    private TblServiceRequest serviceRequest;
}