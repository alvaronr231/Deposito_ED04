package cuentas;

/**
 * Clase principal que ejecuta la lógica de operaciones bancarias.
 * 
 * @author Álvaro
 * @version 1.0
 */
public class Main {

     /**
     * Punto de entrada de la aplicación.
     * 
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        CCuenta cuenta1;
        double saldoActual;
         // Se llama al método con un valor de ejemplo para el parámetro cantidad
        operativa_cuenta(2300.0F);
    }

      /**
     * Agrupa las operaciones de ingreso y retiro sobre una cuenta específica.
     * 
     * @param cantidad Valor que se utilizará para operar con la cuenta.
     */
    private static void operativa_cuenta(float cantidad) {
        CCuenta cuenta1; // Variable renombrada
        double saldoActual;
        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es"+ saldoActual );
        try {
            // Se utiliza el parámetro cantidad solicitado en la refactorización
            cuenta1.retirar(cantidad);
        } catch (Exception e) {
            System.out.print("Fallo al retirar");
        }
        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(695);
        } catch (Exception e) {
            System.out.print("Fallo al ingresar");
        }
    }
}
