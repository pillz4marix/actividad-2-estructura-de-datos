public class Queue {

    private Node front;
    private Node rear;
    private int size;

    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(String data) {
        Node nuevo = new Node(data);
        if (isEmpty()) {
            front = nuevo;
            rear = nuevo;
        } else {
            rear.next = nuevo;
            rear = nuevo;
        }
        size++;
    }

    public String dequeue() {
        if (isEmpty()) {
            System.out.println("No hay tareas pendientes para procesar.");
            return null;
        }
        String dato = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return dato;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("No hay tareas pendientes en este momento.");
            return null;
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("   (No hay tareas pendientes)");
            return;
        }
        Node actual = front;
        System.out.print("   FRONT -> ");
        while (actual != null) {
            System.out.print("[" + actual.data + "]");
            if (actual.next != null) {
                System.out.print(" -> ");
            }
            actual = actual.next;
        }
        System.out.println(" <- REAR");
    }
}