import java.util.*;
public class VehicleDetails implements VehicleOperation{
  private Map<String,Vehicles>map=new HashMap<>();
  private Scanner sc=new Scanner(System.in);
  @Override
  public void addDetails(){
    System.out.print("Enter vehicle number: ");
    String vnum=sc.nextLine();
    if(map.containsKey(vnum)){
      System.out.println("Record already exist with this vehicle number");
      return;
    }
    System.out.print("Enter Owner name: ");
    String on=sc.nextLine();
    System.out.print("Enter Vehicle type: ");
    String vt=sc.nextLine();
    System.out.print("Enter Brand name: ");
    String bn=sc.nextLine();
    System.out.print("Enter Model name: ");
    String mn=sc.nextLine();
    System.out.print("Enter fuel type(Petrol/diesel/gas): ");
    String ft=sc.nextLine();
    Vehicles v=new Vehicles(vnum,on,vt,bn,mn,ft);
    map.put(vnum,v); 
    System.out.println("Record inserted successfully");
    System.out.println();
  }
  @Override
  public void viewDetails(){
    if(map.isEmpty()){
      System.out.println("The record is empty");
      return;
    }
    System.out.println();
    for(Map.Entry<String,Vehicles>entry:map.entrySet()){
      System.out.println("Vehicle Number: " + entry.getKey());
      System.out.println(entry.getValue());
    }
    System.out.println();
  }
  @Override
  public void searchDetails(){
    System.out.print("Enter Vehicle number to search: ");
    String vn=sc.nextLine();
    Vehicles v = map.get(vn);
    if(v==null){
      System.out.println("Vehicle not found");
      return;
    }
    System.out.println();
    System.out.println("\nVehicle Number: "+vn);
    System.out.println(v);
    System.out.println();
  }
  @Override
  public void updateDetails(){
    System.out.print("Enter vehicle number to update: ");
    String vn=sc.nextLine();System.out.println();
    Vehicles v=map.get(vn);
    System.out.println();
    if(v==null){
      System.out.println("Vehicle not found");
      return;
    }
    System.out.println("1. Owner name update");
    System.out.println("2. Vehicle type update");
    System.out.println("3. Brand name update");
    System.out.println("4. Model name update");
    System.out.println("5. Fuel type update");
    System.out.println("Enter your choice:");
    int choice=sc.nextInt();
    sc.nextLine();
    switch(choice){
      case 1:
        System.out.print("\nEnter new owner name : ");
        v.on=sc.nextLine();
        break;
      case 2:
        System.out.print("\nEnter new vehicle type: ");
        v.vt=sc.nextLine();
        break;
      case 3:
        System.out.println("\nEnter new brand name: ");
        v.bn=sc.nextLine();
        break;
      case 4:
        System.out.println("\nEnter new model name: ");
        v.mn=sc.nextLine();
        break;
      case 5:
        System.out.println("\nEnter new fuel type: ");
        v.ft=sc.nextLine();
        break;
    }
    System.out.println("Vehicle records updated successfully");
  }
  @Override
  public void deleteDetails(){
    System.out.print("Enter Vehicle number to delete: ");
    String vn=sc.nextLine();
    System.out.println();
    if(map.remove(vn)!=null)
      System.out.println("Record deleted successfully");
    else
      System.out.println("Vehicle not found");
  }
}



