/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programming;
import java.util.Scanner;
/**
 *
 * @author ALYOSER
 */
public class Programming {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
  
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of books you have: ");
        int book = input.nextInt();
        String[] book_title = new String[book];
        String[] book_description = new String[book];
        boolean[] book_issued = new boolean[book];
        int book_count = 0;
        String validation;
        while (true) {
            System.out.println("Hello to library Management System");
            System.out.println("1. Add book");
            System.out.println("2. Search for a book");
            System.out.println("3. Issue a book  ");
            System.out.println("4. Return a book");
            System.out.println("5. Delete a book ");
            System.out.println("6. Edit book details");
            System.out.println("7. View all book");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            switch (choice) {
            case 1://Add a book
                    if (book_count < book) {
                        System.out.print("Enter book title: ");
                        input.nextLine();
                        String title = input.nextLine();
                        if (title.equals(" ")) {
                            System.out.print("Enter valid title");
                            input.nextLine();
                        }
                        book_title[book_count] = title;
                        System.out.print("Enter book description: ");
                        String description = input.nextLine();
                        book_description[book_count] = description;
                        book_issued[book_count] = false;
                        book_count++;
                        System.out.println("Book added successfully! ");
                    } else {
                        System.out.println("Library is full! ");
                    }
                    break;

            case 2: // Search for a Book
                    System.out.println("Search by: ");
                    System.out.println("1. Book ID");
                    System.out.println("2. Book title");
                    System.out.print("Enter your choice: ");
                    int search_choice = input.nextInt();
                    if(search_choice==1){
                        System.out.print("Enter ID to search: ");
                        int ID=input.nextInt()-1;
                     if(ID>=0&&ID<book_count){
                         if (book_issued[ID]) {
                                System.out.println("Found: " + book_title[ID] + ", " + book_description[ID] + " (Issued)");
                            } else 
                                System.out.println("Found: " + book_title[ID] + ", " + book_description[ID] + " (Available)");
                              
                        }else
                            System.out.println("Invalid book ID! ");
                         
                    }else if(search_choice==2){
                        System.out.print("Enter book title to search: ");
                        input.nextLine();
                        String title=input.nextLine();
                    boolean found = false;
                    for (int i = 0; i < book_count; i++) {

                        if (book_title[i].equals(title)) {
                            if (book_issued[i]) {
                                System.out.println("Found: " + book_title[i] + ", " + book_description[i] + " (Issued)");
                            } else {
                                System.out.println("Found: " + book_title[i] + ", " + book_description[i] + " (Available)");
                            }
                            found = true;
                        }

                    }
                           if (!found) 
                            System.out.println("Book not found!"); 
                    }else
                        System.out.println("Invalid choice! ");
                           
                           
                    break;
                    
               
            case 3 ://Issue a Book:
                    System.out.print("Enter book ID to issue: ");
                    int issueBook_id = input.nextInt()-1;
                    if(issueBook_id >=0 && issueBook_id < book_count && !book_issued[issueBook_id]){
                        book_issued[issueBook_id] = true ;
                        System.out.println("Book issued successfully!");
                    }else {
                        System.out.println("invalid ID or already borrowed");
                    }
                    break;
            case 4 : //Return a Book
                    System.out.print("Enter book ID to return: ");
                    int returnBook_id= input.nextInt()-1;
                    if(returnBook_id>=0 && returnBook_id< book_count && book_issued[returnBook_id] ){
                    book_issued[returnBook_id]= false;
                        System.out.println("Book is returned successfully !");
                    }else {
                        System.out.println("Invalid or already available book ID !");
                    }
                    break;                                                    
            case 5://Delete a book
                System.out.print("Enter ID of the book to delete: ");    
                int ID = input.nextInt()-1;
                if(ID>=0&&ID<book_count){
              for(int i = ID+1 ; i<book_count ;i++){
                  book_title[i-1]=book_title[i];
                book_description[i-1]=book_description[i];
                book_issued[i-1]=book_issued[i];
                        }
              book_title[book_count - 1] = null;
        book_description[book_count - 1] = null;
        book_issued[book_count - 1] = true;
                book_count--;
                    System.out.println("Book deleted successfully! ");
                }else{
                    System.out.println("Invalid book ID! ");
                }
                 break; 
             case 6://Edit book details
             System.out.println("Enter The Book ID");
             int edit = input.nextInt()-1;
             if(edit>=0 && edit<book_count){
               System.out.println("1.Editing title");
               System.out.println("2.Editing description");
               System.out.println("Enter choice");
               int choice2=input.nextInt();
               if(choice2==1){
                 System.out.print("Enter The new title");
                 input.nextLine();
                 book_title[edit]=input.nextLine();
                 
                 System.out.println("Title edited successfully");
               }
               else if(choice2==2){
                  System.out.print("Enter The new description");
                  input.nextLine();
                  book_description[edit]=input.nextLine();
                 
                  System.out.println("Description edited successfully");
               }else {
                   System.out.println("Invalid chois");
               } 
             }else {
                 System.out.println("Invalid ID");
             }
             break;
             
                 case 7://view all books
                     for (int j=0; j<book_count; j++){
                         
                         if (book_issued[j]== false){
                              validation="available";
                         }else {
                             validation="unavailable";
                         }
                         System.out.println((j+1) +". " +book_title[j]+" : "+book_description[j]+" , "+validation);
       
                     }
             break;    
            case 8://Exit
                System.out.println("\"Exiting the library Management System \"");
                return;     
            default:
                System.out.println("Invalid choice! please try again.");
         
            }
        }

    }

}
    
    

