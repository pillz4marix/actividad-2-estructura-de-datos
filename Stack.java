public class Stack {

    private Node top;
    private int size;

    public Stack() {
        this.top = null;
        this.size = 0;
    }

    public void push(String data) {
        Node nuevo = new Node(data);
        nuevo.next = top;
        top = nuevo;
        size++;
    }

    public String pop() {
        if (isEmpty()) {
            System.out.println("No es posible deshacer: el historial de acciones está vacío.");
            return null;
        }
        String dato = top.data;
        top = top.next;
        size--;
        return dato;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("No hay acciones registradas en el historial.");
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("   (historial vacío)");
            return;
        }
        Node actual = top;
        int posicion = 1;
        while (actual != null) {
            String etiqueta = (actual == top) ? "  <-- TOP (última acción)" : "";
            System.out.println("   " + posicion + ". [" + actual.data + "]" + etiqueta);
            actual = actual.next;
            posicion++;
        }
    }
}