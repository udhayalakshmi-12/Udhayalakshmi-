import java.util.Scanner;
class sample {
    public static void main(String[] args) {
        String name,prof,dist,st;
        int age;
        long phno;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name:");
        name = sc.nextLine();
        System.out.print("Enter district:");
        dist = sc.nextLine();
        System.out.print("Enter proffession:");
        prof = sc.nextLine();
        System.out.print("Enter state:");
        st = sc.nextLine();
        System.out.print("Enter age:");
        age = sc.nextInt();
        System.out.print("Enter phno:");
        phno = sc.nextLong();
        System.out.println("My name is " + name);
        System.out.println("My age is " + age);
        System.out.println("My profession is " + prof);
        System.out.println("phone number is " + phno);
        System.out.println("Disatrict is " + dist);
        System.out.println("State is" + st);
    }
}
        
        
        
        
        
        
        
        
        
        
        
        
        
