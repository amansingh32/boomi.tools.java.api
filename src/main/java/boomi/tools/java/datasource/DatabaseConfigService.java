package boomi.tools.java.datasource;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
public class DatabaseConfigService {

    private final Environment env;

    public DatabaseConfigService(Environment env) {
        this.env = env;
    }

    public String getUrl(String identifier) {
        return env.getProperty("db." + identifier + ".url");
    }

    public String getUsername(String identifier) {
        return env.getProperty("db." + identifier + ".username");
    }

    public String getPassword(String identifier) {
        return env.getProperty("db." + identifier + ".password");
    }
}
