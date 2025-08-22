import java.util.ArrayList;
import java.util.Scanner;

class Billing {
    String itm;
    int quantity;
    double price;

    Billing(String item, int quantity, double price){
        this.itm=item;
        this.price=price;
        this.quantity=quantity;
    }

    public static void main(String[] args) {
        System.out.println("-------------------------------------------------");
        System.out.println("       Welcome to CARTX Billing Software       ");
        Scanner sc = new Scanner(System.in);
        ArrayList<Billing> list = new ArrayList<>();
        boolean run=true;
        while(run) {
            System.out.println("1 for Adding items");
            System.out.println("2 for Remove items");
            System.out.println("3 for Bill preview ");
            System.out.println("4 for Payment");
            System.out.println("5 for Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.println("Enter the item:");
                    String itm = sc.nextLine();
                    System.out.println("Enter the quantity:");
                    int quantity = sc.nextInt();
                    System.out.println("Enter the price:");
                    Double price = sc.nextDouble();
                    list.add(new Billing(itm, quantity, price));
                    break;
                case 2:
                    sc.nextLine(); // clear buffer
                    System.out.println("Enter the item to remove:");
                    String removeitm = sc.nextLine();
                    int removecount=0;

                    boolean found = false;
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).itm.equalsIgnoreCase(removeitm)) {
                            found = true;
                            removecount++;
                        }
                    }

                    if(removecount>1){
                        System.out.println("multiple " + removeitm + " found in cart");
                        System.out.print("Enter quantity to remove:");
                        int remove_quantity=sc.nextInt();
                        for(int i = 0; i < list.size(); i++){
                            if(list.get(i).itm.equalsIgnoreCase(removeitm) && list.get(i).quantity==remove_quantity){
                                list.remove(i);
                                System.out.println("✅ " + removeitm + " removed from cart.");
                                System.out.println();
                                break;
                            }
                        }
                    }
                    else if(removecount==1){
                        for (int i = 0; i < list.size(); i++) {
                            if (list.get(i).itm.equalsIgnoreCase(removeitm)) {
                                list.remove(i);
                                System.out.println("✅ " + removeitm + " removed from cart.");
                                System.out.println();
                                break;
                            }
                        }
                    }
                    else {
                        System.out.println("❌ Item not available in cart.");
                    }
                    break; // closes case 2 properly

                case 3:
                    if (list.isEmpty()) {
                        System.out.println("cart is empty");
                    } else {
                        double total=0;
                        System.out.println("            Billing Preview            ");
                        System.out.println("---------------------------------------");
                        System.out.printf("%-15s %-10s %-5s\n","Item","Price","Quantity");
                        System.out.println("---------------------------------------");
                        for (Billing item : list) {
                            System.out.printf("%-15s %-10s %-5s\n",item.itm,item.price,item.quantity);
                        }
                        for(Billing item: list){
                            total += item.price*item.quantity;
                        }
                        System.out.println("---------------------------------------");
                        System.out.println("The total purchase amount is: ₹."+total);
                        System.out.println("---------------------------------------");
                    }
                    break;

                case 4:
                    sc.nextLine();
                    System.out.println("Available payment Mode: Cash, Debi/Credit card, UPI");
                    System.out.print("Enter the Payment Mode:");
                    String mode=sc.nextLine();
                    String payment_mode=mode.toLowerCase();
                    switch (payment_mode){
                        case "cash":
                            System.out.println("Cash Received");
                            break;
                        case "debit/credit":
                            System.out.println("Amount Received from you Card");
                            break;
                        case "upi":
                            System.out.println("Amount Received from your UPI Account");
                            break;
                        default:
                            System.out.println("Enter correct Payment Mode");
                    }
                    break;
                case 5:
                    System.out.println("Thanks for shopping :)");
                    System.out.println("Visit Again!!" );
                    run=false;
                    break;
                default:
                    System.out.println("please enter valid option");
            }
        }
    }
}



