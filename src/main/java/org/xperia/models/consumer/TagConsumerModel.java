package org.xperia.models.consumer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TagConsumerModel {

    private String id;

    private String name;

    private String[] keywords;

    private boolean canBeConsideredExpense;

    private TagCategoryConsumerModel category;

    private String color;
}
