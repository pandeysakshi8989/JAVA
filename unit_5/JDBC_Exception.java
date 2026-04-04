package unit_5;

import java.sql.SQLException;

public class JDBC_Exception {
   catch (SQLException e) {
    System.out.println("Error: " + e.getMessage());
    System.out.println("SQL State: " + e.getSQLState());
    System.out.println("Error Code: " + e.getErrorCode());

    con.setAutoCommit(false);

    PreparedStatement ps1 = con.prepareStatement("UPDATE accounts SET balance=balance-100 WHERE id=1");
    PreparedStatement ps2 = con.prepareStatement("UPDATE accounts SET balance=balance+100 WHERE id=2");

    ps1.executeUpdate();
    ps2.executeUpdate();

    con.commit();  // commit if both succeed
    con.rollback(); // rollback if error
} 
}

