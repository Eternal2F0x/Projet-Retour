package labyrinthe;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import personnages.IPersonnage;

/**
 *
 * @author professor team
 */
public class Labyrinthe extends ArrayList<ISalle> implements ILabyrinthe {
    
    private IEtage etageCourant = new Etage();

    public Labyrinthe() throws IOException {

        Etage etage1 = new Etage(1);
        etage1.charger("etages/etage1N.txt");
        this.addAll(etage1);

        Etage etage2 = new Etage(2);
        etage2.charger("etages/etage2N.txt");
        this.addAll(etage2);

        this.etageCourant = etage1;
    }

    
    @Override
    public Collection<ISalle> sallesAccessibles(IPersonnage heros) {
        int x = heros.getPosition().getX();
        int y = heros.getPosition().getY();
        
        Collection<ISalle> accessibles = new ArrayList<>();

        for (ISalle s : etageCourant) {
            if (Math.abs(s.getX() - x) + Math.abs(s.getY() - y) == 1) {
                accessibles.add(s);
            }
        }
        return accessibles;
    }

    @Override
    public ISalle getEntree() {
        return null;
    }

    @Override
    public ISalle getSortie() {
        return null;   
    }

    @Override
    public IEtage getEtageCourant() {
        return this.etageCourant;
    }

    @Override
    public void setEtageCourant(IEtage etage) {
        this.etageCourant = etage;
    }

    @Override
    public Collection<ISalle> chemin(ISalle u, ISalle v) {
        return null;
    }
    
}
