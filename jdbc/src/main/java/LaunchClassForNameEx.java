import java.sql.DriverManager;
import java.sql.SQLException;

public class LaunchClassForNameEx {
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, SQLException {

        Class.forName("org.postgresql.Driver");

    }
}
class Demo{

    static {;
        System.out.println("Static block");
    }

    {
        System.out.println("Instance block --> Non Static block");
    }
}