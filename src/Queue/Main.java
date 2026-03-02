package Queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();
        queue.add("Apple"); // thêm
        queue.offer("Banana"); // thêm

        queue.remove(); // lấy và xóa ptu dầu
        queue.poll(); // lấy và xóa

        queue.peek(); // lấy nhg k xóa
        queue.element();  // lấy nhg k xóa

        // hàng đợi 2 đầu
        LinkedList<String> list = new LinkedList<>();
        list.addFirst("Apple");
        list.getFirst();
        list.addLast("Banana");
        list.getLast();
    }
}
