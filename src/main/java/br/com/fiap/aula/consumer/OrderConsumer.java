package br.com.fiap.aula.consumer;


import br.com.fiap.aula.OrderCreatedMessage;
import br.com.fiap.aula.config.RabbitConfig;
import br.com.fiap.aula.service.OrderPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderPublisher.class);

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void processOrderCreated(OrderCreatedMessage message) {
        log.info("Received OrderCreatedMessage: " + message);
    }
}