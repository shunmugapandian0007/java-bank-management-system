
import java.util.Scanner;


//main class + menu
public class BankMain 
{
    private static Scanner sc = new Scanner(System.in);
    static void create()
    {
        
    }
    public static void main(String[] args) {
        int choice;

        do{
            System.out.println("1.Create Account");
            System.out.println("2.Deposit Ammount");
            System.out.println("3.Withdraw Ammount");
            System.out.println("4.Balance");
            System.out.println("5.Exit");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    Bankoperations.createAccount();
                    break;
                    case 2:
                        Bankoperations.deposit();
                        break;
                        case 3:
                            Bankoperations.withdraw();
                            break;
                            case 4 :
                                Bankoperations.checkBalance();
                                break;
                                case 5:
                                    System.out.println("Thankyou!!!");
                                    break;
                                    default:
                                        System.out.println("Invalid");
            }
        }while(choice != 5);
    }
}
