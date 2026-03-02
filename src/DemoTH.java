import java.util.Scanner;

public class DemoTH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("""
                    +--------------------MENU-------------------+
                    |1. Hiển thị danh sách sản phẩm             |
                    |2. Thêm mới sản phẩm                       |
                    |3. Cập nhật thông tin sản phẩm             |
                    |4. Xóa sản phẩm                            |
                    |5. Lọc sản phẩm                            |
                    |6. Sắp xếp sản phẩm                        |
                    |7. Thoát                                   |
                    +-------------------------------------------+
                    
                    """);
            System.out.println("Nhập lựa chọn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:

                case 2:

                case 3:

                case 4:

                case 5:

                case 6:

                case 7:

                    break;
                default:
                    System.out.println("Hãy nhập lại lựa chọn");

            }
        }    while (choice != 0) ;
    }
}