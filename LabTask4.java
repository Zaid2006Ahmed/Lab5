import java.util.Scanner;

	public class LabTask4 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.println("Enter non-negative integers (use 0 anywhere to end the sequence):");
        int count = 0;

        while (true) {
            int num = sc.nextInt();
            if (num == 0) {
                break;
            }
            count++;
        }

        System.out.println("Length of sequence = " + count);
        sc.close();
    }
}
