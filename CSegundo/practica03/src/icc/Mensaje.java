  /**
   * Clase con los métodos a operar sobre mensajes 
   * @author Cassandra Guadalupe Segundo Faustino
   * @version 1a version 
   */

  public class Mensaje{

	//String que contiene una cadena con el mensaje  
	private String contenido = new String();

	//Booleano que indica si el mensaje fue escuchado o no
	private boolean escuchado;


		// Métodos setter
		/**
		* Método setter sobre el contenido del mensaje
	 	* @param mens String del mensaje recibido
	 	*/

		public void setContenido(String mens){

			this.contenido = mens;
		}

		/**
		 * Método setter sobre el estado de escuchado
		 * @param estado booleano que establece el valor de escuchado
		 */

		public void setBoolean(boolean estado){

			escuchado = estado;
		}

		//Métodos getter
		/**
		 * Método getter que devuelve la cadena de mensaje
		 * @return contenido String sobre el mensaje recibido
		 * */

		public String getContenido(){

			return contenido;
		}

		/**
		 * Método getter sobre el estado de escuchado
		 * @return escuchado booleano que indica el valor de escuchado
		 */

		public boolean getBoolean(){

			return escuchado;
		}

		/**
		 * Constructor por omisión que crea un mensaje vacio de estado false
		 */

		public Mensaje() {

			this.contenido = "";
			this.escuchado = false;
		}

		/**
		* Método constructor que recibe un mensaje y deja un atributo escuchado
	 	* @param contenido Mensaje recibido
	 	* <p> Asigna atributos de mensaje y escuchado
	 	*/
	 
		public Mensaje(String contenido){

			this.contenido = contenido;
			this.escuchado = false; 
		}

		/**
		 * Método que devuelve la cadena de mensaje y cambia escuchado a true
		 * @return contenido String del mensaje recibido
		 */

		public String escuchar(){

			this.escuchado = true;
			return contenido;
		}

		/**
		 * Método que devuelve la validación de escuchado
		 * @return boolean Devuelve la validación del estado actual
		 */

		public boolean fueEscuchado(){

			return this.escuchado;
		}

  }


