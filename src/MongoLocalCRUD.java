import com.mongodb.client.*;
import org.bson.Document;
import static com.mongodb.client.model.Filters.*;
import static com.mongodb.client.model.Updates.*;

public class MongoLocalCRUD {
    public static void main(String[] args) {

        String uri = "mongodb://localhost:27017";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase db = mongoClient.getDatabase("iris");
            MongoCollection<Document> col = db.getCollection("iris");

            System.out.println("Connected to local MongoDB!");

            // CREATE
            Document doc = new Document("species", "Iris-new")
                    .append("sepal_length", 50.9)
                    .append("sepal_width", 3.0)
                    .append("petal_length", 5.1)
                    .append("petal_width", 1.8);
            col.insertOne(doc);
            System.out.println("Document inserted!");

            // READ
            for (Document d : col.find(eq("sepal_length", 50.9))) {
                System.out.println("Found: " + d.toJson());
            }

            // UPDATE
            col.updateOne(eq("species", "Iris-new"), set("petal_width", 2.2));
            System.out.println("Document updated!");

            // DELETE
//            col.deleteOne(eq("species", "Iris-new"));
            System.out.println("Document deleted!");
        }
    }
}
