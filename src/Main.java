import java.sql.*;
import java.util.*;
public class Main {

   private static final String url = "jdbc:mysql://localhost:3306/myDb";
   private static final String username = "root";
   private static final String password = "Pankaj@2002";
    public static void main(String[] args){
        System.out.println("Connecting JDBC");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  //load Drivers which helps to connect database
        }catch (ClassNotFoundException e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        try{
            Connection con = DriverManager.getConnection(url,username,password);
            Statement statement = con.createStatement();

            //For Getting Data from table
           // String qry= "Select * from student";
//            ResultSet result = statement.executeQuery(qry);
//
//            while(result.next()){
//                int id= result.getInt("id");
//                String name = result.getString("name");
//                double marks = result.getDouble("marks");
//                int age = result.getInt("age");
//
//                System.out.println("Id: " + id);
//                System.out.println("name: " + name);
//                System.out.println("marks: " + marks);
//                System.out.println("age: " + age);
//
//            }
//      For Inserting /Deleting/Updating data in the table
           // String qry= String.format("Insert into Student(name,marks,age) values('%s',%f,%o)","Kavita",99.5,10); //Using statement

            String qry = ("Insert into Student (name,marks,age) values(?, ?, ?)"); //2nd way using Prepared statement
            PreparedStatement result = con.prepareStatement(qry);
            result.setString(1,"Krishana");
            result.setDouble(2, 80);
            result.setInt(3,24);


            //int retrieved = statement.executeUpdate(qry);
            int retrieved = result.executeUpdate();
            if(retrieved>0){
                System.out.println("inserted Successfully");
            }else{
                System.out.println("Inserted failed");
            }
        }catch(SQLException e){

            System.out.println(e.getMessage());

        }
    }
}
