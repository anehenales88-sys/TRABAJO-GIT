package ultimoEntregable;

public class Leon extends Animal implements Depredador {
	

	    @Override
	    public void cazar() {
	        System.out.println("El leon esta cazando");
	    }

	    @Override
	    public void observar() {
	        System.out.println("El leon observa su presa");
	    }
	}


