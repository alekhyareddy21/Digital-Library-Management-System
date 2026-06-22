import java.sql.*;

public class BookDAO {
    public void addBook(String title,String author,String category,int quantity) throws Exception {
        Connection con = DatabaseConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO books(title,author,category,quantity) VALUES(?,?,?,?)");
        ps.setString(1,title);
        ps.setString(2,author);
        ps.setString(3,category);
        ps.setInt(4,quantity);
        ps.executeUpdate();
        con.close();
    }
}
