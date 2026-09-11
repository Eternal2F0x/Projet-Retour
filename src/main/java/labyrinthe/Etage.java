package labyrinthe;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author INFO Professors team
 */
public class Etage extends ArrayList<ISalle> implements IEtage {

    private int largeur;
    private int hauteur;
    private int num;
    
    public Etage(){
        largeur = 40;
        hauteur = 40;
        num = 1;
    }
    
    public Etage(int id){
        this.num = id;
    }
 
    @Override
    public void charger(String file) throws IOException {
        this.clear();
        List<String> lignes = Files.readAllLines(Paths.get(file));
        // dimensions
        String entete = lignes.get(0);
        String[] mots = entete.split(" ");
        largeur = Integer.parseInt(mots[0]);
        hauteur = Integer.parseInt(mots[1]);
        lignes.remove(0);
        // salles
        for (String ligne : lignes){
            mots = ligne.split(" ");
            
            int x = Integer.parseInt(mots[0]);
            int y = Integer.parseInt(mots[1]);
            char letter = mots[2].charAt(0);
            // Avec tous les éléments, de la ligne on cherche son type
            ESalle type = getType(letter);
   
            // On créé la salle
            Salle salle = new Salle(x, y, type, this);
            this.add(salle);
        }
    }
    
    @Override
    public int getLargeur() {
        return largeur;
    }

    @Override
    public int getHauteur() {
        return hauteur;
    }  

    @Override
    public int getNum() {
        return num;
    }
    
    /**
     * Méthode pour avoir avec une lettre le type de la salle qui correspond
     * @param letter lettre de la salle
     * @return le ESalle correspondant
     */
    public ESalle getType(char letter) {
        ESalle type;
        switch(letter) {
                    case 'N' :
                        type = ESalle.NORMALE;
                        break;
                    case 'M' :
                        type = ESalle.ESCALIER_MONTANT;
                        break;
                    case 'D' :
                        type = ESalle.ESCALIER_DESCENDANT;
                        break;
                    case 'E' :
                        type = ESalle.ENTREE;
                        break;
                    case 'S' :
                        type = ESalle.SORTIE;
                        break;
                    default :
                        type = null;
                        break;
        }
        return type;   
    }
}
