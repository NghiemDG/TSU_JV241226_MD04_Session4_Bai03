package ra.session04_ex01.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "ra.session04_ex01")
public class AppConfig {
    //cấu hình resolver
    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver viewResol = new InternalResourceViewResolver();
        viewResol.setPrefix("/WEB-INF/views/");
        viewResol.setSuffix(".jsp");
        return viewResol;
    }
}
