package com.easyJava.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PropertiesUtils {
    private static final Logger LOGGER = Logger.getLogger(PropertiesUtils.class.getName());
    private static Properties props = new Properties();
    private static Map<String, String> PROPER_MAP = new ConcurrentHashMap();

    static {
        InputStream is = null;
        try {
            is = PropertiesUtils.class.getClassLoader().getResourceAsStream("application.properties");
            if (is == null) {
                LOGGER.log(Level.SEVERE, "application.properties file not found in classpath.");
                // 可以在这里进行一些默认配置的初始化等操作，比如给PROPER_MAP设置一些默认键值对
            } else {
                props.load(is);

                Iterator<Object> iterator = props.keySet().iterator();
                while (iterator.hasNext()) {
                    String key = (String) iterator.next();
                    PROPER_MAP.put(key, props.getProperty(key));
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error loading properties file", e);
        } finally {
            if (is!= null) {
                try {
                    is.close();
                } catch (IOException e) {
                    LOGGER.log(Level.SEVERE, "Error closing input stream", e);
                }
            }
        }
    }

    public static String getString(String key) {
        return PROPER_MAP.get(key);
    }

    public static void main(String[] args) {
        // 这里可以调用getString方法验证获取配置值的功能
        String value = PropertiesUtils.getString("path.base");
        System.out.println("Value for key 'some.key': " + value);
    }
}
