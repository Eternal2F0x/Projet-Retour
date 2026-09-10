package vue2D.sprites;

import java.util.Collection;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.image.Image;
import labyrinthe.ESalle;
import labyrinthe.ILabyrinthe;
import labyrinthe.ISalle;
import personnages.Heros;
import personnages.IPersonnage;
import vue2D.AVue;

public class HerosSprite extends ASprite implements EventHandler<KeyEvent> {

    private ILabyrinthe labyrinthe;
    private int x;
    private int y;

    public HerosSprite(IPersonnage personnage, ILabyrinthe l) {
        super(personnage);
        this.x = personnage.getPosition().getX() * AVue.UNITE;
        this.y = personnage.getPosition().getY() * AVue.UNITE;
        labyrinthe = l;
        setSprite(new Image("file:icons/link/LinkRunShieldL1.gif"));
    }

    @Override
    public void handle(KeyEvent event) {
        Heros heros = (Heros) personnage;
        Collection<ISalle> salles = labyrinthe.sallesAccessibles(personnage);

        for (ISalle salle : salles) {
            if (event.getCode() == KeyCode.LEFT
                    && salle.getX() < getPosition().getX()) {
                heros.setSalleChoisie(salle);
                setSprite(new Image("file:icons/link/LinkRunShieldL1.gif"));

            }

            if (event.getCode() == KeyCode.RIGHT
                    && salle.getX() > getPosition().getX()) {
                heros.setSalleChoisie(salle);
                setSprite(new Image("file:icons/link/LinkRunR1.gif"));

            }

            if (event.getCode() == KeyCode.UP
                    && salle.getY() < getPosition().getY()) {
                heros.setSalleChoisie(salle);
                setSprite(new Image("file:icons/link/LinkRunU1.gif"));
            }

            if (event.getCode() == KeyCode.DOWN
                    && salle.getY() > getPosition().getY()) {
                heros.setSalleChoisie(salle);
                setSprite(new Image("file:icons/link/LinkRunShieldD1.gif"));
            }

            if (event.getCode() == KeyCode.SPACE
                    && salle.getType() == ESalle.ESCALIER_MONTANT) {
                heros.setSalleChoisie(salle);
            }

            if (event.getCode() == KeyCode.SPACE
                    && salle.getType() == ESalle.ESCALIER_DESCENDANT) {
                heros.setSalleChoisie(salle);
            }
        }
    }
    
    public void animer(ISalle destination) {
        int destinationX = destination.getX() * AVue.UNITE;
        int destinationY = destination.getY() * AVue.UNITE;
        
        if (x < destinationX) {
            x++;
        }
        if (y < destinationY) {
            y++;
        }
        if (x > destinationX) {
            x--;
        }
        if (y > destinationY) {
            y--;
        }
    }
    
    public boolean mouvement() {
        int destinationX = getPosition().getX() * AVue.UNITE;
        int destinationY = getPosition().getY() * AVue.UNITE;
        
        if (x == destinationX && y == destinationY) {
            return false;
        } else {
            return true;
        }
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }

    @Override
    public void setGraph(ISalle s) {
        while (mouvement()) {
            animer(s);
        }
    }
}