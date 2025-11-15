import java.util.Scanner;

	public class LabTask1 {
    		public static void main(String[] args) {
        	Scanner sc = new Scanner(System.in);

        System.out.println("Part (a):");
        System.out.print("Enter A: ");
        int A = sc.nextInt();
        System.out.print("Enter B: ");
        int B = sc.nextInt();

        for (int i = A; i <= B; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("Part (b):");
        System.out.print("Enter A: ");
        A = sc.nextInt();
        System.out.print("Enter B: ");
        B = sc.nextInt();

        if (A < B) {
            for (int i = A; i <= B; i++) {
                System.out.print(i + " "); }
            }
        else {
            for (int i = A; i >= B; i--) {
                System.out.print(i + " "); }
            }
        
        System.out.println();

        System.out.println("Part (c):");
        System.out.print("Enter N: ");
        int N = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= N; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();
            sum += num;
        }
        System.out.println("Sum = " + sum);

        System.out.println("Part (d):");
        System.out.print("Enter N: ");
        N = sc.nextInt();
        int cubeSum = 0;

        for (int i = 1; i <= N; i++) {
            cubeSum += i * i * i;
        }

        System.out.println("Sum of cubes = " + cubeSum);
		sc.close();
    }
}
