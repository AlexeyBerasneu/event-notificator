package com.alexber.eventnotificator.kafka.config;

import com.alexber.eventnotificator.kafka.entity.KafkaEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.LongDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableKafka
public class KafkaConfig {

    @Bean
    public ConsumerFactory<Long, KafkaEvent> consumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "notificator-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, LongDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JacksonJsonDeserializer.class);
        props.put(JacksonJsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        props.put("spring.json.value.default.type", KafkaEvent.class.getName());
        props.put("spring.json.trusted.packages", "com.alexber.eventnotificator.kafka.entity");
        var factory = new DefaultKafkaConsumerFactory<Long, KafkaEvent>(props);
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<Long, KafkaEvent> containerFactory(ConsumerFactory<Long, KafkaEvent> consumerFactory) {
        var factory = new ConcurrentKafkaListenerContainerFactory<Long, KafkaEvent>();
        factory.setConsumerFactory(consumerFactory);
        return factory;
    }
}
