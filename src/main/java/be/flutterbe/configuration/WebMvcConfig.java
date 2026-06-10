package be.flutterbe.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerTypePredicate;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void configurePathMatch(PathMatchConfigurer configurer) {
        // Map controllers in the v1 package to /api/v1
        configurer.addPathPrefix("/api/v1", HandlerTypePredicate.forBasePackage("be.flutterbe.controller.v1"));
    }
}
