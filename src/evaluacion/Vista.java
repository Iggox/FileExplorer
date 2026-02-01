package evaluacion;

import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JComboBox;
import javax.swing.JEditorPane;

	/**
	 * Clase dedicada a la construcción de la interfaz gráfica
	 */
public class Vista {

	private JFrame frame;
	private JButton botonAbrir;
	private JLabel mostrarRuta; 
	private JList<String> listarArchivos;
	private DefaultListModel<String> modelo;
	private JButton botonVolver;
	private JTextField textField_Buscar;
	private JTextField textField_Reemplazar;
	private JButton botonBuscar;
	private JButton botonReemplazar;
	private JButton botonGuardar;
	private JButton botonInformacion;
	private JButton botonNuevoFichero;
	private JButton botonNuevaCarpeta;
	private JLabel opcionesFichero;
	private JComboBox<String> desplegableFichero;
	private JLabel opcionesCarpeta;
	private JComboBox<String> desplegableCarpeta;
	private JEditorPane editorTexto;
	
	public Vista() {
		initialize();
	}
	
	/**
	 * Establece toda la estructura de la interfaz gráfica y la muestra
	 */
	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 930, 581);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JScrollPane scrollPane_Original = new JScrollPane();
		scrollPane_Original.setBounds(354, 45, 550, 439);
		frame.getContentPane().add(scrollPane_Original);
		
		editorTexto = new JEditorPane();
		scrollPane_Original.setViewportView(editorTexto);
		editorTexto.setEditable(false);
		editorTexto.setContentType("text/html");
		
		botonAbrir = new JButton("Abrir");
		botonAbrir.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonAbrir.setBounds(10, 11, 78, 27);
		frame.getContentPane().add(botonAbrir);
		
		mostrarRuta = new JLabel("Esperando a seleccionar una ruta...");
		mostrarRuta.setBounds(98, 12, 702, 27);
		frame.getContentPane().add(mostrarRuta);
		
		textField_Reemplazar = new JTextField();
		textField_Reemplazar.setColumns(10);
		textField_Reemplazar.setBounds(594, 495, 113, 27);
		frame.getContentPane().add(textField_Reemplazar);
		
		botonBuscar = new JButton("Buscar");
		botonBuscar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonBuscar.setBounds(477, 495, 78, 27);
		frame.getContentPane().add(botonBuscar);
		
		botonReemplazar = new JButton("Reemplazar");
		botonReemplazar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonReemplazar.setBounds(717, 495, 99, 27);
		frame.getContentPane().add(botonReemplazar);
		
		botonGuardar = new JButton("Guardar");
		botonGuardar.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonGuardar.setBounds(826, 495, 78, 27);
		frame.getContentPane().add(botonGuardar);
		
		JScrollPane scrollPane_Modificado = new JScrollPane();
		scrollPane_Modificado.setBounds(10, 45, 203, 439);
		frame.getContentPane().add(scrollPane_Modificado);
		
		
		modelo = new DefaultListModel<>();
		listarArchivos = new JList<>(modelo);
		scrollPane_Modificado.setViewportView(listarArchivos);

		textField_Buscar = new JTextField();
		textField_Buscar.setBounds(354, 495, 113, 27);
		frame.getContentPane().add(textField_Buscar);
		textField_Buscar.setColumns(10);
		
		botonVolver = new JButton("Volver");
		botonVolver.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonVolver.setBounds(10, 494, 78, 27);
		frame.getContentPane().add(botonVolver);
		
		botonInformacion = new JButton("Info");
		botonInformacion.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonInformacion.setBounds(223, 79, 121, 27);
		frame.getContentPane().add(botonInformacion);
		
		botonNuevoFichero = new JButton("Nuevo fichero");
		botonNuevoFichero.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonNuevoFichero.setBounds(223, 116, 121, 27);
		frame.getContentPane().add(botonNuevoFichero);
		
		botonNuevaCarpeta = new JButton("Nueva carpeta");
		botonNuevaCarpeta.setFont(new Font("Tahoma", Font.PLAIN, 12));
		botonNuevaCarpeta.setBounds(223, 154, 121, 27);
		frame.getContentPane().add(botonNuevaCarpeta);
		
		opcionesFichero = new JLabel("Opciones fichero");
		opcionesFichero.setBounds(223, 202, 121, 14);
		frame.getContentPane().add(opcionesFichero);
		
		String[] arrayOpcionesFichero = {"","Mostrar contenido","Renombrar","Copiar","Suprimir","Editar"};
		desplegableFichero= new JComboBox<String>(arrayOpcionesFichero);
		desplegableFichero.setBounds(223, 227, 121, 22);
		frame.getContentPane().add(desplegableFichero);
		
		opcionesCarpeta = new JLabel("Opciones carpeta");
		opcionesCarpeta.setBounds(223, 275, 121, 14);
		frame.getContentPane().add(opcionesCarpeta);
		
		String[] arrayOpcionesCarpeta = {"","Explorar","Renombrar","Suprimir"};
		desplegableCarpeta = new JComboBox<String>(arrayOpcionesCarpeta);
		desplegableCarpeta.setBounds(223, 300, 121, 22);
		frame.getContentPane().add(desplegableCarpeta);
		
		this.frame.setVisible(true);
	}
	
	/**
	 * Métodos para acceder a los elementos de la interfaz gráfica y trabajar con ellos.
	 * @return devuelve el correspondiente elemento esclarecido en el nombre del método.
	 */
	
	public JButton getBotonAbrir() {
		return botonAbrir;
	}
	
	public JLabel getMostrarRuta() {
		return mostrarRuta;
	}
	
	public JList<String> getListarArchivos(){
		return listarArchivos;
	}
	
	public DefaultListModel<String> getModeloJList(){
		return modelo;
	}
	
	public JButton getBotonVolver() {
		return botonVolver;
	}	
	
	public JButton getBotonInformacion() {
		return botonInformacion;
	}
	
	public JButton getBotonNuevoFichero() {
		return botonNuevoFichero;
	}
	
	public JButton getBotonNuevaCarpeta() {
		return botonNuevaCarpeta;
	}
	
	public JButton getBotonBuscar() {
		return botonBuscar;
	}
	
	public JButton getBotonReemplazar() {
		return botonReemplazar;
	}
	
	public JButton getBotonGuardar() {
		return botonGuardar;
	}
	
	public JTextField getTextFieldBuscar() {
		return textField_Buscar;
	}
	
	public JTextField getTextFieldReemplazar() {
		return textField_Reemplazar;
	}
	
	public JLabel getJLabelOpcionesFichero() {
		return opcionesFichero;
	}
	
	public JComboBox<String> getDesplegableFichero(){
		return desplegableFichero;
	}
	
	public JLabel getJLabelOpcionesCarpeta() {
		return opcionesCarpeta;
	}
	
	public JComboBox<String> getDesplegableCarpeta(){
		return desplegableCarpeta;
	}
	
	public JEditorPane getEditorTexto() {
		return editorTexto;
	}
}
