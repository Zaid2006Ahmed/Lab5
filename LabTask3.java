import java.util.Scanner;

	public class LabTask3 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        	int N = sc.nextInt();
        	int count = 0;

        for (int i = 1; i <= N; i++) {
            int num = sc.nextInt();
            if (num == 0) {
                count++;
            }
        }

        System.out.println("Number of zeros = " + count);
        sc.close();
    }
}
