package com.provider.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic newTopicBean() {
        Map<String, String> configuracions = new HashMap<>();
        configuracions.put(TopicConfig.CLEANUP_POLICY_CONFIG, TopicConfig.CLEANUP_POLICY_DELETE);
        configuracions.put(TopicConfig.RETENTION_MS_CONFIG, "86400000");
        configuracions.put(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824");
        configuracions.put(TopicConfig.MAX_MESSAGE_BYTES_CONFIG, "1000012");

        return TopicBuilder
                .name("topic-de-prueba")
                .partitions(2)
                .replicas(2)
                .configs(configuracions)
                .build();
    }
}
