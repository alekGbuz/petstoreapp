package com.chtrembl.petstoreapp.service;

import com.azure.messaging.servicebus.ServiceBusClientBuilder;
import com.azure.messaging.servicebus.ServiceBusMessage;
import com.azure.messaging.servicebus.ServiceBusSenderClient;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderItemsReserverSender {

    @Value("${spring.cloud.azure.servicebus.connection-string}")
    private String connectionString;

    @Value("${petstore.service.servicebus.queue-name}")
    private String queueName;

    private ServiceBusSenderClient senderClient;

    @PostConstruct
    public void init() {
        senderClient = new ServiceBusClientBuilder()
                .connectionString(connectionString)
                .sender()
                .queueName(queueName)
                .buildClient();
        log.info("Service Bus sender initialized for queue: {}", queueName);
    }

    public void reserveOrderItems(String orderJson) {
        senderClient.sendMessage(new ServiceBusMessage(orderJson));
    }

    @PreDestroy
    public void close() {
        if (senderClient != null) {
            senderClient.close();
        }
    }
}
