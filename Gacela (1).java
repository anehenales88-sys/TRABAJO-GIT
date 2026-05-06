
package ultimoEntregable;

public class Gacela extends Animal implements Presa {

    @Override
    public void huir() {
        System.out.println("La gacela esta huyendo");
    }

    @Override
    public void esconderse() {
        System.out.println("La gacela esta escondiendose");
    }

    @Override
    public void mover() {
        System.out.println("La gacela se esta moviendo");
    }

    @Override
    public void respirar() {
        System.out.println("La gacela esta respirando");
    }
}
