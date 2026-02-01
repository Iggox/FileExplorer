package evaluacion;

/**
 * Clase principal desde donde se llama a los componentes
 */

public class Principal {

	/**
	 * Llama e inicializa la interfaz junto con la lógica correspondiente.
	 * @param no se necesitan parametros.
	 */
	
	public static void main(String[] args) {
		Vista vista = new Vista();
		Controlador controlador = new Controlador(vista);
	}

}
