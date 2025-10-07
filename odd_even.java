import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Integer:");
        n = sc.nextInt();
        if (n%2==0){
        System.out.println("It is even");
    }
    else{
        System.out.print("It is odd");
    }
}
}