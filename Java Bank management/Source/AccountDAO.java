// File: AccountDAO.java
import java.sql.*;

public class AccountDAO {
    public void saveAccount(Account acc) {
        try (Connection con = DBUtil.getConnection()) {
            String sql = "INSERT INTO accounts (acc_no, holder, balance) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, acc.getAccountNumber());
            ps.setString(2, acc.getHolderName());
            ps.setDouble(3, acc.getBalance());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showAccounts() {
        try (Connection con = DBUtil.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM accounts");
            while (rs.next()) {
                System.out.println(rs.getString("acc_no") + " | " + 
                                   rs.getString("holder") + " | " +
                                   rs.getDouble("balance"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
