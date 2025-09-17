package DirectMethodCallBetweenBeanAnnotatedMethods;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectConfig {

    @Bean
    public Parrot parrot(){
        Parrot p = new Parrot();
        p.setName("Koko");
        return p;
    }

    @Bean
    public Person person(){
        Person p = new Person();
        p.setName("Ella");
        p.setParrot(parrot()); //Parrot Bean is not created twice. Once the bean is created, it call's it 's reference.
        return p;
    }
}
