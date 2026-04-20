/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

   import java.util.Scanner;

public class JavaLook {
    static EmailAccount[] cuentas = new EmailAccount[100];
    static EmailAccount cuentaActiva = null;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n===== MENU INICIAL =====");
            System.out.println("1. Login");
            System.out.println("2. Crear cuenta");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    login();
                    break;
                case 2:
                    crearCuenta();
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }

    

    static void login() {
        System.out.print("Direccion de correo: ");
        String dir = sc.nextLine();
        System.out.print("Contrasena: ");
        String pass = sc.nextLine();

        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i] != null
                    && cuentas[i].getDireccion().equals(dir)
                    && cuentas[i].getContrasena().equals(pass)) {
                cuentaActiva = cuentas[i];
                System.out.println("Bienvenido, " + cuentaActiva.getNombre());
                menuPrincipal();
                return;
            }
        }
        System.out.println("Credenciales incorrectas.");
    }

    static void crearCuenta() {
        int espacio = -1;
        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i] == null) {
                espacio = i;
                break;
            }
        }
        if (espacio == -1) {
            System.out.println("No hay espacio para nuevas cuentas.");
            return;
        }

        System.out.print("Direccion de correo: ");
        String dir = sc.nextLine();

        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i] != null && cuentas[i].getDireccion().equals(dir)) {
                System.out.println("Esa direccion ya existe.");
                return;
            }
        }

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();
        System.out.print("Contrasena: ");
        String pass = sc.nextLine();

        cuentas[espacio] = new EmailAccount(dir, pass, nombre);
        cuentaActiva = cuentas[espacio];
        System.out.println("Cuenta creada. Bienvenido, " + nombre);
        menuPrincipal();
    }


    static void menuPrincipal() {
        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL (" + cuentaActiva.getDireccion() + ") =====");
            System.out.println("1. Ver inbox");
            System.out.println("2. Mandar correo");
            System.out.println("3. Leer un correo");
            System.out.println("4. Limpiar inbox");
            System.out.println("5. Cerrar sesion");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    cuentaActiva.mostrarInbox();
                    break;
                case 2:
                    mandarCorreo();
                    break;
                case 3:
                    leerCorreo();
                    break;
                case 4:
                    cuentaActiva.eliminarLeidos();
                    break;
                case 5:
                    System.out.println("Sesion cerrada.");
                    cuentaActiva = null;
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);
    }

    static void mandarCorreo() {
        System.out.print("Destinatario: ");
        String dest = sc.nextLine();
        System.out.print("Asunto: ");
        String asunto = sc.nextLine();
        System.out.print("Contenido: ");
        String contenido = sc.nextLine();

        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i] != null && cuentas[i].getDireccion().equals(dest)) {
                Email nuevo = new Email(cuentaActiva.getDireccion(), asunto, contenido);
                if (cuentas[i].recibirCorreo(nuevo)) {
                    System.out.println("Correo enviado correctamente.");
                } else {
                    System.out.println("El inbox del destinatario esta lleno.");
                }
                return;
            }
        }
        System.out.println("El destinatario no existe.");
        System.out.println("Envío no exitoso.");

        
    }

    static void leerCorreo() {
        System.out.print("Posicion del correo: ");
        int pos = Integer.parseInt(sc.nextLine());
        cuentaActiva.leerCorreo(pos);
    }
}