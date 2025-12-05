package com.devvision.ja.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig {

    @Bean
    public MongoClient mongoClient() {
        //IDE talks with MongoDB Atlas
        return MongoClients.create(
                "mongodb+srv://nghoangson0810_db_user:s08102000@hoangson0810.pilwf1u.mongodb.net/ApplicantProfile?retryWrites=true&w=majority"
        );
    }

//    @Value("${spring.data.mongodb.uri}")
//    private String mongoUri;
//
//    @Value("${spring.data.mongodb.database:ApplicantProfile}")
//    private String databaseName;
//
//    @Bean
//    public MongoClient mongoClient(){
//        ConnectionString connectionString = new ConnectionString(mongoUri);
//        MongoClientSettings settings = MongoClientSettings.builder()
//                .applyConnectionString(connectionString)
//                .build();
//        return MongoClients.create(settings);
//    }

    @Bean
    public MongoTemplate mongoTemplate(){
        return new MongoTemplate(mongoClient(), "ApplicantProfile");
    }
}
