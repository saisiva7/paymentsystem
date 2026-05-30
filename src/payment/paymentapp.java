package payment;



	import java.util.Scanner;

	import payment.pay;
	import payment.upi;
	import payment.card;
	import payment.netbankingpayment;

	public class paymentapp {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("**********PAYMENT SYSTEM**********");

	        System.out.print("Enter Amount: ");
	        double amount = sc.nextDouble();

	        System.out.println("\nChoose Payment Method");
	        System.out.println("1. UPI Payment");
	        System.out.println("2. Card Payment");
	        System.out.println("3. Net Banking Payment");

	        System.out.print("Enter Choice: ");
	        int choice = sc.nextInt();

	        pay payment = null;

	        switch (choice) {

	        case 1:
	            payment = new upi();
	            break;

	        case 2:
	            payment = new card();
	            break;

	        case 3:
	            payment = new netbankingpayment();
	            break;

	        default:
	            System.out.println("Invalid Choice");
	            sc.close();
	            return;
	        }

	        payment.pay(amount);

	        sc.close();
	    }
	}




