package WithDependencyInjection;

import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"WithDependencyInjection.proxies","WithDependencyInjection.services","WithDependencyInjection.repositories"} )
public class ProjectConfiguration {
}
