public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        System.out.println("Parte 1");
        System.out.println("Lista vacia: " + list.isEmpty());
        System.out.println("Lista creada: ");
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);
        list.insertAtEnd(60);
        list.insertAtEnd(70);
        list.insertAtEnd(80);
        list.insertAtEnd(90);
        list.insertAtEnd(100);
        list.insertAtEnd(110);
        list.display();

        System.out.println("Parte 2");
        System.out.println("Lista original");
        list.display();
        System.out.println("Lista reverse");
        list.reverse();
        list.display();

        DoublyLinkedList singleList = new DoublyLinkedList();
        System.out.println("Un solo elemento (CasoBorde)");
        singleList.insertAtEnd(60);
        singleList.display();
        System.out.println("Reversa");
        singleList.reverse();
        singleList.display();

        System.out.println("Parte 3");
        System.out.println("Parte 3.1");
        System.out.println("Lista original");
        list.display();
        System.out.println("nodo eliminado");
        list.deleteByValue(40);
        list.display();
    }
}
