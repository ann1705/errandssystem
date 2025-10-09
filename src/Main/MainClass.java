package Main;

import Config.config;
import java.util.Scanner;

public class MainClass{ 

     public static void viewUsers() {
        String Query = "SELECT * FROM tbl_users";
        
        String[] userHeaders = {"ID", "Name", "Email", "Type", "Status"};
        String[] userColumns = {"u_id", "u_name", "u_email", "u_type", "u_status"};
        config conf = new config();
        conf.viewUsers(Query, userHeaders, userColumns);
    }
     
    public static void main(String[] args) {
        config conf = new config();
        conf.connectDB();
        int choice;
        char cont;
        Scanner sc = new Scanner(System.in);
        
        
        do {
            System.out.println("==== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            
            switch(choice){
                
                case 1:
                    System.out.print("Enter email: ");
                    String email = sc.next();
                    System.out.print("Enter Password: ");
                    String pass = sc.next();
                    
                    while(true){
                        
                        String qry = "SELECT * FROM tbl_users WHERE u_email = ? AND u_pass = ?";
                        java.util.List<java.util.Map<String, Object>> result = conf.fetchRecords(qry, email, pass);
                        
                        
                        if(result.isEmpty()){
                            System.out.println("INVALID CREDENTIALS");
                            break;
                        } else {
                            java.util.Map<String, Object> user = result.get(0);
                            String stat = user.get("u_status").toString();
                            String type = user.get("u_type").toString();
                            
                            if(stat.equals("Pending")){
                                System.out.println("Account is Pending, Contact the Admin!");
                                break;
                            } else {
                                System.out.println("LOGIN SUCCESS!");
                                
                                if(type.equals("Admin")){
                                    boolean adminRunning = true;
                                    while(adminRunning){
                                        System.out.println("\nWELCOME TO ADMIN DASHBOARD");
                                        System.out.println("1. View All Users");
                                        System.out.println("2. Approve Account");
                                        System.out.println("3. Add Services ");
                                        System.out.println("4. Update Services");
                                        System.out.println("5. View Services");
                                        System.out.println("6. Delete Services");
                                        System.out.println("7. Logout");
                                        System.out.print("Enter Choice: ");
                                        int respo = sc.nextInt();
                                        
                                        switch(respo){
                                            case 1:
                                                viewUsers();
                                                break;
                                                
                                            case 2:
                                                viewUsers();
                                                System.out.print("Enter ID to Approve: ");
                                                int ids = sc.nextInt();
                                                
                                                String sql = "UPDATE tbl_users SET u_status = ? WHERE u_id = ?";
                                                conf.updateUsers(sql, "Approved", ids);
                                                System.out.println("User approved successfully!");
                                                break;
                                                
                                            case 3:
                                                
                                                break;
                                                
                                            case 4:
                                                
                                                break;
                                                
                                            case 5:
                                                
                                                break;
                                                
                                            case 6:
                                                
                                                break;
                                                
                                            case 7:
                                                System.out.println("Logging out...");
                                                adminRunning = false;
                                                break;
                                                
                                            default:
                                                System.out.println("Invalid Choice.");
                                        }
                                    }

                                } else if(type.equals("Customer")){
                                    System.out.println("WELCOME TO CUSTOMER DASHBOARD");
                                    System.out.println("1. Request Errands");
                                    System.out.println("2. View Errands");
                                    System.out.println("3. Cancel Errands");
                                    System.out.println("4. Logout");
                                    System.out.print("Enter Choice: ");
                                    int resp = sc.nextInt();
                                    
                                    switch(resp){
                                        case 1:
                                            
                                            break;
                                        
                                    }
                                }
                                
                                break;
                            }
                        }
                    }
                    break;
                    
                case 2:
                    System.out.print("Enter user name: ");
                    String name = sc.next();
                    System.out.print("Enter user email: ");
                    String em = sc.next();
                    
                    while(true){
                        String qry = "SELECT * FROM tbl_users WHERE u_email = ?";
                        java.util.List<java.util.Map<String, Object>> result = conf.fetchRecords(qry, em);
                        
                        if(result.isEmpty()){
                            break;
                        } else {
                            System.out.print("Email already exists, Enter other Email: ");
                            em = sc.next();
                        }
                    }
                    
                    System.out.print("Enter user Type (1 - Admin/2 - Customer): ");
                    int type = sc.nextInt();
                    while(type > 2 || type < 1){
                        System.out.print("Invalid, choose between 1 & 2 only: ");
                        type = sc.nextInt();
                    }  
                    
                    String tp = "";
                    String status = "";
                    
                    if(type == 1){
                        tp = "Admin";
                        status = "Approved"; 
                    } else {
                        tp = "Customer";
                        status = "Pending";   
                    }
                    
                    System.out.print("Enter Password: ");
                    String ps = sc.next();
                    
                    String sql = "INSERT INTO tbl_users(u_name, u_email, u_type, u_status, u_pass) VALUES (?, ?, ?, ?, ?)";
                    conf.addRecord(sql, name, em, tp, status, ps);
                    
                    System.out.println("Registration successful!");
                    if(type == 1){
                        System.out.println("Admin account created and automatically approved!");
                    } else {
                        System.out.println("Customer account created. Please wait for admin approval.");
                    }
                    break;
                
                case 3:
                    System.out.println("Thank you! Program ended.");
                    System.exit(0);
                    break;
                    
                default:
                    System.out.println("Invalid Choice.");
            }
            
            System.out.print("\nDo you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);
            
        } while(cont == 'Y' || cont == 'y');
        
        System.out.println("Thank you! Program ended.");
    }
}