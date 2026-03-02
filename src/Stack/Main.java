package Stack;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        int b = 100;
        demo();
        System.out.println("kết thúc");

        // cách dùng stack
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4); // phần tử trên cùng

        // lấy và xóa phần tử trên cùng
        System.out.println("Phần tử trên cùng là: " + stack.pop());

        System.out.println(stack);

        // Lấy phần tử trên cùng nhưng ko xóa
        System.out.println("Phần tử trên cùng là: " + stack.peek());

        System.out.println(stack);

        // duyệt stack
        while(!stack.isEmpty()){
            // lấy và x lý phần trử trên cùng
            Integer top = stack.pop();
            System.out.println("top" + top);
        }

        // đẩo ngợc câu trong tiếng việt:
        // Hello các bạn => bạn các hello : Sử dụng stack
        // Hướng làm: String.split -> array
        String seq = "Hello các bạn";

        System.out.println(seq);

        String[] words = seq.split(" ");

        Stack<String> stackWords = new Stack<>();
        for(String word : words) {
            stackWords.push(word);
        }

        while(!stackWords.isEmpty()) {
            System.out.printf("%s ", stackWords.pop());
        }
    }

    public static void demo() {
        int a = 10;
        for(int i = 0; i < a; i++) {
            System.out.println(i);
        }
    }
}
