package cn.ctyun.apis;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class EbsAccessConfig {
    private static final String config_file_path = "config/ctyun-access.properties";
    private static final Properties properties = new Properties();

    static {
        try (InputStream inputStream = Files.newInputStream(Paths.get(config_file_path))) {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("读取配置文件失败，文件路径：" + config_file_path);
        }
        String endpoint = properties.getProperty("endpoint.ebs");
        String ak = properties.getProperty("ak");
        String sk = properties.getProperty("sk");
        if (endpoint == null || ak == null || sk == null) {
            throw new RuntimeException(
                "配置项残缺，需要的配置项：endpoint.ebs、ak和sk，请检查配置文件：" + config_file_path);
        }
        if (endpoint.isEmpty() || ak.isEmpty() || sk.isEmpty()) {
            throw new RuntimeException("存在配置项赋值为空，请检查配置文件：" + config_file_path);
        }
    }

    private EbsAccessConfig() {
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
