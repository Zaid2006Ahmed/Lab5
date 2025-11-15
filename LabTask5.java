import java.util.Scanner;

	public class LabTask5 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.println("Enter integers(last integer should be 0): ");
        	int num = sc.nextInt();
        	int max = num;

        while (num != 0) {
            num = sc.nextInt();
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Maximum number = " + max);
        sc.close();
    }
}
