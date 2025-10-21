import java.util.Random;

public class MyClass {
    public static void main(String args[]) {
        Random generate = new Random();
        
        int randomNumber = generate.nextInt(100);
        int guessNumber = Integer.parseInt(args[0]);
        
        if (guessNumber == randomNumber) {
            System.out.println("Parabéns, você acertou o número." + randomNumber);
        } else {
            System.out.println("Não foi dessa vez, o número certo era: " + randomNumber);
        }
    }
}
