import java.util.Scanner;
public class ChristmasTree {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("請輸入聖誕樹的層數: ");
        int layers = sc.nextInt();
        int maxLevel = layers + 1;
        int maxWidth = 2 * maxLevel - 1;
        
        for (int level = 2; level <= maxLevel; level++){
            for (int i = 1; i <= level; i++){
                int stars = 2 * i - 1;
                int space = (maxWidth - stars)/2;
                

                for (int j = 0; j < space; j++){
                    System.out.print(" ");
                }
                for (int k = 0; k < stars; k++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        for (int z = 0; z < 3; z++){
            for (int s = 0; s < (maxWidth - 3)/2; s++){
                System.out.print(" ");
            }
            System.out.println("***");
        }

        

        sc.close();
    }
    
}
