import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.FindIterable;

import org.bson.Document;

public class CustomerMongoCRUD {

    private static final String CONNECTION_STRING = "mongodb://localhost:27017";

    public void runCRUD() {

        MongoClient mongoClient = null;

        try {

            mongoClient = MongoClients.create(CONNECTION_STRING);

            MongoDatabase database = mongoClient.getDatabase("customerdb");
            MongoCollection<Document> collection =
                    database.getCollection("customers");

            // Insert
            insertCustomer(collection, "1", "Caiden Young", "123 Main St");
            insertCustomer(collection, "2", "Alice Smith", "456 Oak Ave");
            insertCustomer(collection, "3", "Bob Johnson", "789 Pine Rd");

            // Read
            readCustomers(collection);

            // Update
            updateCustomer(collection, "1", "Updated Address");

            // Read again
            readCustomers(collection);

            // Delete
            deleteCustomer(collection, "2");

        } finally {
            if (mongoClient != null) {
                mongoClient.close();
            }
        }
    }

    private void insertCustomer(MongoCollection<Document> collection,
                                String id,
                                String name,
                                String address) {

        Document document = new Document("id", id)
                .append("name", name)
                .append("address", address);

        collection.insertOne(document);
    }

    private void readCustomers(MongoCollection<Document> collection) {

        FindIterable<Document> customers = collection.find();

        for (Document customer : customers) {
            System.out.println(customer.toJson());
        }
    }

    private void updateCustomer(MongoCollection<Document> collection,
                                String id,
                                String newAddress) {

        Document query = new Document("id", id);
        Document update =
                new Document("$set",
                        new Document("address", newAddress));

        collection.updateOne(query, update);
    }

    private void deleteCustomer(MongoCollection<Document> collection,
                                String id) {

        Document query = new Document("id", id);
        collection.deleteOne(query);
    }
}