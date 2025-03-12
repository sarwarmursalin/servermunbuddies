package com.nlbd.munbuddies.dto.response;

import com.nlbd.munbuddies.db.entity.TblCategory;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@SuperBuilder(toBuilder = true)
@Data
public class AllTaskCategoryResponse extends Response{
    private List<TblCategory> allTaskCategoryList;
}
