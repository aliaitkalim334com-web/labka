//N1
//import java.util.*;
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int b = in.nextInt();
//        if (a > b) {
//            System.out.print(b);
//        } else {
//            System.out.println(a);
//        }
//    }
//}
//

//N2
//import java.util.*;
//public class Main {
//    public static void main(String[]args){
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        if(a%2==0){
//            System.out.println("Жұп");
//        }else {
//            System.out.println("Тақ");
//        }
//    }
//}

//N3
//import java.util.*;
//public class Main {
//    public static void main(String[]args){
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int sum=0;
//        for(int i=1;i<=a;i+=1){
//            sum+=i;
//        }
//        System.out.println(sum);
//    }
//}

//N4
//import java.util.*;
//public class Main {
//    public static void main(String[]args){
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        for(int i =1; i<=10; i++){
//            System.out.println(a*i);
//        }
//    }
//}

//N5
//import java.util.*;
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int sum = 1;
//        for (int i = 1; i <= a; i++) {
//            sum *= i;
//        }
//        System.out.println(sum);
//    }
//}


//N6
//import java.util.*;
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        String str = in.nextLine().toLowerCase();
//        String a1 = "a";
//        String a2 = "e";
//        String a3 = "i";
//        String a4 = "o";
//        String a5 = "u";
//
//        int count = 0;
//        for (int i = 0; i < str.length(); i++) {
//            if (str.charAt(i) == a1.charAt(0) || str.charAt(i) == a2.charAt(0) || str.charAt(i) == a3.charAt(0) || str.charAt(i) == a4.charAt(0) || str.charAt(i) == a5.charAt(0)) {
//                count++;
//            }
//        }
//        System.out.println(count);
//    }
//}


//N7
//import java.util.*;
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        String str = in.nextLine();
//        StringBuilder s = new StringBuilder(str).reverse();
//        System.out.println(s);
//
//
//    }
//}



//N8
//import java.util.*;
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int max=0;
//        int[] numbers = new int[a];
//        for (int i = 0; i < a; i++) {
//            int b = in.nextInt();
//            numbers[i] = b;
//
//        }  for (int i=0;i<a;i++){
//            if(numbers[i]>max){
//                max=numbers[i];
//            }
//        }
//        System.out.print(max);
//    }
//}


//N9
//import java.util.*;
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int a = in.nextInt();
//        int sum=0;
//        int[] numbers = new int[a];
//        for (int i = 0; i < a; i++) {
//            int b = in.nextInt();
//            numbers[i] = b;
//            sum+=numbers[i];
//
//        }
//        System.out.print(sum);
//    }
//}

//N10
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int[] numbers = new int[a];
        for (int i = 0; i < a; i++) {
            int b = in.nextInt();
            numbers[i] = b;

        } int x= in.nextInt();
        for (int i = 0; i < a; i++) {
            if(numbers[i]==x){
                System.out.println("Бұл сан бар");
                break;
            }else if(i==a-1){
                System.out.print("Бұл сан жоқ");
            }
        }

    }
}
