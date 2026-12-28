import java.util.Random;
import java.util.Scanner;

public class GameDoanSo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        final int MAX_SAI = 7;

        boolean choiTiep;
        do {
            int soMay = random.nextInt(101); // Số ngẫu nhiên trong [0..100]
            int soLanSai = 0;
            boolean daThang = false;

            System.out.println("Máy đã chọn một số từ 0 đến 100. Bạn được phép đoán sai tối đa " + MAX_SAI + " lần.");

            while (soLanSai < MAX_SAI) {
                System.out.print("Nhập số bạn đoán (còn " + (MAX_SAI - soLanSai) + " lượt sai): ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Nhập số nguyên thôi nhé!");
                    scanner.next();
                    continue;
                }

                int soDoan = scanner.nextInt();

                if (soDoan == soMay) {
                    daThang = true;
                    break;
                }

                soLanSai++;
                if (soDoan < soMay) {
                    System.out.println("Số bạn đoán NHỎ hơn số của máy.");
                } else {
                    System.out.println("Số bạn đoán LỚN hơn số của máy.");
                }
            }

            if (daThang) {
                System.out.println("WIN! Bạn đoán trúng số " + soMay + " rồi.");
            } else {
                System.out.println("LOST! Game Over. Số của máy là " + soMay + ".");
            }

            System.out.print("Bạn có muốn chơi nữa không? (y/n): ");
            String traLoi = scanner.next().trim().toLowerCase();
            choiTiep = traLoi.equals("y") || traLoi.equals("yes") || traLoi.equals("co") || traLoi.equals("có");
        } while (choiTiep);

        System.out.println("Hẹn gặp lại.");
        scanner.close();
    }
}