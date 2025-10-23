package gpb.auditservice.listeners;

import events.GameCreatedEvent;
import events.GameDeletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class GameEventListener {

    private static final Logger log = LoggerFactory.getLogger(GameEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "game-created-queue", durable = "true"),
            exchange = @Exchange(name = "games-exchange", type = "topic"),
            key = "game.created"
    ))
    public void handleGameCreatedEvent(GameCreatedEvent event) {
        log.info("Received new game event: {}.", event);
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "game-deleted-queue", durable = "true"),
            exchange = @Exchange(name = "games-exchange", type = "topic"),
            key = "game.deleted"
    ))
    public void handleGameDeletedEvent(GameDeletedEvent event) {
        log.info("Game with id={} was deleted.", event);
    }
}

