import java.util.*;
public class Main{
  public static void main(String args[]){
    VehicleOperation vd=new VehicleDetails();
    Scanner sc=new Scanner(System.in);
    while(true){
      System.out.println("1. Add vehicle");
      System.out.println("2. view vehicle");
      System.out.println("3. Search vehicle");
      System.out.println("4. Update vehicle");
      System.out.println("5. Delete vehicle");
      System.out.println("6. Exit");
      int choice=sc.nextInt();
      sc.nextLine();
      switch(choice){
        case 1:
          vd.addDetails();
          break;
        case 2:
          vd.viewDetails();
          break;
        case 3:
          vd.searchDetails();
          break;
        case 4:
          vd.updateDetails();
          break;
        case 5:
          vd.deleteDetails();
          break;
        case 6:
          System.out.println("System exiting...");
          System.exit(0);
        default:
          System.out.println("Inavlid choice");
          break;
      }
    }
  }
}
