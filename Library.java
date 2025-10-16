import java.sql.*;
import java.util.*;
class Library {
    static Connection c;
    static void connect() throws Exception {
        c = DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","password");
    }
    static void addBook(String t,String a) throws Exception {
        PreparedStatement p=c.prepareStatement("insert into books(title,author,status) values(?,?,?)");
        p.setString(1,t);p.setString(2,a);p.setString(3,"available");p.executeUpdate();
    }
    static void issueBook(int id) throws Exception {
        PreparedStatement p=c.prepareStatement("update books set status='issued' where id=?");
        p.setInt(1,id);p.executeUpdate();
    }
    static void returnBook(int id) throws Exception {
        PreparedStatement p=c.prepareStatement("update books set status='available' where id=?");
        p.setInt(1,id);p.executeUpdate();
    }
    public static void main(String[] a) throws Exception {
        connect();
        Scanner s=new Scanner(System.in);
        while(true){
            System.out.println("1.Add 2.Issue 3.Return 4.Exit");
            int ch=s.nextInt();
            if(ch==1){System.out.print("Title: ");String t=s.next();System.out.print("Author: ");String au=s.next();addBook(t,au);}
            else if(ch==2){System.out.print("Book ID: ");int id=s.nextInt();issueBook(id);}
            else if(ch==3){System.out.print("Book ID: ");int id=s.nextInt();returnBook(id);}
            else break;
        }
        c.close();
    }
}
 