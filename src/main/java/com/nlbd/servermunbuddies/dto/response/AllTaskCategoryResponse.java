package com.nlbd.servermunbuddies.dto.response;

import com.nlbd.servermunbuddies.db.entity.TblTaskCategory;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class AllTaskCategoryResponse extends Response{
    private List<TblTaskCategory> allTaskCategoryList;
}
