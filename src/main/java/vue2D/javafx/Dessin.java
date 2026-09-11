package vue2D.javafx;

import java.util.Collection;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import labyrinthe.Etage;
import labyrinthe.ILabyrinthe;
import labyrinthe.ISalle;
import vue2D.AVue;
import vue2D.sprites.ISprite;
import labyrinthe.IEtage;
import labyrinthe.Salle;

/**
 *
 * @author INFO Professors team
 */
public class Dessin extends Canvas {

    private Collection<ISprite> sprites;
    private int unite;

    // donnees labyrinthe labyrinthe
    private ILabyrinthe labyrinthe;
    private int largeur;
    private int hauteur;

    private GraphicsContext tampon;
    private Image murImage;
    private Image solImage;
    private Image escalierM;
    private Image escalierD;
    private Image sortieI;

    public Dessin(ILabyrinthe labyrinthe, Collection<ISprite> sprites) {
        this.labyrinthe = labyrinthe;
        this.sprites = sprites;
        this.unite = AVue.UNITE;
        largeur = labyrinthe.getEtageCourant().getLargeur();
        hauteur = labyrinthe.getEtageCourant().getHauteur();
        setWidth(largeur * unite);
        setHeight(hauteur * unite);
        tampon = this.getGraphicsContext2D();
        chargementImages();
        dessinFond();
    }

    public final void chargementImages() {
        murImage = new Image("file:icons/marbre.gif");
        solImage = new Image("file:icons/ground.gif");
        escalierM = new Image("file:icons/uparrow.gif");
        escalierD = new Image("file:icons/downarrow.gif");
        sortieI = new Image("file:icons/red.gif");
    }

    public final void dessinFond() {
        tampon.drawImage(murImage, 0, 0, unite * largeur,
                unite * hauteur);
    }

    public void dessinSalles(IEtage etage) {
        for (ISalle s : etage) {
            Color c = Color.rgb(200, 200, 200);
            dessinSalle(s, c);
        }
        dessinMurs(etage);
        
        for (ISalle s : etage) {
            obscurite(s);
        }
    }

    public void dessinSalle(ISalle s, Color c) {
        int x = s.getX() * unite;
        int y = s.getY() * unite;
        
        switch(s.getType()) {
            case ESCALIER_MONTANT :
                tampon.drawImage(solImage, x, y, unite, unite);
                tampon.drawImage(escalierM, x, y, unite, unite);
                break;
            case ESCALIER_DESCENDANT :
                tampon.drawImage(solImage, x, y, unite, unite);
                tampon.drawImage(escalierD, x, y, unite, unite);
                break;
            case SORTIE:
                tampon.drawImage(sortieI, x, y, unite, unite);
                break;
            default :
                tampon.drawImage(solImage, x, y, unite, unite);
                break;
        }
    }
    
    public void dessinMurs(IEtage etage) {
        for (int x = 0; x < etage.getLargeur(); x++) {
            for (int y = 0; y < etage.getHauteur(); y++) {

                boolean existe = false;

                for (ISalle s : etage) {
                    if (s.getX() == x && s.getY() == y) {
                        existe = true;
                        break;
                    }
                }

                if (!existe) {
                    ISalle s = new Salle(x, y, null, (Etage) labyrinthe.getEtageCourant());
                    tampon.drawImage(murImage, x * unite, y * unite, unite, unite);
                    obscurite(s);
                }
            }
        }
    }

    public void dessinPlusCourtChemin(ISprite p) {
        // ...
    }

    private void obscurite(ISalle s){
        // Détecte la position du héros parmis tous les sprites avec la méthode getTypePersonnage()
        ISalle positionH = null;
        for (ISprite sprite : sprites) {
            if (sprite.getTypePersonnage()=='h') {
                positionH = sprite.getPosition();
                break;
            }
        }
        
        // Pour la mort pour éviter le crash
        if (positionH == null) {
            return;
        }
        
        // Détection de la distance entre la position du héros et la salle vue
        int distance = Math.abs(s.getX() - positionH.getX())
                + Math.abs(s.getY() - positionH.getY());
        
        // Lumière c'est l'opacité
        double lumiere;
        if (distance <= 5) {
            lumiere = 0.0;
        } else if (distance <= 10) {
            lumiere = 0.5;
        } else if (distance <= 15) {
            lumiere = 0.85;
        } else {
            lumiere = 1;
        }
        
        // Ligne pour applique l'opacité
        tampon.setFill(Color.rgb(0, 0, 0, lumiere));
        
        tampon.fillRect(
            s.getX() * unite,
            s.getY() * unite,
            unite, unite);
    }
}
