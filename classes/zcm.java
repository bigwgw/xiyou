
import java.util.Random;

public class zcm {

     static void main(String[] args) {
        System.out.println(generateRandomNumber());
    }

    public static int generateRandomNumber() {
        Random random = new Random();
        int number;
        do {
            number = random.nextInt(900000) + 100000; // 保证生成的数字最小为100000，最大为999999
        } while (number == 0); // 确保生成的数字不是0
        return number;
    }
}

