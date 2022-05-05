package com.grocery.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import java.net.URI;
import java.net.URISyntaxException;


@Configuration
@EnableMongoRepositories(basePackages = "com.grocery.repository")
public class MongoConfig extends AbstractMongoClientConfiguration {
    /*@Value("${spring.data.mongodb.port}")
    private String port;*/
     
    @Value("${spring.data.mongodb.uri}")
    private String dbName;


    @Override
    public MongoClient mongoClient() {
        return MongoClients.create(dbName);
    }

    @Bean
    public MongoTemplate mongoTemplate() throws Exception {
        return new MongoTemplate(mongoClient(), getDatabaseName());
    }
 
    @Override
    protected String getDatabaseName() {
        try {
            URI uri = new URI(dbName);
            return uri.getPath().replace("/", "");
        } catch (URISyntaxException e) {
            return null;
        }
    }

    @Bean
    @Override
    public MongoDatabaseFactory mongoDbFactory() {
        return new SimpleMongoClientDatabaseFactory(this.mongoClient(), this.getDatabaseName());
    }
}
