import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Deb!");
        Scanner sc = new Scanner(System.in);
        ContainerWithMostWater container = new ContainerWithMostWater();

        System.out.println("length of the array: ");
        int num = sc.nextInt();
        System.out.println("Enter the elements of the container: ");
        int[] heights = new int[num];
        for (int i = 0; i < num; i++) {
            heights[i] = sc.nextInt();
        }
        System.out.println("Elements of the array: "+Arrays.toString(heights));
        int maxArea = container.maxArea(heights);
        System.out.println("The maximum area of water that can be contained is: " + maxArea);

        sc.close();


    }
}