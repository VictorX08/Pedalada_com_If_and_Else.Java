import java.util.Scanner;

public class App {
    public static void main(String[] args) {
      try (Scanner scanner = new Scanner(System.in)) {
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
System.out.println("Fez a pedalada do dia, " + name + "?");
String response = scanner.nextLine();
if (response.equalsIgnoreCase("Sim")) {
    
    System.out.println("Parabéns por manter a rotina de exercícios, " + name + "!");


} 
else {
    System.out.println("Não se preocupe, " + name + ". O importante é manter uma rotina de exercícios consistente. Tente pedalar amanhã!");
}
      }


    }
}
