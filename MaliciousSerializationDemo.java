import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class MaliciousSerializationDemo {

    public static void main(String[] args) {
        serializeMaliciousObject();
    }

    private static void serializeMaliciousObject() {
        MaliciousCookie maliciousCookie = new MaliciousCookie();
        try (FileOutputStream fileOut = new FileOutputStream("serializedCookie.txt");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(maliciousCookie);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class MaliciousCookie implements Serializable {
        private void readObject(ObjectInputStream ois) throws Exception {
            // Custom code executed during deserialization
            System.out.println("pwnt");
            ois.defaultReadObject(); // Normally, you would call this to deserialize any non-transient fields
        }
    }
}


