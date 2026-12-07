import java.util.Scanner;

  /**
   * Clase sobre la interacción con una contestadora simple.
   * @author Cassandra Guadalupe Segundo Faustino
   * @version 1.b version
   */
  
  public class Contestadora{

	// Arreglo que guarda los objetos mensaje.
	private Mensaje[] mensajes;

		  /**
		   * Constructor por omisión con contestadora de tamaño 10 mensajes
		   */

		  public Contestadora(){

			this.mensajes = new Mensaje[10];
		  }

		  /**
		   * Constructor que crea contestadora con capacidad indicada
		   * @param capacidad - Int con la capacidad indicada
		   */

		  public Contestadora(int capacidad){
			
			this.mensajes = new Mensaje[capacidad];
		  }


		  /**
		   * Método que recibe un Mensaje y lo agrega en la primer casilla
		   * @param nuevoMensaje - Objeto mensaje
		   * <p> Encargado de agregar mensajes a la contestadora
		   */
		  public void agregarMensaje(Mensaje nuevoMensaje){

			// Agrega a la primer casilla i que cumpla:
			// 1. El mensaje almacenado ya fue escuchado
			// 2. El mensaje almacenado en la casilla es nulo
			int i;
			for(i = 0; i < mensajes.length; i++){
				if(this.mensajes[i] == null || this.mensajes[i].fueEscuchado()){
					this.mensajes[i] = nuevoMensaje;
					return;
				}
			}
			// Si no hay espacio libre en la contestadora
			System.out.println("La Contestadora está llena!");
		  }

		  /**
		   * Método que mostrará en pantalla el mensaje más reciente que no haya sido escuchado
		   */
	  	   public void escucharMensaje(){

			   int i;
			   for(i = this.mensajes.length -1; i >= 0; i--){
				if(this.mensajes[i] != null && !this.mensajes[i].fueEscuchado()){
					System.out.println(this.mensajes[i].escuchar());
					return;
				}
			   }
           		   System.out.println("No hay mensajes");
		   }

		  /**
		   * Método que muestra en pantalla los mensajes, al terminar indicará el número de mensajes leídos.
		   */

		   public void escucharMensajes(){

		   	int i;
		   	int contador = 0;
		   	for(i = 0; i < this.mensajes.length; i++){

			   	if(this.mensajes[i] != null && !this.mensajes[i].fueEscuchado()){
				 	contador++;  
					System.out.println("Mensaje " + contador + ": " + this.mensajes[i].escuchar());

			   }
		
		        }
			//En caso de que esté vacía
		   	if(contador == 0){

				   System.out.println("No hay mensajes");
		   	}else {

				   System.out.println(contador + " mensaje(s) escuchados");
		   	}
		   }



 	/**
	 * Programa main que ejecuta una contestadora
	 * @author Cassandra Segundo
	 * @version 1a version
	 */

	public static void main(String[] args){

		Scanner usuario = new Scanner(System.in);
		Contestadora contestadora1 = new Contestadora();
		int opcion;
		// Sobre la interfaz que ve el usuario
		do{
			System.out.println("\nContestadora Nokia");
			System.out.println("1. Agregar mensaje");
			System.out.println("2. Abrir último mensaje");
			System.out.println("3. Abrir mensajes");
			System.out.println("4. Salir");
			System.out.print("Seleccione la opcion --> ");

			opcion = usuario.nextInt();
			usuario.nextLine();

			//Opciones a manejar
			switch (opcion) {
				case 1:
					System.out.print("Introduce Mensaje --> ");
					String texto = usuario.nextLine();
					Mensaje nuevo = new Mensaje(texto);
					contestadora1.agregarMensaje(nuevo);
					break;

				case 2:
					contestadora1.escucharMensaje();
					break;

				case 3:
					contestadora1.escucharMensajes();
					break;

				case 4:
					break;

				default:
					System.out.println("Opcion no válida.");
					break;

			}
		} while (opcion != 4);
		//Cierre de flujo

	}

  }
