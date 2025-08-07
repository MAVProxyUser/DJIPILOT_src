import java.io.*;
import java.util.Date;

public class CookieUtil {

    public static void main(String[] args) {
        // Example usage
        // Assuming you have a serialized cookie object in a file named "serializedCookie.txt"
        String filePath = "serializedCookie.txt";
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            SerializableCookie serializableCookie = (SerializableCookie) objectInputStream.readObject();
            objectInputStream.close();
            fileInputStream.close();

            Cookie cookie = serializableCookie.getCookie();
            if (cookie != null) {
                System.out.println("Cookie Name: " + cookie.getName());
                System.out.println("Cookie Value: " + cookie.getValue());
                System.out.println("Cookie Expiry Date: " + cookie.getExpiryDate());
            } else {
                System.out.println("Failed to decode cookie.");
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // This method and its related hexStringToByteArray can be removed as we're directly deserializing now.
    /*
    protected static Cookie decodeCookie(String s) {
        // Method body removed
    }

    protected static byte[] hexStringToByteArray(String s) {
        // Method body removed
    }
    */

    static class SerializableCookie implements Serializable {
        private static final long serialVersionUID = 1L;
        private final Cookie cookie;

        public SerializableCookie(Cookie cookie) {
            this.cookie = cookie;
        }

        public Cookie getCookie() {
            return cookie;
        }
    }

    static class Cookie implements Serializable {
        private static final long serialVersionUID = 1L;
        private String name;
        private String value;
        private Date expiryDate;

        public Cookie(String name, String value, Date expiryDate) {
            this.name = name;
            this.value = value;
            this.expiryDate = expiryDate;
        }

        public String getName() {
            return name;
        }

        public String getValue() {
            return value;
        }

        public Date getExpiryDate() {
            return expiryDate;
        }
    }
}

