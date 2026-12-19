package com.candor.banking;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Reads settings from config.properties. A -Dname=value on the command line wins. */
public final class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getResourceAsStream("/config.properties")) {
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read config.properties", e);
        }
    }

    private Config() {
    }

    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }
}
