import java.util.ArrayList;
import java.util.Scanner;

class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int input = Scanner.nextInt();
        ArrayList<Integer> nums = new ArrayList<integer>();
        while (input > 0) {
            nums.add(input % 10);
            input /= 10;
        }

    }
}
