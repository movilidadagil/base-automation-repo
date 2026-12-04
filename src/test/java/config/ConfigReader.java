package config;

import javax.print.DocFlavor;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConfigReader {
    public static Properties props = new Properties();
    private static final Pattern PLACEHOLDER = Pattern.compile("\\$\\{([^}:]+)(?::([^}]*))?}");

    public static void load(){

        try (InputStream is = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties");
             Reader reader = new InputStreamReader(
                     Objects.requireNonNull(is, "config.properties bulunamadı"),
                     StandardCharsets.UTF_8)) {
            props.load(reader);
        }catch (IOException e){
            System.out.printf("exception is thrown");
        }
    }

    public static String getString(String key, String raw){
        return resolve(key, raw);
    }
    private static String resolve(String key, String raw) {
        Matcher m = PLACEHOLDER.matcher(raw);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            String varName = m.group(1);
            String defaultValue = m.group(2);

            String value = System.getenv(varName);
            if (value == null) value = System.getProperty(varName); // mvn -DAPP_PASSWORD=...
            if (value == null) value = defaultValue;
            if (value == null) {
                throw new IllegalStateException(
                        "'" + key + "' için '" + varName + "' environment variable tanımlı değil");
            }
            m.appendReplacement(sb, Matcher.quoteReplacement(value));
        }
        m.appendTail(sb);
        return sb.toString();
    }
}
