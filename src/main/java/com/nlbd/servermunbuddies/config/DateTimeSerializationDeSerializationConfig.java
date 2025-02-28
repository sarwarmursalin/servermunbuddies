package com.nlbd.servermunbuddies.config;

import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.boot.autoconfigure.jackson.JacksonAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.format.DateTimeFormatter;

@Configuration
@AutoConfigureBefore({JacksonAutoConfiguration.class})
public class DateTimeSerializationDeSerializationConfig {
    // https://medium.com/@andylke/rest-controller-configure-date-time-format-in-json-response-201e97aa74b0
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jacksonObjectMapperBuilderCustomizer() {
        return jacksonObjectMapperBuilder -> {
            jacksonObjectMapperBuilder
                    .serializers(
                            new LocalDateSerializer(DateTimeFormatter.ISO_DATE),
                            new LocalTimeSerializer(DateTimeFormatter.ISO_TIME),
                            new LocalDateTimeSerializer(DateTimeFormatter.ISO_DATE_TIME))
                    .deserializers(
                            new LocalDateDeserializer(DateTimeFormatter.ISO_DATE),
                            new LocalTimeDeserializer(DateTimeFormatter.ISO_TIME),
                            new LocalDateTimeDeserializer(DateTimeFormatter.ISO_DATE_TIME));
        };
    }
}
