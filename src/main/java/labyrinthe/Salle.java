package labyrinthe;

/**
 *
 * @author annauleau
 */
public class Salle implements ISalle {
    private int x;
    private int y;
    private ESalle type;
    private Etage etage;
    
    public Salle(int X, int Y, ESalle Type, Etage Etage) {
        this.x = X;
        this.y = Y;
        this.type = Type;
        this.etage = Etage;
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public int getY() {
        return this.y;
    }

    @Override
    public ESalle getType() {
        return this.type;
    }

    @Override
    public IEtage getEtage() {
        return this.etage;
    }

    @Override
    public boolean estAdjacente(ISalle autre) {
        //Cas 1 : Même étage
        if (this.etage == autre.getEtage()) {
            return Math.abs(this.x - autre.getX())
                    + Math.abs(this.y - autre.getY()) == 1;
        }

        //Cas 2 : Etage différent
        if (Math.abs(this.etage.getNum() - autre.getEtage().getNum()) == 1) {
            if (this.x == autre.getX() && this.y == autre.getY()) {

                if (this.type == ESalle.ESCALIER_MONTANT
                        && autre.getType() == ESalle.ESCALIER_DESCENDANT) {
                    return true;
                }
                if (this.type == ESalle.ESCALIER_DESCENDANT
                        && autre.getType() == ESalle.ESCALIER_MONTANT) {
                    return true;
                }
            }
        }
    return false;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Salle)) {
            return false;
        }

        Salle autre = (Salle) obj;

        return this.x == autre.x
                && this.y == autre.y
                && this.etage.getNum() == autre.etage.getNum();
    }

    @Override
    public int hashCode() {
        return 31 * (31 * x + y) + etage.getNum();
    }

}
