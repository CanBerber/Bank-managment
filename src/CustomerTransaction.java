
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CustomerTransaction {
    private Connection con = null;
    
    private Statement statement = null;
    
    private PreparedStatement preparedStatement = null;
    
    public static String tc = "";

    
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
    
    public boolean girisYap(String password, String tc){
        try {
            
            String sorgu = "Select * from customer where password = ? and tc = ?";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, password);
            preparedStatement.setString(2, tc);
            
            ResultSet rs = preparedStatement.executeQuery();
            
            return rs.next();
            
        } catch (SQLException ex) {
            
            return false;
        }
    }
    
    public void addCustomer(String name, String tc, String phone, String gender, Date date, String adres){
        try {
            String sorgu = "Insert Into customer (name,tc,phone,gender,id,date, adres) VALUES(?,?,?,?,?,?,?)";
            java.sql.Date sqlDate = new java.sql.Date(date.getTime());
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, tc);
            preparedStatement.setString(3, phone);
            preparedStatement.setString(4, gender);
            preparedStatement.setInt(5, 0);
            preparedStatement.setDate(6, sqlDate);
            preparedStatement.setString(7, adres);
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public String CustomerName(String tc){
        try {
            String sorgu = "Select * From customer where tc like ?";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, tc);
            ResultSet rs = preparedStatement.executeQuery();
            
            if(rs.next()){
                String name = rs.getString("name");
                return name;
            }
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "Bos";
    }
    
    public String CustomerTC(){
        try {
            String sorgu = "Select * From customer where name like '#%'";
            statement = con.createStatement();
            ResultSet rs = statement.executeQuery(sorgu);
            
            if(rs.next()){
                String tc = rs.getString("tc");
                return tc;
            }
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "Bos";
    }
    
    public void isaretle(String name, String tc){
        try {
            String tmp = "#" + name;
            statement = con.createStatement();
            String sorgu = "Update customer Set name = '"+ tmp +"' where tc like '"+ tc + "'";
            statement.executeUpdate(sorgu);
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void back(){
        try {
            statement = con.createStatement();
            String sorgu = "Select * From customer where name like '#%'";
            ResultSet rs = statement.executeQuery(sorgu);
            if(rs.next()){
                String name1 =  rs.getString("name");
                String name2 = name1.replace("#", "");
                String tc = rs.getString("tc");
                String sorgu2 = "Update customer Set name = '"+ name2 +"' where tc like "+ tc;
                statement.executeUpdate(sorgu2);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void isaretle(String tc){
        this.tc = tc;
    }
    
    public ArrayList<Account> hesapGetir(String tc){
        String sorgu = "Select * from account where tc like '" + tc +"'";
        ArrayList<Account> account = new ArrayList<Account>();
        try {
            statement = con.createStatement();
            ResultSet rs = statement.executeQuery(sorgu);
            
            while(rs.next()){
                String type = rs.getString("type");
                int amount = rs.getInt("amount");
                String iban = rs.getString("iban");
                account.add(new Account(type, amount, iban));
                
            }
            return account;
            
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    public void addAccount(String tc, String type, int amount, String iban){
        try {
            statement = con.createStatement();
            
            //Insert into calisanlar (ad, soyad, email) VALUES('Yusuf', 'ÇetinKaya', 'mucahit@gmail.com')
            String sorgu = "Insert into account (tc, type, amount,iban) VALUES(" + "'" + tc + "'" + "," + "'" + type + "'" + "," + "'" + amount+"'," + "'" + iban+"')";
            statement.executeUpdate(sorgu);
            
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void HesapSil(String iban){
        
        try {
            statement = con.createStatement();
            String sorgu = "Delete from account where iban like " + "'"+iban+"'";
            int deger = statement.executeUpdate(sorgu);
            System.out.println(deger + " kadar veri silindi");
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public boolean dogrulaHesap(String iban){
        try {
            String sorgu = "Select * from account where iban = ?";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, iban);
            
            ResultSet rs = preparedStatement.executeQuery();
            
            return rs.next();
            
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public void transferAmount(String iban, double amount){
        try {
            statement = con.createStatement();
            String sorgu = "Update account Set amount = '"+ amount +"' where iban like '"+ iban + "'";
            statement.executeUpdate(sorgu);
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public String ibanName(String iban){
        try {
            String sorgu = "Select * from account where iban = ?";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, iban);
            
            ResultSet rs = preparedStatement.executeQuery();
            String tc = "";
            if(rs.next()){
                tc =  rs.getString("tc");
            }
            String sorgu2 = "Select * from customer where tc = ?";
            preparedStatement = con.prepareStatement(sorgu2);
            preparedStatement.setString(1, tc);
            rs = preparedStatement.executeQuery();
            if(rs.next())
                return rs.getString("name");
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
            return "";
        }
        return "";
    }
    
    public boolean kayitHesapVarMi(String tc){
        try {
            String sorgu = "Select * from iban where tc = ?";
            preparedStatement = con.prepareStatement(sorgu);
            preparedStatement.setString(1, tc);
            
            ResultSet rs = preparedStatement.executeQuery();
            
            return rs.next();
            
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    public void kayitHesapEkle(String tc, String iban, String name){
        try {
            statement = con.createStatement();
            String sorgu = "Insert into iban (tc, iban2, name) VALUES(" + "'" + tc + "'" + "," + "'" + iban + "'" + "," + "'" + name+"')";
            statement.executeUpdate(sorgu);
            
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public ArrayList<Account> kayitliHesap(String tc){
        String sorgu = "Select * from iban where tc like '" + tc +"'";
        ArrayList<Account> account = new ArrayList<Account>();
        try {
            statement = con.createStatement();
            ResultSet rs = statement.executeQuery(sorgu);
            
            while(rs.next()){
                String name = rs.getString("name");
                String iban = rs.getString("iban2");
                account.add(new Account(iban, name));
                
            }
            return account;
            
        } catch (SQLException ex) {
            Logger.getLogger(CustomerTransaction.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
   
    
       
}







































