import java.lang.reflect.Type;
import java.util.Scanner;

public class ChuyenDoiUSD {

    public static void main(String[] args) {
        final double Ty_gia = 23.500;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Đổi tiền USD => VND");
        System.out.print("Vui lòng nhập số USD cần đổi: ");
        double a = scanner.nextFloat();
        double b = a * Ty_gia;
        System.out.println("Số VND sau khi chuyển đổi là: " + b + " VND");
    }
}
