package com.company.customer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableMongoAuditing // This tells Spring to automatically track time!
public class MongoConfig {
}
