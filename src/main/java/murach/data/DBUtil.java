package murach.data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class DBUtil {
    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    private static EntityManagerFactory buildEntityManagerFactory() {
        Map<String, String> properties = new HashMap<>();

        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl != null && !dbUrl.isBlank()) {
            properties.put("jakarta.persistence.jdbc.url", dbUrl);
        }
        if (dbUser != null && !dbUser.isBlank()) {
            properties.put("jakarta.persistence.jdbc.user", dbUser);
        }
        if (dbPassword != null && !dbPassword.isBlank()) {
            properties.put("jakarta.persistence.jdbc.password", dbPassword);
        }

        return Persistence.createEntityManagerFactory("emailListPU", properties);
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}