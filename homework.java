import java.util.Scanner;
class firstprogram {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter your name:");
            String name_1= sc.nextLine();
            System.out.println("Your Name " + name_1);
        }

        System.out.println("Zani");
        String name= "Zani Shaahu";
        int age= 14;
        double marks= 67.7;
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Marks:" + marks);
        int x= 23;
        int y= 56;
        int sum= x + y;
        System.out.println("Sum:" + sum);
        
        System.out.println("Nigeria");
        System.out.println("Codingal");
        int t= 67;
        int e= 76;
        int sum2= t + e;
        System.out.println("Sum:" + sum2);
    }
}
