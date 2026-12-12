
import java.util.Scanner;

public class SistemaGestionBiblioteca {

    // ==========================================
    // 1. VARIABLES Y ARREGLOS
    // ==========================================

    static Scanner entrada = new Scanner(System.in);

    static int[] codigos = new int[100];
    static String[] titulos = new String[100];
    static String[] autores = new String[100];
    static String[] editoriales = new String[100];
    static int[] anios = new int[100];
    static String[] categorias = new String[100];

    static int cantidadLibros = 0;
    static int opcion = 0;
    static int posicion = -1;
    static int codigoBuscar = 0;
    static String confirmacion;

    // ==========================================
    // 2. PROGRAMA PRINCIPAL
    // ==========================================

    public static void main(String[] args) {

        // Ciclo principal del menú
        while (opcion != 6) {

            mostrarMenu();

            opcion = leerEntero("Seleccione una opcion: ");

            // Evaluar la opción seleccionada
            switch (opcion) {

                case 1:
                    registrarLibro();
                    break;

                case 2:
                    consultarLibro();
                    break;

                case 3:
                    modificarLibro();
                    break;

                case 4:
                    eliminarLibro();
                    break;

                case 5:
                    listarLibros();
                    break;

                case 6:
                    System.out.println("\nGracias por utilizar el sistema.");
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intente nuevamente.");
            }
        }

        entrada.close();
    }

    // ==========================================
    // 3. MOSTRAR MENU
    // ==========================================

    public static void mostrarMenu() {

        System.out.println("\n==================================");
        System.out.println("    SISTEMA DE GESTION DE BIBLIOTECA");
        System.out.println("==================================");
        System.out.println("1. Registrar libro");
        System.out.println("2. Consultar libro");
        System.out.println("3. Modificar libro");
        System.out.println("4. Eliminar libro");
        System.out.println("5. Listar libros");
        System.out.println("6. Salir");
        System.out.println("==================================");
    }

    // ==========================================
    // 4. LEER Y VALIDAR NUMEROS ENTEROS
    // ==========================================

    public static int leerEntero(String mensaje) {

        int numero;

        while (true) {

            System.out.print(mensaje);
            String dato = entrada.nextLine();

            try {
                numero = Integer.parseInt(dato.trim());
                return numero;

            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero entero.");
            }
        }
    }

    // ==========================================
    // 5. LEER TEXTOS OBLIGATORIOS
    // ==========================================

