package com.coffeshop.app.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
    private static Properties prop = new Properties();

    static {
        try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) {
                prop.load(is);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getClientId() {
        return prop.getProperty("naver.client.id");
    }

    public static String getClientSecret() {
        return prop.getProperty("naver.client.secret");
    }
    
    public static String getMailUser() {
        return prop.getProperty("mail.user");
    }

    public static String getMailPassword() {
        return prop.getProperty("mail.password");
    }
    
}
