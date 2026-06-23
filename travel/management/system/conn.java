package travel.management.system;

import java.sql.*;
import javax.swing.*;

public class conn{
    
    Connection c;
    Statement s;
    conn(){
       try{
           Class.forName("com.mysql.cj.jdbc.Driver");  //register kiya hai
           c = DriverManager.getConnection("jdbc:mysql:///travelmanagementsystem","root","qwertyu"); //id or pass given fot the connectivity
           s = c.createStatement();
       }catch(Exception e){
           e.printStackTrace();
       }
    }
}
