
import java.sql.*;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CustomerTransaction {
    private Connection con = null;
    
    private Statement statement = null;
    
    private PreparedStatement preparedStatement = null;
    
    public  CustomerTransaction(){
        String url = "jdbc:mysql://" + Database.host + ":" + Database.port + "/" + Database.db_ismi + "?useUnicode=true&characterEncoding=utf8";
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch( ClassNotFoundException ex){
            System.out.println("Driver bulunamadi");
        }
        
        try {
            con = DriverManager.getConnection(url, Database.kullanici_adi, Database.parola);
            System.out.println("Baglanti basarili");
        } catch (SQLException ex) {
            System.out.println("Baglanti basarisiz");
        }
    }
    
    public boolean girisYap(int id, String name){
        try {
            String sorgu = "Select * from customer where id = ? and name = ?";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, name);
            
            ResultSet rs = preparedStatement.executeQuery();
            
            return rs.next();
            
        } catch (SQLException ex) {
            
            return false;
        }
    }
    
    public void addCustomer(String name, String tc, String phone, String gender, Date date){
        try {
            String sorgu = "Insert Into customer (name,tc,phone,gender,id,date) VALUES(?,?,?,?,?,?)";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, tc);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, gender);
            preparedStatement.setInt(5, 0);
            java.sql.Date sqlDate = new java.sql.Date(date.getTime());
            preparedStatement.setDate(6, sqlDate);
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}





































