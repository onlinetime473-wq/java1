import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Dkhel ra9m 1: ");
        double ra9m1 = input.nextDouble(); // double باش نقبلو الفاصلة

        System.out.print("Dkhel ra9m 2: ");
        double ra9m2 = input.nextDouble();
        
        System.out.print("Khtar l3amaliya +  -  *  / : ");
        String amaliya = input.next(); // غادي نقراو + ولا -

        double natija = 0; // النتيجة

        if(amaliya.equals("+")) {
            natija = ra9m1 + ra9m2;
        } else if(amaliya.equals("-")) {
            natija = ra9m1 - ra9m2;
        } else if(amaliya.equals("*")) {
            natija = ra9m1 * ra9m2;
        } else if(amaliya.equals("/")) {
            if(ra9m2 != 0) { // مهم: ما نقسموش على 0
                natija = ra9m1 / ra9m2;
            } else {
                System.out.println("Khata2: Ma ymknch n9smo 3la 0");
                return; // خرج من البرنامج
            }
        } else {
            System.out.println("Amaliya ghalta");
            return;
        }

        System.out.println("Natija: " + ra9m1 + " " + amaliya + " + ra9m2 +  = " + natija);
        
        input.close();
    }
}