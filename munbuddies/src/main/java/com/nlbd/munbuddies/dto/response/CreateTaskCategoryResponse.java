package com.nlbd.munbuddies.dto.response;

import com.nlbd.munbuddies.db.entity.TblCategory;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class CreateTaskCategoryResponse extends Response{
    private TblCategory createdTaskCategory;
}
