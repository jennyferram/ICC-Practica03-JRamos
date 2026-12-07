import java.util.Scanner;

/**
 * Programa que simula una contestadora telefonica.
 * Puede guardar mensajes en ella, leerlos en el orden en que se reciben
 * y marcarlos como escuchados
 * @author Jennyfer Ramos Montes
 * @version 1.0
 */
public class Contestadora {

    /** Arreglo de mensajes de la contestadora. */
    private Mensaje[] mensajes;

    /**
     * Metodo constructor que crea una contestadora con capacidad para 10 mensajes.
     */
    public Contestadora() {
        this.mensajes = new Mensaje[10];
    }

    /**
     * Metodo constructor que recibe la capacidad de la contestadora.
     * @param capacidad numero de mensajes que puede guardar
     */
    public Contestadora(int capacidad) {
        this.mensajes = new Mensaje[capacidad];
    }

    /**
     * Agrega un mensaje en la primera casilla libre o ya escuchada.
     * Si no hay espacio imprime que "La Contestadora esta llena!".
     * @param mensaje el mensaje a agregar
     */
    public void agregarMensaje(Mensaje mensaje) {
        boolean agregado = false;
        for (int i = 0; i < this.mensajes.length; i++) {
            if (!agregado) {
                if (this.mensajes[i] == null || this.mensajes[i].fueEscuchado()) {
                    this.mensajes[i] = mensaje;
                    agregado = true;
                }
            }
        }
        if (!agregado) {
            System.out.println("La Contestadora esta llena!");
        }
    }

    /**
     * Muestra el mensaje mas reciente que no se haya escuchado.
     */
    public void escucharMensaje() {
        Mensaje reciente = null;
        for (int i = 0; i < this.mensajes.length; i++) {
            if (this.mensajes[i] != null && !this.mensajes[i].fueEscuchado()) {
                reciente = this.mensajes[i];
            }
        }
        if (reciente == null) {
            System.out.println("No hay mensajes sin escuchar");
        } else {
            System.out.println(reciente.escuchar());
        }
    }

    /**
     * Muestra todos los mensajes no nulos y no escuchados.
     * Al final indica cuantos se escucharon o si no hay mensajes.
     */
    public void escucharMensajes() {
        int contador = 0;
        for (int i = 0; i < this.mensajes.length; i++) {
            if (this.mensajes[i] != null && !this.mensajes[i].fueEscuchado()) {
                contador = contador + 1;
                System.out.println("Mensaje " + contador + ": "
                        + this.mensajes[i].escuchar());
            }
        }
        if (contador == 0) {
            System.out.println("No hay Mensajes");
        } else {
            System.out.println(contador + " mensaje(s) escuchados");
        }
    }

    /**
     * Metodo principal con el menu de la contestadora.
     * @param args argumentos de la linea de comandos
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Contestadora c = new Contestadora();
        int opcion = 0;

        do {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {
                System.out.print("Introduce Mensaje --> ");
                String texto = sc.nextLine();
                c.agregarMensaje(new Mensaje(texto));
            } else if (opcion == 2) {
                c.escucharMensaje();
            } else if (opcion == 3) {
                c.escucharMensajes();
            } else if (opcion == 4) {
                System.out.println("Adios");
            } else {
                System.out.println("Opcion invalida");
            }
        } while (opcion != 4);
    }
}