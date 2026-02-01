package evaluacion;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 * Clase dedicada al control y flujo de datos. Posee toda la parte lógica de la interfaz junto con el manejo de datos de ficheros.
 */

public class Controlador {

	private Vista vista;
	private ActionListener actionListenerAbrir, actionListenerVolver, actionListenerInformacion, 
	actionListenerCrearArchivo, actionListenerCrearCarpeta, actionListenerOpcionFichero, actionListenerOpcionCarpeta,
	actionListenerBuscar, actionListenerReemplazar, actionListenerGuardar;
	ListSelectionListener listListenerSeleccionarArchivo;

	/**
	 * Constructor de la clase junto con la llamada de los métodos.
	 * @param vista es llamada para trabajar con la interfaz.
	 */
	
	public Controlador(Vista vista) {
		this.vista = vista;
		control();
	}

	public File archivoActualSeleccionado;
	public File carpetaActualSeleccionada;
	public File carpetaActual;
	public File carpetaPadre;
	public int opcionSeleccionadaFichero;
	public int opcionSeleccionadaCarpeta;
	
	/**
	 * Listeners y métodos necesarios para el funcionamiento del programa
	 */
	
	public void control() {

		/**
		 * Abre un explorador de archivos preconstruido para seleccionar la ruta con la que trabajar. Solo selecciona carpetas.
		 */
		
		actionListenerAbrir = new ActionListener() {
			public void actionPerformed(ActionEvent actionEvent) {
				JFileChooser seleccionarDirectorio = new JFileChooser();
				seleccionarDirectorio.setCurrentDirectory(new File("."));
				seleccionarDirectorio.setDialogTitle("Seleccione una carpeta a abrir.");
				seleccionarDirectorio.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
				seleccionarDirectorio.setAcceptAllFileFilterUsed(false);

				int resultado = seleccionarDirectorio.showOpenDialog(null);
				if (resultado == JFileChooser.APPROVE_OPTION) {
					File carpetaSeleccionada = new File(seleccionarDirectorio.getSelectedFile().getAbsolutePath());
					carpetaActual = carpetaSeleccionada;
					actualizarJList(carpetaSeleccionada);

				} else {
					JOptionPane.showMessageDialog(null, "Seleccione una carpeta por favor.");
				}
			};
		};
		vista.getBotonAbrir().addActionListener(actionListenerAbrir);

		/**
		 * Permite seleccionar un elemento de la lista que muestra los elementos de una carpeta. 
		 * Además desabilita la sección que permite editar los ficheros.  
		 */
		
		listListenerSeleccionarArchivo = new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent listSelectionEvent) {
				if (listSelectionEvent.getValueIsAdjusting()) {
					String archivoSeleccionado = vista.getListarArchivos().getSelectedValue();
					archivoActualSeleccionado = new File(carpetaActual + "\\" + archivoSeleccionado);
					carpetaActualSeleccionada = archivoActualSeleccionado;
					if(archivoActualSeleccionado.isFile()) {
						mostrarDesplegableFichero(true);
						mostrarDesplegableCarpeta(false);
						vista.getDesplegableCarpeta().setSelectedIndex(0);
						permitirSeccionEditarFichero(false);
					} else {
						mostrarDesplegableFichero(false);
						mostrarDesplegableCarpeta(true);
						vista.getDesplegableFichero().setSelectedIndex(0);
						permitirSeccionEditarFichero(false);
					}
					vista.getMostrarRuta().setText(archivoActualSeleccionado.getAbsolutePath());
					vista.getEditorTexto().setText("");
				}
			};
		};
		vista.getListarArchivos().addListSelectionListener(listListenerSeleccionarArchivo);

		/**
		 * Permite moverse a una carpeta superior.
		 */
		
		actionListenerVolver = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					if(carpetaActual!=null) {
						carpetaPadre = new File(carpetaActual.getParent());
						String carpetaP = carpetaActual.getParent();
						carpetaActual = carpetaPadre;
						if(carpetaP != null) {
							actualizarJList(carpetaPadre);
							archivoActualSeleccionado = null;
							vista.getEditorTexto().setText("");
						} else {
							JOptionPane.showMessageDialog(null, "Error, no se encuentra carpeta padre.", "ERROR", JOptionPane.ERROR_MESSAGE);
						}
					} else {
						JOptionPane.showMessageDialog(null, "Error, seleccione una carpeta.", "ERROR", JOptionPane.ERROR_MESSAGE);
					}

				}
		};
		vista.getBotonVolver().addActionListener(actionListenerVolver);

		/**
		 * Muestra datos relacionados al elemento seleccionado, ya sea fichero o carpeta.
		 */
		
		actionListenerInformacion = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(archivoActualSeleccionado != null) {
					File elementoActualSeleccionado = archivoActualSeleccionado;
					String nombre = "Nombre: " + elementoActualSeleccionado.getName();
					String tipo = (elementoActualSeleccionado.isDirectory()) ? "Tipo: carpeta" : "Tipo: fichero";
					String rutaAbsoluta = "Ruta absoluta: " + elementoActualSeleccionado.getAbsolutePath();
					String ultimaModificacion = "Última fecha de modificación: " + new Date(elementoActualSeleccionado.lastModified());
					String visibilidad = "Oculto: " + elementoActualSeleccionado.isHidden();
					if(elementoActualSeleccionado.isFile()) {
						String tamanyo = "Tamaño: " + elementoActualSeleccionado.length() + " bytes";
						JOptionPane.showMessageDialog(null, nombre + "\n" + tipo + "\n" + rutaAbsoluta
								+ "\n" + ultimaModificacion + "\n" + visibilidad + "\n" + tamanyo, "DATOS", JOptionPane.INFORMATION_MESSAGE);

					} else {
						
						String elementosContenidos = "Elementos de la carpeta: " + elementoActualSeleccionado.list().length; 
						String espacioLibre = "Espacio libre: " + elementoActualSeleccionado.getFreeSpace() + " bytes";
						JOptionPane.showMessageDialog(null, nombre + "\n" + tipo + "\n" + rutaAbsoluta + "\n" + ultimaModificacion 
								+ "\n" + visibilidad + "\n" + elementosContenidos + "\n" + espacioLibre, "DATOS", JOptionPane.INFORMATION_MESSAGE);					} 
				} else {
					JOptionPane.showMessageDialog(null, "Error, seleccione una carpeta o archivo.", "ERROR", JOptionPane.ERROR_MESSAGE);
				}

			}
		};
		
		vista.getBotonInformacion().addActionListener(actionListenerInformacion);
		
		/**
		 * Crea un archivo nuevo en la misma carpeta donde se hizo click sobre el boton.
		 */
		
		actionListenerCrearArchivo = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(carpetaActual != null) {
					String nombreNuevoFichero = JOptionPane.showInputDialog("Introduce el nombre del fichero a crear");
					String rutaNueva = carpetaActual + "\\" + nombreNuevoFichero;
					File nf = new File(rutaNueva);
					if(!nf.exists()) {
						try {
							nf.createNewFile();
							FileWriter fw = new FileWriter(nf);
							BufferedWriter bw = new BufferedWriter(fw);
							bw.write(" ");
							bw.newLine();								
							bw.flush();
							fw.close();
							bw.close();
							actualizarJList(carpetaActual);
						} catch (IOException exception) {
							exception.printStackTrace();
						}
					} else {
						JOptionPane.showMessageDialog(null, "Un fichero con ese nombre ya existe. Pruebe otro nombre distinto." , "ERROR", JOptionPane.ERROR_MESSAGE); 
					}
				} else {
					JOptionPane.showMessageDialog(null, "Error, seleccione una carpeta.", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		};
		vista.getBotonNuevoFichero().addActionListener(actionListenerCrearArchivo);
		
		/**
		 * Crea una carpeta nueva en la misma carpeta donde se hizo click sobre el boton.
		 */
		
		actionListenerCrearCarpeta = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(carpetaActual != null) {
					String nombreNuevaCarpeta = JOptionPane.showInputDialog("Introduce el nombre de la carpeta a crear");
					File nd = new File(carpetaActual + "\\" + nombreNuevaCarpeta);
					if(!nd.exists()) {
						nd.mkdir();
						actualizarJList(carpetaActual);
						JOptionPane.showMessageDialog(null, "La carpeta " + nombreNuevaCarpeta  + " se ha creado con éxito." , "INFO", JOptionPane.INFORMATION_MESSAGE); 
					} else {
						JOptionPane.showMessageDialog(null, "Una carpeta con ese nombre ya existe. Pruebe otro nombre distinto." , "ERROR", JOptionPane.ERROR_MESSAGE); 
					}
				} else {
					JOptionPane.showMessageDialog(null, "Error, seleccione una carpeta.", "ERROR", JOptionPane.ERROR_MESSAGE);
				}
			}
		};
		vista.getBotonNuevaCarpeta().addActionListener(actionListenerCrearCarpeta);
		
		/**
		 * Se encarga de la lógica y el control de datos los archivos mediante un switch case.
		 * Permite mostrar el contenido (case 1), renombrar el archivo mediante confirmación de usuario (case 2),
		 * crear una copia del archivo y nombrarlo mediante filtros (case 3), borrar el archivo mediante confirmación
		 * de usuario (case 4), y habilitar la edición del contenido mediante la activación de la sección de edición (case 5).
		 */
		
		actionListenerOpcionFichero = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(vista.getDesplegableFichero().isVisible()) {
					opcionSeleccionadaFichero = vista.getDesplegableFichero().getSelectedIndex();
					if(opcionSeleccionadaFichero > 0 ||  opcionSeleccionadaFichero < 6) {
						
						switch (opcionSeleccionadaFichero) {
						case 1:
							mostrarFichero(archivoActualSeleccionado.getAbsolutePath());
							actualizarJList(carpetaActual);
							vista.getDesplegableFichero().setSelectedIndex(-1);
							vista.getMostrarRuta().setText(archivoActualSeleccionado.getAbsolutePath());
							break;
							
						case 2:
							String nuevoNombreFichero = JOptionPane.showInputDialog("Introduce el nuevo nombre del fichero.");
							if(nuevoNombreFichero != null) {								
								File ficheroRenombrado = new File(carpetaActual + "\\" + nuevoNombreFichero);
								String confirmacionRenombrar = JOptionPane.showInputDialog("Confirme la operación introduciendo la palabra 'sudo'"); 
								if(confirmacionRenombrar != null && confirmacionRenombrar.equals("sudo")) {
									carpetaActualSeleccionada.renameTo(ficheroRenombrado);
									actualizarJList(carpetaActual);
									vista.getDesplegableFichero().setSelectedIndex(-1);
									archivoActualSeleccionado = null;
								} else {
									JOptionPane.showMessageDialog(null, "No se renombró el fichero.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
								}
							} else {
								JOptionPane.showMessageDialog(null, "No se renombró el fichero.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
							}
							
							break;
							
						case 3:
							String nombreFicheroCompleto = archivoActualSeleccionado.getName();
							int punto = nombreFicheroCompleto.indexOf(".");
							String nombreFichero = nombreFicheroCompleto.substring(0, punto);
							String ficheroExtension = nombreFicheroCompleto.substring(punto);
							String ficheroCopia = nombreFichero + "_copia" + ficheroExtension;
							File ficheroOriginal = archivoActualSeleccionado.getAbsoluteFile();
							File ficheroOriginalCopia = new File(carpetaActual + "\\" + ficheroCopia);
							
							int i = 2;			
							if (ficheroOriginalCopia.exists()) {
								do {
								ficheroCopia = nombreFichero + "_copia(" + i + ")" + ficheroExtension;
								ficheroOriginalCopia = new File(carpetaActual + "\\" + ficheroCopia);
								i+=1;
								} while (ficheroOriginalCopia.exists());
							}
							
							copiarContenido(ficheroOriginal, ficheroOriginalCopia);
							
							actualizarJList(carpetaActual);
							vista.getDesplegableFichero().setSelectedIndex(-1);
							archivoActualSeleccionado = null;						
							break;
							
						case 4:
							String confirmacionEliminarArchivo = JOptionPane.showInputDialog("Confirme la operación introduciendo la palabra 'sudo'"); 
							if(confirmacionEliminarArchivo != null && confirmacionEliminarArchivo.equals("sudo")) {
								archivoActualSeleccionado.delete();
								actualizarJList(carpetaActual);
								vista.getDesplegableFichero().setSelectedIndex(-1);
								archivoActualSeleccionado = null;

							} else {
								JOptionPane.showMessageDialog(null, "No se eliminó el fichero.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
							}	
							
							break;
							
						case 5:	
							permitirSeccionEditarFichero(true);
							mostrarFichero(archivoActualSeleccionado.getAbsolutePath());
							actualizarJList(carpetaActual);
							vista.getDesplegableFichero().setSelectedIndex(-1);
							vista.getEditorTexto().setEditable(true);
							vista.getMostrarRuta().setText(archivoActualSeleccionado.getAbsolutePath());

							break;
						default:
							break;
						}
					} else {
						JOptionPane.showMessageDialog(null, "Seleccione una opción disponible.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE);
					}
					
				}
			}
		};
		vista.getDesplegableFichero().addActionListener(actionListenerOpcionFichero);
		
		/**
		 * Se encarga de las opciones dadas para la manipulación de carpetas mediante un switch case.
		 * Permite explorar las carpetas (case 1), renombrarlas mediante confirmación del usuario (case 2)
		 * y eliminarlas completamente mediante confirmación del usuario (case 3)
		 */
		
		actionListenerOpcionCarpeta = new ActionListener() {			
			public void actionPerformed(ActionEvent e) {
				if(vista.getDesplegableCarpeta().isVisible()) {
					opcionSeleccionadaCarpeta = vista.getDesplegableCarpeta().getSelectedIndex();
					if(opcionSeleccionadaCarpeta > 0 ||  opcionSeleccionadaFichero < 4) {
						
						switch (opcionSeleccionadaCarpeta) {
						case 1:
							carpetaActual = carpetaActualSeleccionada;
							actualizarJList(carpetaActual);
							vista.getDesplegableCarpeta().setSelectedIndex(-1);
							archivoActualSeleccionado = null;
							
							break;
						case 2:
							String nuevoNombreCarpeta = JOptionPane.showInputDialog("Introduce el nuevo nombre de la carpeta.");
							if(nuevoNombreCarpeta != null) {								
								File ficheroRenombrado = new File(carpetaActual + "\\" + nuevoNombreCarpeta);
								String confirmacionRenombrar = JOptionPane.showInputDialog("Confirme la operación introduciendo la palabra 'sudo'"); 
								if(confirmacionRenombrar != null && confirmacionRenombrar.equals("sudo")) {
									carpetaActualSeleccionada.renameTo(ficheroRenombrado);
									actualizarJList(carpetaActual);
									vista.getDesplegableCarpeta().setSelectedIndex(-1);
									archivoActualSeleccionado = null;
								} else {
									JOptionPane.showMessageDialog(null, "No se renombró la carpeta.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
								}
							} else {
								JOptionPane.showMessageDialog(null, "No se renombró la carpeta.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
							}						
							
							break;
						case 3:
							 String confirmacionEliminarCarpeta = JOptionPane.showInputDialog("Confirme la operación introduciendo la palabra 'sudo'"); 
								if(confirmacionEliminarCarpeta != null && confirmacionEliminarCarpeta.equals("sudo")) {
									carpetaActualSeleccionada.delete();
									actualizarJList(carpetaActual);
									vista.getDesplegableCarpeta().setSelectedIndex(-1);
									archivoActualSeleccionado = null;
									
									if(carpetaActualSeleccionada.exists()) {
										String confirmacionNuevaEliminar = JOptionPane.showInputDialog("La carpeta contiene elementos. Si desea eliminarla introduzca 'sudo' nuevamente"); 
										if(confirmacionNuevaEliminar != null && confirmacionNuevaEliminar.equals("sudo")) {
											eliminacionRecursiva(carpetaActualSeleccionada);
											
										} else {
											JOptionPane.showMessageDialog(null, "No se eliminó la carpeta.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
										}							
									}
								} else {
									JOptionPane.showMessageDialog(null, "No se eliminó la carpeta.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
								}									
								actualizarJList(carpetaActual);
								vista.getDesplegableCarpeta().setSelectedIndex(-1);
								archivoActualSeleccionado = null;							
							
							break;
						default:
							break;
							}
						
						
					} else {
						JOptionPane.showMessageDialog(null, "Seleccione una opción disponible.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
					}
				} 
			}
		};
		vista.getDesplegableCarpeta().addActionListener(actionListenerOpcionCarpeta);
		
		/**
		 * Botón visible sólo cuando se elige la opción 'Editar' cuando se selecciona un fichero. 
		 * Permite buscar un string y lo encapsula entre etiquetas <b>, resaltándolo en el texto mostrado. 
		 */
		
		actionListenerBuscar = new ActionListener() {
			public void actionPerformed(ActionEvent actionEvent) {
				if (archivoActualSeleccionado != null) {
					ArrayList<String> arrayLineasFichero = contenidoFichero(archivoActualSeleccionado.getAbsolutePath());
					String buscarTexto = vista.getTextFieldBuscar().getText();
					if(!buscarTexto.equals("")) {
						String contenido = "";
						String lineaCambiada;
						for (String linea : arrayLineasFichero) {
							lineaCambiada = linea.replaceAll(buscarTexto, "<b>" + buscarTexto + "</b>");
							contenido = contenido + lineaCambiada + "\n";
						} 
						vista.getEditorTexto().setText(contenido);
						
					} else {
						JOptionPane.showMessageDialog(null, "Introduzca texto a buscar.", "INFO", JOptionPane.INFORMATION_MESSAGE);
					}
				}

			};
		};
		vista.getBotonBuscar().addActionListener(actionListenerBuscar);
		
		/**
		 * Botón visible sólo cuando se elige la opción 'Editar' cuando se selecciona un fichero. 
		 * Permite sobreescribir un string por otro texto introducido por el usuario.
		 * Requiere que el campo utilizado para buscar un string no esté vacio. 
		 */
		
		actionListenerReemplazar = new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(archivoActualSeleccionado != null) {
					ArrayList<String> arrayLineasFichero = contenidoFichero(archivoActualSeleccionado.getAbsolutePath());
					String buscarTexto = vista.getTextFieldBuscar().getText();
					String reemplazarTexto = vista.getTextFieldReemplazar().getText();
					if(!buscarTexto.equals("")) {
						String contenido = "";
						String lineaCambiada;
						for (String linea : arrayLineasFichero) {
							lineaCambiada = linea.replaceAll(buscarTexto, reemplazarTexto);
							contenido = contenido + lineaCambiada + "\n";
							} 
						vista.getEditorTexto().setText(contenido);
					} else {
						JOptionPane.showMessageDialog(null, "Introduzca texto a buscar primero.", "INFO", JOptionPane.INFORMATION_MESSAGE);
					}
					
				}
			}
		};
		vista.getBotonReemplazar().addActionListener(actionListenerReemplazar);
		
		/**
		 * Botón visible sólo cuando se elige la opción 'Editar' cuando se selecciona un fichero. 
		 * Permite guardar el texto editado. Se puede crear un nuevo archivo o reemplazar el contenido del mismo.
		 */
		
		actionListenerGuardar = new ActionListener() {
			public void actionPerformed(ActionEvent actionEvent) {
				String decisionFichero = JOptionPane.showInputDialog("Para sobreescribir el conenido escriba 'sudo'. \n "
						+ "Si desea crear un fichero nuevo introduzca 'nuevo'."); 
					if(decisionFichero != null && decisionFichero.equals("sudo")) {
						try {
							File archivoSobreescrito = new File(archivoActualSeleccionado.getAbsolutePath());
							generarGuardadoArchivo(archivoSobreescrito);

						} catch (Exception excepcion) {
							excepcion.printStackTrace();
						}
						
					} else if (decisionFichero != null && decisionFichero.equals("nuevo")){
						String nuevoNombreFichero = JOptionPane.showInputDialog("Introduce un nuevo nombre de fichero."); 
						if(nuevoNombreFichero != null) {
							try {
								File archivoSobreescritoNuevo = new File(carpetaActual + "\\" + nuevoNombreFichero);
								generarGuardadoArchivo(archivoSobreescritoNuevo);

							} catch (Exception excepcion) {
								excepcion.printStackTrace();
							}
		
						} else {
							JOptionPane.showMessageDialog(null, "Error, se canceló la operación.", "ERROR", JOptionPane.ERROR_MESSAGE);
						}
						
					} else {
						JOptionPane.showMessageDialog(null, "Error, se canceló la operación.", "ERROR", JOptionPane.ERROR_MESSAGE);
					}
					vista.getEditorTexto().setText("");
			};
		};
		vista.getBotonGuardar().addActionListener(actionListenerGuardar);

	}
	
	
	/**
	 * Permite actualizar una ruta para ver el contenido real 
	 * @param ruta la cual se desea actualizar
	 */
	
	public void actualizarJList(File carpeta) {
		vista.getModeloJList().removeAllElements();
		vista.getMostrarRuta().setText(carpeta.getAbsolutePath());
		String[] listaArchivo = carpeta.list();
		
		if(listaArchivo != null && listaArchivo.length != 0) {
			 for (int i = 0; i < listaArchivo.length; i++) {
				 
					File filtro = new File(carpeta + "\\" + listaArchivo[i]);
					if (filtro.isFile()) {
						vista.getModeloJList().addElement(listaArchivo[i]);
					} else {
						vista.getModeloJList().addElement("\\" + listaArchivo[i]);
					}
				}
		 } else {
				JOptionPane.showMessageDialog(null, "La carpeta no tiene elementos a mostrar.", "ATENCIÓN", JOptionPane.WARNING_MESSAGE); 
		 }
		
	}
	
	/**
	 * Eliminación recursiva para poder borrar carpetas que contengan elementos
	 * @param ruta la cual se desea borrar
	 */
	
	public void eliminacionRecursiva(File file) {
		if(file.isDirectory()) {
			if(file.list().length == 0) {
				file.delete();
			} else {
				File files[] = file.listFiles();
				
				for (File borrarFile : files) {
					eliminacionRecursiva(borrarFile);
				}
				
				if(file.list().length == 0) {
					file.delete();
				}
			}
		} else {
			file.delete();
		}
	}
	
	/**
	 * Permite obtener el contenido de un fichero para trabajar con él.
	 * @param fichero del cual se desea obtener el contenido.
	 * @return devuelve el contenido del fichero en forma de ArrayList.
	 */
	
	public ArrayList<String> contenidoFichero(String fichero) {
		ArrayList<String> contenidoFichero = new ArrayList<String>();
		File f = new File(fichero);

		try {
			FileReader fr = new FileReader(f);
			BufferedReader br = new BufferedReader(fr);
			String linea = br.readLine();
			while(linea!=null) {
				contenidoFichero.add(linea);
				linea = br.readLine();				
			}
			
			fr.close();
			br.close();
			
			} catch (Exception e) {
			JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
		}
		return contenidoFichero;
	} 
	
	/**
	 * Hace uso del método contenidoFichero para poder mostrar el contenido del fichero en la interfaz gráfica.
	 * @param fichero requerido para llamar al método que nos devuelve un ArrayList con el contenido.
	 */
	
	public void mostrarFichero(String fichero) {
		ArrayList<String> arrayLineas = contenidoFichero(fichero);
		String contenido = "";
		for (String linea : arrayLineas) {
			contenido = contenido + linea + "\n";
			} 
		vista.getEditorTexto().setText(contenido);
	}
	
	/**
	 * Permite copiar el contenido de un fichero y escribirlo en otro distinto.
	 * @param fichero1 es del cual queremos copiar el contenido.
	 * @param fichero2 es en el cual queremos escribir el contenido del fichero1.
	 */
	
	public void copiarContenido(File fichero1, File fichero2) {
		try {
			fichero2.createNewFile();
			FileReader fr = new FileReader(fichero1);
			BufferedReader br = new BufferedReader(fr);
			
			FileWriter fw = new FileWriter(fichero2);
			BufferedWriter bw = new BufferedWriter(fw);
			String linea = "";
			while ((linea=br.readLine())!=null) {
				bw.write(linea);
				bw.newLine();
				bw.flush();
			}
			
			br.close();
			bw.close();
			
		} catch (IOException exception) {
			exception.printStackTrace();
		}
	}
	
	/**
	 * Habilita la sección encargada de editar y poder guardar los cambios de los archivos.
	 * @param parametro que indica si queremos habilitar o deshabilitar la sección.
	 */
	
	public void permitirSeccionEditarFichero(boolean parametro) {
		vista.getTextFieldBuscar().setVisible(parametro);
		vista.getBotonBuscar().setVisible(parametro);
		vista.getTextFieldReemplazar().setVisible(parametro);
		vista.getBotonReemplazar().setVisible(parametro);
		vista.getBotonGuardar().setVisible(parametro);

	}
	
	/**
	 * Permite obtener el contenido de la interfaz durante el editado del archivo y generar un nuevo archivo con el mismo.
	 * @param archivo
	 */
	
	public void generarGuardadoArchivo(File archivo) {
		String contenido = vista.getEditorTexto().getText();
		try {
			FileWriter fw = new FileWriter(archivo);
			BufferedWriter bw = new BufferedWriter(fw);							
			bw.write(contenido);
			bw.newLine();								
			bw.flush();
			fw.close();
			bw.close();
			
			archivo.createNewFile();
			actualizarJList(carpetaActual);
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		
	}
	
	/**
	 * Permite habilitar el desplegable de fichero
	 * @param estado en el que se quiere establecer
	 */
	
	public void mostrarDesplegableFichero(boolean estado) {
		vista.getJLabelOpcionesFichero().setVisible(estado);
		vista.getDesplegableFichero().setVisible(estado);
	}
	
	/**
	 * Permite habilitar el desplegable de carpeta
	 * @param estado en el que se quiere establecer
	 */
	
	public void mostrarDesplegableCarpeta(boolean estado) {
		vista.getJLabelOpcionesCarpeta().setVisible(estado);
		vista.getDesplegableCarpeta().setVisible(estado);
	}

}
