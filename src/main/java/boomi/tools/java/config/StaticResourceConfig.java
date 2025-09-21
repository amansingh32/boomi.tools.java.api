package boomi.tools.java.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Map URL /files/** → Local folder C:/Uploaded-files/
        registry.addResourceHandler("/files/**")
                .addResourceLocations("file:C:/Uploaded-files/");
    }
}