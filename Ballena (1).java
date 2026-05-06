package ultimoEntregable;

public class Ballena extends Mamifero implements Presa {

	    @Override
	    public void huir() {
	        System.out.println("La ballena huye nadando");
	    }

	    @Override
	    public void esconderse() {
	        System.out.println("La ballena se esconde en el mar");
	    }

	    @Override
	    public void amamantar() {
	        System.out.println("La ballena amamanta a su cria");
	    }
	}


