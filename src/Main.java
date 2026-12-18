import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OfficeWorker karen = new OfficeWorker("Karen","CEO","HR");
        OfficeWorker[] workers = new OfficeWorker[3];
        for(int i = 0;i<workers.length;i++){
            workers[i] = new OfficeWorker();
            System.out.println("Write your name:");
            workers[i].setName(scanner.nextLine());
            System.out.println("Write your position:");
            workers[i].setPosition(scanner.nextLine());
        }
        for(int i = 0;i< workers.length;i++){
            System.out.println("Hi " + workers[i].getName() + " youre new " + workers[i].getPosition() + " right?");
            System.out.println("So your ID is " + workers[i].getIdinc() + " ,Welcome to " + workers[i].getDepartment() +"!");
        }
        System.out.println("We have " + OfficeWorker.getCount() + " working in Office!");
    }
}