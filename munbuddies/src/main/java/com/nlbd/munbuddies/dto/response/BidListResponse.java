package com.nlbd.munbuddies.dto.response;

import com.nlbd.munbuddies.db.entity.TblBid;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class BidListResponse extends Response{
    private List<TblBid> bidList;
}
