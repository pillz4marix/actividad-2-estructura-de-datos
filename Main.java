import java.util.Scanner;

public class Main {
    private static Stack historial = new Stack();
    private static Queue tareas = new Queue();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            System.out.println();

            switch (opcion) {
                case 1: registrarAccion(); break;
                case 2: deshacerAccion(); break;
                case 3: verUltimaAccion(); break;
                case 4: mostrarHistorial(); break;
                case 5: agregarTarea(); break;
                case 6: procesarTarea(); break;
                case 7: verSiguienteTarea(); break;
                case 8: mostrarTareasPendientes(); break;
                case 9: mostrarEstadoSistema(); break;
                case 10: ejecutarPruebasAutomaticas(); break;
                case 0: System.out.println("Saliendo del sistema. ¡Hasta luego!"); break;
                default: System.out.println("Opción no válida. Intente de nuevo.");
            }
            System.out.println();
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("CENTRO DE OPERACIONES");
        System.out.println("1. Registrar acción");
        System.out.println("2. Deshacer última acción");
        System.out.println("3. Ver última acción");
        System.out.println("4. Mostrar historial");
        System.out.println();
        System.out.println("5. Agregar tarea");
        System.out.println("6. Procesar siguiente tarea");
        System.out.println("7. Ver siguiente tarea");
        System.out.println("8. Mostrar tareas pendientes");
        System.out.println();
        System.out.println("9. Mostrar estado del sistema");
        System.out.println("10. Ejecutar pruebas automáticas (evidencia)");
        System.out.println("0. Salir");
    }

    private static void registrarAccion() {
        System.out.print("Ingrese la acción realizada: ");
        String accion = sc.nextLine();
        historial.push(accion);
        System.out.println("Acción registrada en el historial: \"" + accion + "\"");
    }

    private static void deshacerAccion() {
        String accion = historial.pop();
        if (accion != null) {
            System.out.println("Última acción:");
            System.out.println("  " + accion);
            System.out.println("Acción deshecha correctamente.");
        }
    }

    private static void verUltimaAccion() {
        String accion = historial.peek();
        if (accion != null) {
            System.out.println("Última acción registrada: " + accion);
        }
    }

    private static void mostrarHistorial() {
        System.out.println("Historial de acciones:");
        historial.mostrar();
    }

    private static void agregarTarea() {
        System.out.print("Ingrese la tarea: ");
        String tarea = sc.nextLine();
        tareas.enqueue(tarea);
        System.out.println("Tarea agregada a la cola: \"" + tarea + "\"");
    }

    private static void procesarTarea() {
        String tarea = tareas.dequeue();
        if (tarea != null) {
            System.out.println("Procesando:");
            System.out.println("  " + tarea);
        }
    }

    private static void verSiguienteTarea() {
        String tarea = tareas.peek();
        if (tarea != null) {
            System.out.println("Siguiente tarea a procesar: " + tarea);
        }
    }

    private static void mostrarTareasPendientes() {
        System.out.println("Tareas pendientes:");
        tareas.mostrar();
    }

    private static void mostrarEstadoSistema() {
        System.out.println("ESTADO DEL SISTEMA");
        System.out.println("Historial de acciones (" + historial.size() + " elemento(s)):");
        historial.mostrar();
        System.out.println();
        System.out.println("Tareas pendientes (" + tareas.size() + " elemento(s)):");
        tareas.mostrar();
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Por favor ingrese un número válido.");
            sc.next();
            System.out.print(mensaje);
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    private static void ejecutarPruebasAutomaticas() {
        System.out.println("PRUEBAS AUTOMÁTICAS");

        pruebaStack();
        System.out.println();
        pruebaQueue();
        System.out.println();
        pruebaComportamientoStack();
        System.out.println();
        pruebaComportamientoQueue();

        System.out.println("FIN DE LAS PRUEBAS AUTOMÁTICAS");
    }

    private static void pruebaStack() {
        System.out.println("PRUEBA 1: Stack (push, pop, peek, size, isEmpty)");
        Stack s = new Stack();

        System.out.println("-> push('Crear archivo')");
        s.push("Crear archivo");
        System.out.println("-> push('Editar archivo')");
        s.push("Editar archivo");
        System.out.println("-> push('Renombrar archivo')");
        s.push("Renombrar archivo");

        System.out.println("-> peek(): " + s.peek());
        System.out.println("-> pop(): " + s.pop());
        System.out.println("-> peek() después de pop(): " + s.peek());
        System.out.println("-> size(): " + s.size());
        System.out.println("-> isEmpty(): " + s.isEmpty());

        System.out.println("-> Prueba de Stack vacía:");
        Stack vacia = new Stack();
        System.out.println("   isEmpty() en pila nueva: " + vacia.isEmpty());
        System.out.println("   Intentando pop() en pila vacía:");
        vacia.pop();
        System.out.println("   Intentando peek() en pila vacía:");
        vacia.peek();
    }

    private static void pruebaQueue() {
        System.out.println("PRUEBA 2: Queue (enqueue, dequeue, peek, size, isEmpty)");
        Queue q = new Queue();

        System.out.println("-> enqueue('Tarea 1')");
        q.enqueue("Tarea 1");
        System.out.println("-> enqueue('Tarea 2')");
        q.enqueue("Tarea 2");
        System.out.println("-> enqueue('Tarea 3')");
        q.enqueue("Tarea 3");

        System.out.println("-> peek(): " + q.peek());
        System.out.println("-> dequeue(): " + q.dequeue());
        System.out.println("-> peek() después de dequeue(): " + q.peek());
        System.out.println("-> size(): " + q.size());
        System.out.println("-> isEmpty(): " + q.isEmpty());

        System.out.println("-> Prueba de Queue vacía:");
        Queue vacia = new Queue();
        System.out.println("   isEmpty() en cola nueva: " + vacia.isEmpty());
        System.out.println("   Intentando dequeue() en cola vacía:");
        vacia.dequeue();
        System.out.println("   Intentando peek() en cola vacía:");
        vacia.peek();
    }

    private static void pruebaComportamientoStack() {
        System.out.println("PRUEBA 3: Comportamiento LIFO de la Stack (A, B, C, D)");
        Stack s = new Stack();
        String[] datos = {"A", "B", "C", "D"};

        for (String d : datos) {
            System.out.println("-> push('" + d + "')");
            s.push(d);
        }
        System.out.println("Estado de la pila:");
        s.mostrar();

        System.out.print("Orden de salida (pop): ");
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
        System.out.println("\n(Se esperaba: D C B A -> confirma comportamiento LIFO)");
    }

    private static void pruebaComportamientoQueue() {
        System.out.println("PRUEBA 4: Comportamiento FIFO de la Queue (A, B, C, D)");
        Queue q = new Queue();
        String[] datos = {"A", "B", "C", "D"};

        for (String d : datos) {
            System.out.println("-> enqueue('" + d + "')");
            q.enqueue(d);
        }
        System.out.println("Estado de la cola:");
        q.mostrar();

        System.out.print("Orden de salida (dequeue): ");
        while (!q.isEmpty()) {
            System.out.print(q.dequeue() + " ");
        }
        System.out.println("\n(Se esperaba: A B C D -> confirma comportamiento FIFO)");
    }
}