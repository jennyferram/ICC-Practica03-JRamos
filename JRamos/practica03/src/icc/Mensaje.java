/**
 * Clase que representa un mensaje de la contestadora.
 * Guarda el contenido del mensaje y si ya fue escuchado o no.
 *
 * @author Jennyfer Ramos Montes
 * @version 1.0
 */
public class Mensaje {

    /** Atributos de la clase */

    private String contenido;
    private boolean escuchado;

    /**
     * Método constructor que recibe el contenido del mensaje.
     * @param contenido el texto del mensaje
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Este método crea un mensaje vacío y no escuchado.
     */
    public Mensaje() {
        this.contenido = "";
        this.escuchado = false;
    }

    /**
     * Este método devuelve el contenido del mensaje.
     * @return el contenido
     */
    public String getContenido() {
        return this.contenido;
    }

    /**
     * Cambia el contenido del mensaje.
     * @param contenido el nuevo contenido
     */
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Devuelve si el mensaje ya fue escuchado.
     * @return true si ya se escuchó o false en otro caso
     */
    public boolean getEscuchado() {
        return this.escuchado;
    }

    /**
     * Cambia el estado de escuchado.
     * @param escuchado el nuevo estado
     */
    public void setEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Devuelve el contenido del mensaje y lo marca como escuchado.
     * @return el contenido del mensaje
     */
    public String escuchar() {
        this.escuchado = true;
        return this.contenido;
    }

    /**
     * Verifica si el mensaje ya fue escuchado.
     * @return true si ya se escuchó o false en otro caso
     */
    public boolean fueEscuchado() {
        return this.escuchado;
    }
}
