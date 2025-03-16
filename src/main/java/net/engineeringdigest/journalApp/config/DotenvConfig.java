// package net.engineeringdigest.journalApp.config;

// import io.github.cdimascio.dotenv.Dotenv;
// import org.springframework.context.annotation.Configuration;

// @Configuration
// public class DotenvConfig {
//     static {
//         // Load environment variables from the .env file
//         Dotenv dotenv = Dotenv.configure()
//                 .directory(System.getProperty("user.dir")) // Use root directory
//                 .load();
//         // Set environment variables as system properties

//         System.setProperty("REDIS_HOST", dotenv.get("REDIS_HOST"));
//         System.setProperty("REDIS_PORT",dotenv.get("REDIS_PORT"));
//         System.setProperty("REDIS_PASSWORD",dotenv.get("REDIS_PASSWORD"));
//         System.setProperty("WEATHER_API_KEY",dotenv.get("WEATHER_API_KEY"));
//         System.setProperty("MONGODB_URI", dotenv.get("MONGODB_URI"));
//         System.setProperty("MONGODB_DATABASE", dotenv.get("MONGODB_DATABASE"));
//         System.setProperty("MAIL_USERNAME", dotenv.get("MAIL_USERNAME"));
//         System.setProperty("MAIL_PASSWORD", dotenv.get("MAIL_PASSWORD"));
//         System.setProperty("GOOGLE_CLIENT_ID", dotenv.get("GOOGLE_CLIENT_ID"));
//         System.setProperty("GOOGLE_CLIENT_SECRET", dotenv.get("GOOGLE_CLIENT_SECRET"));





//     }
// }
