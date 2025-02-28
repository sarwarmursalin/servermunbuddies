package com.nlbd.servermunbuddies.dto.response;

import com.nlbd.servermunbuddies.db.entity.TblTaskCategory;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class CreateTaskCategoryResponse extends Response{
    private TblTaskCategory createdTaskCategory;
}
