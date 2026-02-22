package net.aitoulahyan.metier;

import net.aitoulahyan.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MetierImpl implements IMetier {
    @Autowired
    @Qualifier("d2")
    private IDao dao;
    /*public MetierImpl(IDao dao){
        this.dao = dao;
    }*/
    public void setDao(IDao dao){
        this.dao=dao;
    }
    @Override
    public double calcul() {
        double t = dao.getData();
        return t*43/3;

    }
}
