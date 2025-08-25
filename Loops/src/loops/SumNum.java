package loops;

import java.util.Scanner;

public class SumNum {

    public void digSum() {

        Scanner scanner = new Scanner(System.in);
        boolean isPlay = true;

        while (isPlay) {

            int gene = (int) (Math.random() * 10);
            int num = (int) (Math.random() * 15);

            System.out.println("Do you want to play a game [yes/no]");
            String play = scanner.nextLine();
            play = play.toLowerCase();

            switch (play) {
                case "yes":
                    isPlay = true;
                    break;
                case "no":
                    isPlay = false;
                    continue;
                default:
                    System.out.println("Invalid input. Please enter yes/no");
                    continue;
            }

            System.out.println("What is the sum of: " + gene + " & " + num);
            int addition = scanner.nextInt();
            
            scanner.nextLine();

            int sum = gene + num;

            if (addition == sum) {

                System.out.println("CORRECT");
            } else {

                System.out.println("WRONG answer");
            }

        }
        scanner.close();
    }
}
