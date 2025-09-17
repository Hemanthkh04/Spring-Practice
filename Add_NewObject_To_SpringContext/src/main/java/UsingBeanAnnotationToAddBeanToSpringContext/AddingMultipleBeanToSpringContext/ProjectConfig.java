package UsingBeanAnnotationToAddBeanToSpringContext.AddingMultipleBeanToSpringContext;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProjectConfig {

    @Bean(name="Koko")
    public Parrot parrot1(){
        var p = new Parrot();
        p.setName("Koko");
        return p;
    }

    @Bean(value="Miki")
    @Primary
    public Parrot parrot2(){
        var p = new Parrot();
        p.setName("Miki");
        return p;
    }

    @Bean("Riki")
    public Parrot parrot3(){
        var p = new Parrot();
        p.setName("Riki");
        return p;
    }


}
