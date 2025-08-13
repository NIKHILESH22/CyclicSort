import java.util.Scanner;

public class CyclicSOrt {

    public static void swap (int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    } 
    public static void main(String[] args) {
        System.out.println("NIKHILESH");

        Scanner in = new Scanner(System.in);
        int n, k = 0;
        System.out.println("Enter size of array:");
        n = in.nextInt();
        int[] array = new int[n];
        System.out.println("Enter elements of array(1 to n in any order):");
        for (int i = 0; i < n; i++) {
            array[i] = in.nextInt();
        }

        while (k < n) {
            int correct = array[k] - 1;
            if (array[k] != array[correct]) {
                swap(array, k, correct);
            } else {
                k++;
            }
        }

        for (int j = 0; j < n; j++) {
            System.out.print(array[j] + " ");
        }
        
        in.close();
    }

    
}
