package net.aitoulahyan.pres;

import net.aitoulahyan.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PreseSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext("net.aitoulahyan");
        IMetier m = (IMetier)context.getBean(IMetier.class);
        System.out.println("RES = "+m.calcul());
    }
}
