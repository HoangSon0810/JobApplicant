package applicant.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
@ComponentScan(basePackages = {"applicant", "auth", "common"})
public class JobApplicantDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(JobApplicantDemoApplication.class, args);
    }

    //Test MongoDB connection
    @Bean
    CommandLineRunner testMongoDbConnection (MongoTemplate mongoTemplate){
        return args -> {
            try {
                var serverStatus = mongoTemplate.executeCommand("{serverStatus: 1}");
                System.out.println("Successfully connect to MongoDB Atlas");
                System.out.println("Cluster time: " + serverStatus.get("localTime"));
                System.out.println("Uptime : " + serverStatus.get("uptime") + "seconds");
                System.out.println("Host: " + serverStatus.get("host"));

                //List all database
                System.out.println("Database in this cluster: ");
                mongoTemplate.getDb().listCollectionNames().forEach(System.out::println);

                //Insert and immediately read back a text document
                var testCollection = mongoTemplate.getCollection("Connection test: ");
                var doc = org.bson.Document.parse("{\"message\" : \"Hello from Spring Boot\", \"timestamp\" : " + System.currentTimeMillis() + "}");
                testCollection.insertOne(doc);
                System.out.println("\nSuccessfully inserted test document!");

                //Read it back
                var found = testCollection.find().first();
                System.out.println("Read back: " + found.toJson());

                System.out.println("\nMongoDB Atlas connection is 100% working");
            } catch (Exception e){
                System.err.println("Connection failed" + e.getMessage());
                e.printStackTrace();
            }
        };
    }
}