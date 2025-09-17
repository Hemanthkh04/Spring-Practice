package UsingAutowiredAnnotationToInjectBeans.UsingFieldInjection;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "UsingAutowiredAnnotationToInjectBeans")
public class ProjectConfig {

    @Bean
    public Parrot parrot(){
        Parrot p = new Parrot();
        p.setName("Koko");
        return p;
    }

    @Bean
    public Person person(Parrot parrot){//We instruct Spring to provide a bean from its context by defining a parameter for the method.
        Person p = new Person();
        p.setName("Ella");
        p.setParrot(parrot); //We set the value of the person's attribute with the reference Spring provided.
        return p;
    }
    //Spring injects parrot bean into this parameter => Dependency Injection(Framework setting a value into a specific field or parameter.
}
