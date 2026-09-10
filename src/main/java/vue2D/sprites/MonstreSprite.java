/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vue2D.sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import labyrinthe.ISalle;
import personnages.IPersonnage;

public class MonstreSprite extends ASprite {

    public MonstreSprite(IPersonnage personnage) {
        super(personnage);

        String[] images = {
            "file:icons/monster/monstre1.gif",
            "file:icons/monster/monstre2.gif",
            "file:icons/monster/monstre3.gif",
            "file:icons/monster/monstre4.gif"
        };

        int nombre = (int) (Math.random() * images.length);
        setSprite(new Image(images[nombre]));
    }

    @Override
    public void dessiner(GraphicsContext g) {
        g.drawImage(image, x, y, 20, 20);
    }

    @Override
    public char getTypePersonnage() {
        return 'm';
    }
}