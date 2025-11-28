import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI(
            @Value("${app.api.title}") String title,
            @Value("${app.api.description}") String description,
            @Value("${app.api.version}") String version,
            @Value("${app.api.server-url}") String serverUrl
    ) {
        Server server = new Server()
                .url(serverUrl)
                .description("Local server");

        Info info = new Info()
                .title(title)
                .description(description)
                .version(version);

        return new OpenAPI()
                .info(info)
                .servers(List.of(server));
    }
}