    public static String leerTexto(String mensaje) {

        String texto;

        do {
            System.out.print(mensaje);
            texto = entrada.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Este campo no puede estar vacio.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    // ==========================================
    // 6. BUSCAR LIBRO
    // ==========================================

    public static void buscarLibro() {

        posicion = -1;

        for (int i = 0; i < cantidadLibros; i++) {

            if (codigos[i] == codigoBuscar) {
                posicion = i;
                break;
            }
        }
    }

    // ==========================================
    // 7. REGISTRAR LIBRO
    // ==========================================

    public static void registrarLibro() {

        System.out.println("\n--- REGISTRAR LIBRO ---");

        // Verificar capacidad
        if (cantidadLibros == 100) {

            System.out.println("La biblioteca esta llena.");
            return;
        }

        // Solicitar codigo
        codigoBuscar = leerEntero("Ingrese el codigo del libro: ");

        if (codigoBuscar <= 0) {
            System.out.println("El codigo debe ser positivo.");
            return;
        }

        // Verificar codigo duplicado
        buscarLibro();

        if (posicion != -1) {

            System.out.println("Error: el codigo ya esta registrado.");
            return;
        }

        // Solicitar informacion
        String tituloNuevo = leerTexto("Ingrese el titulo: ");
        String autorNuevo = leerTexto("Ingrese el autor: ");
        String editorialNueva = leerTexto("Ingrese la editorial: ");

        int anioNuevo;

        do {
            anioNuevo = leerEntero("Ingrese el anio de publicacion: ");

            if (anioNuevo <= 0) {
                System.out.println("El anio debe ser positivo.");
            }

        } while (anioNuevo <= 0);

        String categoriaNueva = leerTexto("Ingrese la categoria: ");

        // Guardar informacion en los arreglos
        codigos[cantidadLibros] = codigoBuscar;
        titulos[cantidadLibros] = tituloNuevo;
        autores[cantidadLibros] = autorNuevo;
        editoriales[cantidadLibros] = editorialNueva;
        anios[cantidadLibros] = anioNuevo;
        categorias[cantidadLibros] = categoriaNueva;

        // Incrementar contador
        cantidadLibros++;

        System.out.println("\nLibro registrado correctamente.");
    }

    // ==========================================
    // 8. CONSULTAR LIBRO
    // ==========================================

    public static void consultarLibro() {

        System.out.println("\n--- CONSULTAR LIBRO ---");

        codigoBuscar = leerEntero("Ingrese el codigo que desea buscar: ");

        buscarLibro();

        if (posicion != -1) {

            System.out.println("\nLibro encontrado:");

            mostrarInformacion(posicion);

        } else {

            System.out.println("No se encontro un libro con ese codigo.");
        }
    }

    // ==========================================
    // 9. MODIFICAR LIBRO
    // ==========================================

    public static void modificarLibro() {

        System.out.println("\n--- MODIFICAR LIBRO ---");

        codigoBuscar = leerEntero("Ingrese el codigo del libro: ");

        buscarLibro();

        if (posicion != -1) {

            System.out.println("\nInformacion actual:");

            mostrarInformacion(posicion);

            System.out.println("\nIngrese los nuevos datos:");

            // El codigo permanece sin cambios
            titulos[posicion] = leerTexto("Nuevo titulo: ");

            autores[posicion] = leerTexto("Nuevo autor: ");

            editoriales[posicion] = leerTexto("Nueva editorial: ");

            int anioNuevo;

            do {
                anioNuevo = leerEntero("Nuevo anio de publicacion: ");

                if (anioNuevo <= 0) {
                    System.out.println("El anio debe ser positivo.");
                }

            } while (anioNuevo <= 0);

            anios[posicion] = anioNuevo;

            categorias[posicion] = leerTexto("Nueva categoria: ");

            System.out.println("\nLibro modificado correctamente.");

        } else {

            System.out.println("No existe un libro con ese codigo.");
        }
    }

    // ==========================================
    // 10. ELIMINAR LIBRO
    // ==========================================

    public static void eliminarLibro() {

        System.out.println("\n--- ELIMINAR LIBRO ---");

        codigoBuscar = leerEntero("Ingrese el codigo del libro: ");

        buscarLibro();

        if (posicion != -1) {

            System.out.println("\nLibro encontrado:");

            mostrarInformacion(posicion);

            System.out.print("\nDesea eliminar este libro? (S/N): ");
            confirmacion = entrada.nextLine().trim();

            if (confirmacion.equalsIgnoreCase("S")) {

                // Desplazar todos los arreglos
                for (int i = posicion; i < cantidadLibros - 1; i++) {

                    codigos[i] = codigos[i + 1];
                    titulos[i] = titulos[i + 1];
                    autores[i] = autores[i + 1];
                    editoriales[i] = editoriales[i + 1];
                    anios[i] = anios[i + 1];
                    categorias[i] = categorias[i + 1];
                }

                // Disminuir contador
                cantidadLibros--;

                System.out.println("\nLibro eliminado correctamente.");

            } else {

                System.out.println("Eliminacion cancelada.");
            }

        } else {

            System.out.println("No existe un libro con ese codigo.");
        }
    }

    // ==========================================
    // 11. LISTAR LIBROS
    // ==========================================

    public static void listarLibros() {

        System.out.println("\n--- LISTADO GENERAL DE LIBROS ---");

        if (cantidadLibros == 0) {

            System.out.println("No hay libros registrados.");

        } else {

            for (int i = 0; i < cantidadLibros; i++) {

                System.out.println("\nLibro numero " + (i + 1));

                mostrarInformacion(i);
            }

            System.out.println("\nTotal de libros registrados: " + cantidadLibros);
        }
    }

    // ==========================================
    // 12. MOSTRAR INFORMACION DE UN LIBRO
    // ==========================================

    public static void mostrarInformacion(int posicion) {

        System.out.println("----------------------------------");
        System.out.println("Codigo: " + codigos[posicion]);
        System.out.println("Titulo: " + titulos[posicion]);
        System.out.println("Autor: " + autores[posicion]);
        System.out.println("Editorial: " + editoriales[posicion]);
        System.out.println("Anio: " + anios[posicion]);
        System.out.println("Categoria: " + categorias[posicion]);
        System.out.println("----------------------------------");
    }
}
