/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personnages;

import java.util.Collection;
import labyrinthe.ISalle;

/**
 *
 * @author annauleau
 */
public class Monstre extends APersonnage {

    public Monstre(ISalle s){
        setPosition(s);
    }
    
    @Override
    public ISalle faitSonChoix(Collection<ISalle> sallesAccessibles) {
        if (sallesAccessibles.isEmpty()) {
            return getPosition();
        }

        int nombre = (int) (Math.random() * sallesAccessibles.size());
        return sallesAccessibles.toArray(new ISalle[0])[nombre];
    }

    @Override
    public void setGraph(ISalle s) {
    }
}