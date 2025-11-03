package BD;
import GT.Article;

import java.sql.*;

public class dbUtil {
    //jdbc:mysql://localhost:port/base
    private String dbURL = "jdbc:mysql://localhost:3306/gestionStock";
    private String dbUserName = "root";
    private String dbPwd = "root";
    // pour avoir une seule connexion dans l'application
    private static Connection connection = null;

    public dbUtil() { }

    public dbUtil(String dbURL, String dbUserName, String dbPwd) {
        this.dbURL = dbURL;
        this.dbUserName = dbUserName;
        this.dbPwd = dbPwd;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                try {
                    System.out.println("driver is charged automatically");
                    Connection connection = DriverManager.getConnection(dbURL, dbUserName, dbPwd);
                    System.out.println("Connection ok");
                    return connection;
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            } else return connection;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean testConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                try {
                    //Class.forName(driverName);
                    System.out.println("driver is charged automatically");
                    Connection connection = DriverManager.getConnection(dbURL, dbUserName, dbPwd);
                    System.out.println("Connection ok");
                    connection.close();
                    return true;
                }
                //}catch (ClassNotFoundException e) {
                //e.printStackTrace();
                catch (SQLException e) {
                    e.printStackTrace();
                }
            } else return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void getFromDB(/*String dbURL, String dbUserName, String dbPwd, String driverName*/) {
        try {
            //Connexion BD
            dbUtil bd = new dbUtil(dbURL, dbUserName, dbPwd);
            Connection connection = bd.getConnection();
            //requête
            String query = "SELECT * FROM Article";
            //envoi requête
            Statement stmt = connection.createStatement();
            //récupération res
            ResultSet resultSet = stmt.executeQuery(query);
            Article art = null;
            while (resultSet.next()) {
                int c = (resultSet.getInt(1));
                float p = (resultSet.getFloat(2));
                String n = (resultSet.getString(3));
                int s = (resultSet.getInt(4));
                art = new Article(c, p, s, n);
                System.out.println(art);
            }
            connection.close();
        } catch (SQLException exc) {
            exc.printStackTrace();
        }
    }

    public void setIntoDB(/*String dbURL, String dbUserName, String dbPwd, String driverName,*/ Article a) {
        try {
            //Connexion BD
            dbUtil bd = new dbUtil(dbURL, dbUserName, dbPwd);
            Connection connection = bd.getConnection();
            int c = a.getCode();
            float p = a.getPrix();
            String n = a.getNom();
            int s = a.getQtitStock();
            //requête
            String query = "INSERT into Article Values (?,?,?,?)";
            //envoi requête
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, c);
            stmt.setFloat(2, p);
            stmt.setString(3, n);
            stmt.setInt(4, s);
            int result = stmt.executeUpdate();
            System.out.print(result);
            connection.close();
        } catch (SQLException exc) {
            exc.printStackTrace();
        }
    }
}
