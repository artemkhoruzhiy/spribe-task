package config;

public interface Configuration {

    static String getUrl() {
        return System.getProperty("testUrl", "http://3.68.165.45");
    }

}
