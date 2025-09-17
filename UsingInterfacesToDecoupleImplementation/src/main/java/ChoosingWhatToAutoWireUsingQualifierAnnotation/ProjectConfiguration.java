package ChoosingWhatToAutoWireUsingQualifierAnnotation;

import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"ChoosingWhatToAutoWireUsingQualifierAnnotation.proxies","ChoosingWhatToAutoWireUsingQualifierAnnotation.services","ChoosingWhatToAutoWireUsingQualifierAnnotation.repositories"} )
public class ProjectConfiguration {
}
