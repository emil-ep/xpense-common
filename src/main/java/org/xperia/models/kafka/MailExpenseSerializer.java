package org.xperia.models.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.header.Headers;
import org.apache.kafka.common.serialization.Serializer;
import org.xperia.models.SharedExpenseModel;

public class MailExpenseSerializer implements Serializer<SharedExpenseModel> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public byte[] serialize(String s, SharedExpenseModel expenseModel) {
        try {
            return objectMapper.writeValueAsBytes(expenseModel);
        } catch (Exception e) {
            throw new RuntimeException("Error serializing SharedExpenseModel", e);
        }
    }

    @Override
    public byte[] serialize(String topic, Headers headers, SharedExpenseModel data) {
        return Serializer.super.serialize(topic, headers, data);
    }

    @Override
    public void close() {
        Serializer.super.close();
    }
}
