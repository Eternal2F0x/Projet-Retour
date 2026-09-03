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
public class Heros extends APersonnage {
    
    private ISalle position;
    private ISalle salleChoisie;
    
    public void setSalleChoisie(ISalle s) {
        salleChoisie = s;
    }

    @Override
    public void setPosition(ISalle s){
        position = s;
    }
    
    @Override
    public ISalle getPosition(){
        return position;
    }
    
    @Override
    public ISalle faitSonChoix(Collection<ISalle> sallesAccessibles) {
        if (sallesAccessibles.contains(salleChoisie)) {
            return salleChoisie;
        }
        else {
            return position;
        }
    }
    
}
