package net.engineeringdigest.journalApp.config;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DotenvConfig {

    public DotenvConfig(@Value("${spring.profiles.active:dev}") String activeProfile) {
        // Only load .env file if active profile is 'dev' or 'local'
        if ("dev".equalsIgnoreCase(activeProfile) || "local".equalsIgnoreCase(activeProfile)) {
            try {
                Dotenv dotenv = Dotenv.configure()
                        .directory(System.getProperty("user.dir"))  // project root
                        .ignoreIfMissing()  // don't fail if missing
                        .load();

                System.setProperty("REDIS_HOST", dotenv.get("REDIS_HOST", ""));
                System.setProperty("REDIS_PORT", dotenv.get("REDIS_PORT", ""));
                System.setProperty("REDIS_PASSWORD", dotenv.get("REDIS_PASSWORD", ""));
                System.setProperty("WEATHER_API_KEY", dotenv.get("WEATHER_API_KEY", ""));
                System.setProperty("MONGODB_URI", dotenv.get("MONGODB_URI", ""));
                System.setProperty("MONGODB_DATABASE", dotenv.get("MONGODB_DATABASE", ""));
                System.setProperty("MAIL_USERNAME", dotenv.get("MAIL_USERNAME", ""));
                System.setProperty("MAIL_PASSWORD", dotenv.get("MAIL_PASSWORD", ""));
                System.setProperty("GOOGLE_CLIENT_ID", dotenv.get("GOOGLE_CLIENT_ID", ""));
                System.setProperty("GOOGLE_CLIENT_SECRET", dotenv.get("GOOGLE_CLIENT_SECRET", ""));

                System.out.println(".env loaded successfully for profile: " + activeProfile);
            } catch (Exception e) {
                System.err.println("Failed to load .env: " + e.getMessage());
            }
        } else {
            System.out.println("Skipping .env loading for profile: " + activeProfile);
        }
    }
}
