
package Main;

import Config.config;
import java.util.Scanner;

public class MainClass {
    public static void viewRequest() {
        String Query = "SELECT * FROM tbl_users";
        String[] Headers = {"UID", "Name", "Email", "Phone", "Address", "User Type"};
        String[] Columns = {"u_id", "u_name", "u_email", "u_phone", "u_address", "u_type"};
         config conf = new config ();
        conf.viewRequest(Query, Headers, Columns);
    }
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config conf = new config ();
        
        
        
        
        System.out.println("WELCOME TO MY ERRANDS SYSTEM!");
        System.out.println("1. Users");
        System.out.println("2. Service");
        System.out.println("3. Requests");
        System.out.print("Enter Choice:");
         int choice = sc.nextInt();
        
        switch(choice){
            case 1:
                do {
                System.out.println("1. Add Users");
                System.out.println("2. View Users");
                System.out.println("3. Update Users");
                System.out.println("4. Delete Users");
                System.out.println("5. Back");
                System.out.print("Enter Action: ");
                int action = sc.nextInt();
                switch(action){
                    case 1:
                        
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Email: ");
                        String email = sc.next();
                        System.out.print("Enter Phone: ");
                        String phone = sc.next();
                        System.out.print("Enter Address: ");
                        String address = sc.next();
                        System.out.print("Enter User Type (Owner, Costumer, Service Provider): ");
                        String type = sc.next();
                        System.out.print("Enter Pass: ");
                        String pass = sc.next();
                        
                        String sql = "INSERT INTO tbl_users (u_name, u_email, u_phone, u_address, u_type, u_pass) VALUES" 
                                + "(?, ?, ?, ?, ?, ?)";
                        
                        conf.addRecord(sql, name, email, phone, address, type, pass);
                        
                        break;
                        
                    case 2:
                        viewRequest();
                        
                        break;
                        
                    case 3:
                       viewRequest();
                        System.out.print("Enter ID to Update: ");
                        int id = sc.nextInt();
                        
                        System.out.print("Enter new Name: ");
                        name = sc.next();
                        System.out.print("Enter new Email: ");
                        email = sc.next();
                        System.out.print("Enter new Phone: ");
                        phone = sc.next();
                        System.out.print("Enter new Address: ");
                        address = sc.next();
                        System.out.print("Enter new User Type (Owner, Costumer, Service Provider):  ");
                        type = sc.next();
                        System.out.print("Enter new Pass: ");
                        pass = sc.next();
                        
                        String qry = " UPDATE tbl_users SET u_name = ?, u_email = ?, u_phone = ?, u_address = ?, u_type = ?, u_pass = ? WHERE u_id = ?";
                        
                        conf.updateRequest(qry,  name, email, phone, address, type, pass, id);
                        viewRequest();
                        break;
                        
                    case 4:
                        viewRequest();
                        System.out.print("Enter ID to Delete: ");
                        id = sc.nextInt();
                        
                        qry = " DELETE FROM tbl_users WHERE u_id = ? ";
                        
                        conf.deleteRequest(qry, id);
                        
                        
                        
                        viewRequest();
                        
                        break;
                        
                    case 5:
                        System.out.println("Going back to main menu...");
          
                        break;
                        
                    default :
                        System.out.println("Invalid Choice");
         
                }
                } while (choice != 5);
                break;
 
        }
        
        
    }
    
}
 