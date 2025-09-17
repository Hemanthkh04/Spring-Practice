package SingeltonScope;

import SingeltonScope.services.CommentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"SingeltonScope.services","SingeltonScope.repositories"})
public class ProjectConfig {


}
