package org.todo.data;

import java.io.InputStream;
import java.util.Properties;

public class Environment {

    public static final String APP_URL;
    public static final String USER_LOGIN;
    public static final String USER_PASS;

    static {
        String env = System.getProperty("env");
        String filename = "/" + env + "_env.properties";
        try {
            InputStream file = Environment.class.getResourceAsStream(filename);
            Properties cfg = new Properties();
            cfg.load(file);
            APP_URL = cfg.getProperty("APP_URL");
            USER_LOGIN = cfg.getProperty("USER_LOGIN");
            USER_PASS = cfg.getProperty("USER_PASS");
        } catch (Exception e) {
            throw new RuntimeException("Nie znalazlem pliku o nazwie: " + filename);
        }
    }
}
