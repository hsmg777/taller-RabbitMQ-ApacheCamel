package com.ejemplo.camel;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ConsumerRoute extends RouteBuilder {
    @Override
    public void configure() {
        from("rabbitmq:test.camel.exchange"
                + "?hostname=localhost"
                + "&username=guest&password=guest"
                + "&exchangeType=direct"
                + "&routingKey=test.camel.queue"
                + "&queue=test.camel.queue"
                + "&declare=true"
                + "&durable=true"
                + "&autoDelete=false"
                + "&autoAck=true")
            .routeId("consumer-rabbitmq")
            .log("✅ Recibido: ${body}");
    }
}
