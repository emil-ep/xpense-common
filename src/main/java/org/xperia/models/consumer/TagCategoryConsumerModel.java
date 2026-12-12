package org.xperia.models.consumer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TagCategoryConsumerModel {

    private String id;

    private String name;

    private boolean expense;
}
