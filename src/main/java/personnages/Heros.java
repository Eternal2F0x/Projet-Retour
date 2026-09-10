/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personnages;

import java.util.Collection;
import labyrinthe.ISalle;
import vue2D.sprites.HerosSprite;

/**
 *
 * @author annauleau
 */
public class Heros extends APersonnage {

    private ISalle salleChoisie;

    public Heros(ISalle s) {
        setPosition(s);
        salleChoisie = s;
    }

    public void setSalleChoisie(ISalle s) {
        salleChoisie = s;
    }

    @Override
    public ISalle faitSonChoix(Collection<ISalle> sallesAccessibles) {
        if (sallesAccessibles.contains(salleChoisie)) {
            return salleChoisie;
        } else {
            return getPosition();
        }
    }

    @Override
    public void setGraph(ISalle s) {
    }
}