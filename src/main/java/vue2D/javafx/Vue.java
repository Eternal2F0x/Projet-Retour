package vue2D.javafx;

import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import labyrinthe.ILabyrinthe;
import labyrinthe.ISalle;
import vue2D.IVue;
import vue2D.AVue;
import vue2D.sprites.ISprite;

/**
 *
 * @author INFO Professors team
 */
public class Vue extends AVue implements IVue {

    Dessin dessin;
    ILabyrinthe labyrinthe;
    public Scene scene;
    private GraphicsContext tampon;

    public Vue(ILabyrinthe labyrinthe) {
        this.labyrinthe = labyrinthe;
        dessin = new Dessin(labyrinthe, this);
        Group root = new Group();
        this.scene = new Scene(root);
        root.getChildren().add(dessin);
    }

    @Override
    public void dessiner() {
        // dessin du fond
        dessin.dessinFond();

        // dessin des salles
        dessin.dessinSalles(labyrinthe.getEtageCourant());
        
        GraphicsContext gc = dessin.getGraphicsContext2D();

        // dessin des sprites
        for (ISprite sprite : this) {
            if (sprite.getPosition().getEtage()
                    == labyrinthe.getEtageCourant()) {
                sprite.animer();
                obscurite(sprite, gc);
                sprite.dessiner(gc);
                gc.setGlobalAlpha(1.0);
            }
        }
    }
    
    @Override
    public boolean add(ISprite sprite) {
        super.add(sprite);

        if (sprite instanceof EventHandler) {
            System.out.println("registering keylistener");
            this.scene.setOnKeyPressed((EventHandler) sprite);
        }

        return true;
    }
    
    private void obscurite(ISprite s, GraphicsContext gc){
        ISalle positionH = null;
        for (ISprite sprite : this) {
            if (sprite.getTypePersonnage()=='h') {
                positionH = sprite.getPosition();
                break;
            }
        }
        
        if (positionH == null){
            return;
        }
        
        int distance = Math.abs(s.getPosition().getX() - positionH.getX())
                + Math.abs(s.getPosition().getY() - positionH.getY());
        
        double lumiere;
        if (distance <= 5) {
            lumiere = 1.0;
        } else if (distance <= 10) {
            lumiere = 0.5;
        } else if (distance <= 15) {
            lumiere = 0.15;
        } else {
            lumiere = 0.0;
        }
        
        gc.setGlobalAlpha(lumiere);
    }
}
