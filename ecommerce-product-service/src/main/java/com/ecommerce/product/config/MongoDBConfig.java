package com.ecommerce.product.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * MongoDB Configuration
 */
@Configuration
@EnableMongoAuditing
public class MongoDBConfig {
    // MongoDB configuration is handled through application.properties
    // The @EnableMongoAuditing annotation enables automatic tracking of createdAt and updatedAt fields
}
