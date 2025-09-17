package ChoosingWhatToAutoWireUsingPrimaryAnnotation;

import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"ChoosingWhatToAutoWireUsingPrimaryAnnotation.proxies","ChoosingWhatToAutoWireUsingPrimaryAnnotation.services","ChoosingWhatToAutoWireUsingPrimaryAnnotation.repositories"} )
public class ProjectConfiguration {
}
