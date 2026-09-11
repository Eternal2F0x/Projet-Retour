package application;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import labyrinthe.ESalle;
import labyrinthe.ILabyrinthe;
import labyrinthe.ISalle;
import personnages.Heros;
import personnages.Monstre;
import vue2D.IVue;
import vue2D.sprites.HerosSprite;
import vue2D.sprites.ISprite;
import vue2D.sprites.MonstreSprite;

/**
 *
 * @author arpecher
 */
public class Core {
    ISprite heros;
    ILabyrinthe labyrinthe;

    protected void initLabyrinthe() throws IOException {
        // creation du labyrinthe
        labyrinthe = new labyrinthe.Labyrinthe();
    }

    protected void initSprites(IVue vue) {
        // creation du heros 
        Heros h = new personnages.Heros(labyrinthe.getEntree());
        this.heros = new HerosSprite(h, labyrinthe);
        vue.add(this.heros);
        ArrayList<ISalle> salles;
        salles = new ArrayList(labyrinthe);

        // creation des 13 ennemis
        int nombre;
        Monstre m;
        MonstreSprite sprite;
        for (int i = 0; i < 13; i++) {
            ISalle salle;

            // salle d'apparition du monstre
            do {
                nombre = (int) (Math.random() * salles.size()-1);
                salle = salles.get(nombre);
            } while (salle.getType() != ESalle.NORMALE);

            m = new Monstre(salle);
            sprite = new MonstreSprite(m);

            vue.add(sprite);
        }
    }

    protected void jeu(IVue vue) {
        // boucle principale
        ISalle destination;
        while (!labyrinthe.getSortie().equals(heros.getPosition())) {
            // ajustement etage courant: celui du héros
            labyrinthe.setEtageCourant(heros.getPosition().getEtage());
            // choix et deplacements de chaque sprite
            for (ISprite s : vue) {
                Collection<ISalle> sallesAccessibles = labyrinthe.sallesAccessibles(s);
                destination = s.faitSonChoix(sallesAccessibles); // on demande au personnage de faire son choix de salle
                s.setPosition(destination); // deplacement
            }
            
            // detection des collisions
            boolean collision = false;
            ISprite monstre = null;
            for (ISprite s : vue) {
                if (s != heros) {
                    if (s.getPosition() == heros.getPosition()) {
                        System.out.println("Collision !!");
                        collision = true;
                        monstre = s;
                    }
                }
            }
            if (collision) {
                vue.remove(monstre);
                vue.remove(heros);
                System.out.println("Perdu !");
            }

            // vitesse de déplacement des éléments du jeu
            temporisation(300);
        }
        System.out.println("Gagné!");
    }

    protected void temporisation(int nb) {
        try {
            Thread.sleep(nb); // pause de nb millisecondes
        } catch (InterruptedException ie) {
        }
    }
}
