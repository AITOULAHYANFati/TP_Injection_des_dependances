package net.aitoulahyan.pres;

import net.aitoulahyan.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PresSpringXml {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        IMetier m = (IMetier)context.getBean("metier");
        System.out.println("RES = "+m.calcul());
    }

}
