import java.util.*;
public class cafe {
    public static void main(String[] args) {
        Scanner scan=null;
        try(Scanner sc=new Scanner(System.in);){
        boolean isLatte=false;
        boolean isIced=false;
        boolean withColdMatcha=false;
        boolean withWarmMatcha=false;
        int vanPumps=0;
        int itemsOrdered=0;
        char latteChoice='N';
        char icedChoice='N';
        char matchaChoice='N';
        char warmChoice='N';
        System.out.println("Welcome to Chotu's Cafe!");
        System.out.print("What would you like to order a Latte?(Y/N): ");
        latteChoice=sc.next().charAt(0);
        if(latteChoice=='Y'||latteChoice=='y'){
            isLatte=true;
        }
        System.out.print("Would you like to order an Iced Latte Iced?(Y/N): ");
            icedChoice=sc.next().charAt(0);
            if(icedChoice=='Y'||icedChoice=='y'){
            isIced=true;
            }
        System.out.print("Would you like a Matcha Latte?(Y/N): ");
        matchaChoice=sc.next().charAt(0);
        if(matchaChoice=='Y'||matchaChoice=='y'){
            withColdMatcha=true;
            System.out.print("Would you like your Matcha Latte iced?(Y/N): ");
            warmChoice=sc.next().charAt(0);
            if(warmChoice=='N'||warmChoice=='n');{
            withWarmMatcha=true;
            withColdMatcha=false;
            }
            System.out.print("Pumps of Vanilla would you like: ");
            vanPumps=sc.nextInt();
        }
        if(isLatte){
            itemsOrdered++;
            System.out.println("Espresso, Steamed Milk.");
        }
        if(isIced){
            itemsOrdered++;
            System.out.println("Espresso, Milk, Ice, Syrup.");
        }
        if(withColdMatcha){
            itemsOrdered++;
            System.out.println("Matcha, Oat Milk, Ice, Vanilla.");
        }
        if(withWarmMatcha){
            itemsOrdered++;
            System.out.println("Matcha, Steamed Oat Milk, Vanilla.");
        }
        if(itemsOrdered==0){
            System.out.println("Select a drink first.");
        }
        if(itemsOrdered>1){
            System.out.println("Provide a cup holder.");
        }
        if(vanPumps>=2){
            System.out.println("Charge $1 extra.");
        }
    }
    finally{
        if(scan!=null){
            scan.close();
        }
    }
    }
}
