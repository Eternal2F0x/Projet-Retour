package vue2D.sprites;

import java.util.Collection;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import labyrinthe.ISalle;
import personnages.IPersonnage;
import vue2D.AVue;

/**
 *
 * @author annauleau
 */
public abstract class ASprite implements ISprite {

    protected IPersonnage personnage;
    protected int x;
    protected int y;
    protected int oldx;
    protected int oldy;
    protected Image image;

    public ASprite(IPersonnage personnage) {
        this.personnage = personnage;
        x = personnage.getPosition().getX() * AVue.UNITE;
        y = personnage.getPosition().getY() * AVue.UNITE;
        oldx = x;
        oldy = y;
    }
    
    public void setSprite(Image sprite){
        image = sprite;
    }
    
    public IPersonnage getPersonnage() {
        return personnage;
    }

    @Override
    public ISalle faitSonChoix(Collection<ISalle> sallesAccessibles) {
        return personnage.faitSonChoix(sallesAccessibles);
    }

    @Override
    public ISalle getPosition() {
        return personnage.getPosition();
    }

    @Override
    public void setPosition(ISalle s) {
        personnage.setPosition(s);
        x = s.getX() * AVue.UNITE;
        y = s.getY() * AVue.UNITE;
    }

    @Override
    public void setCoordonnees(int X, int Y) {
        oldx = x;
        oldy = y;
        this.x = X;
        this.y = Y;
    }

    @Override
    public void dessiner(GraphicsContext g) {
        g.drawImage(image, oldx, oldy);
    }
    
    @Override
    public void animer() {   
        if (oldx < x) {
            oldx++;
        }
        if (oldy < y) {
            oldy++;
        }
        if (oldx > x) {
            oldx--;
        }
        if (oldy > y) {
            oldy--;
        }
    }
    
    public boolean mouvement() {
        if (x == oldx && y == oldy) {
            return false;
        } else {
            return true;
        }
    }
}
