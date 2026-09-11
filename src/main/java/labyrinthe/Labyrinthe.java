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

        // Initialisation de l'étage 1 et de ses salles
        Etage etage1 = new Etage(1);
        etage1.charger("etages/etage1N.txt");
        this.addAll(etage1);

        // Initialisation de l'étage 2 et de ses salles 
        Etage etage2 = new Etage(2);
        etage2.charger("etages/etage2N.txt");
        this.addAll(etage2);

        this.etageCourant = etage1;
    }

    
    @Override
    public Collection<ISalle> sallesAccessibles(IPersonnage heros) {
        Collection<ISalle> accessibles = new ArrayList<>();

        for (ISalle s : this) {
            if (heros.getPosition().estAdjacente(s)) {
                accessibles.add(s);
            }
        }

        return accessibles;
    }

    @Override
    public ISalle getEntree() {
        for (ISalle salle : this) {
            if (salle.getType() == ESalle.ENTREE) {
                return salle;
            }
        }
        return null;
    }

    @Override
    public ISalle getSortie() {
        for (ISalle salle : this) {
            if (salle.getType() == ESalle.SORTIE) {
                return salle;
            }
        }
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
