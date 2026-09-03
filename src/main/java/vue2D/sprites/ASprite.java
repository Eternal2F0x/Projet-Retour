package vue2D.sprites;

import java.util.Collection;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import labyrinthe.ISalle;
import personnages.IPersonnage;

/**
 *
 * @author annauleau
 */
public abstract class ASprite implements ISprite {

    protected IPersonnage personnage;
    protected int x;
    protected int y;
    protected Image image;

    public ASprite(IPersonnage personnage) {
        this.personnage = personnage;
        this.x = personnage.getPosition().getX();
        this.y = personnage.getPosition().getY();
    }
    
    public void setSprite(Image sprite){
        image = sprite;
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
    }

    @Override
    public void setCoordonnees(int X, int Y) {
        this.x = X;
        this.y = Y;
    }

    @Override
    public void dessiner(GraphicsContext g) {
        g.drawImage(image, x, y);
    }
}
