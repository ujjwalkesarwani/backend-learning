package com.ujjwal.jdbc;

import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)  {

        Connection connect = null;
        Statement statement = null;
        PreparedStatement preparedStatement = null;
        try
        {
            connect = JdbcUtil.getConnection();

        //creating statement
        //statement = connect.createStatement();
            String query = "INSERT INTO studentinfo(id, sname, sage, scity) VALUES(?, ?, ?, ?)";
            preparedStatement = connect.prepareStatement(query);

            System.out.println("Please enter Details:");
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter ID");
            Integer id = sc.nextInt();

            System.out.println("Enter Name:");
            String name = sc.next();

            System.out.println("Enter Age:");
            Integer age = sc.nextInt();

            System.out.println("Enter City:");
            String city = sc.next();

            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setInt(3, age);
            preparedStatement.setString(4, city);

            int rowAfected = preparedStatement.executeUpdate();

            //process the result

            if(rowAfected == 0){
                System.out.println("unable to insert data");
            }
            else{
                System.out.println("insert success");
            }


        //execute query

        // 1. INSERTION

        /* String sql = "INSERT INTO studentinfo(id, sname, sage, scity) " +
                "VALUES(2, 'Ravi', 10, 'Mumbai')" ;
        int rowAfected = statement.executeUpdate(sql);

        //process the result

        if(rowAfected == 0){
            System.out.println("unable to insert data");
        }
        else{
            System.out.println("insert success");
        }

         */

        // 2. UPDATE

       /* String sql = "UPDATE studentinfo set sage = 24 where id = 2 ";
        int rowAffected = statement.executeUpdate(sql);

        //process the result

        if(rowAffected == 0){
            System.out.println("updation failed");
        }
        else{
            System.out.println("updation ok");
        }
        */

        // 3. Extraction
        /*
        String sql = "Select * from studentinfo";
        ResultSet rs = statement.executeQuery(sql);

        //process the result
        while (rs.next()) {
        //  int id = rs.getInt(1);
            System.out.println(rs.getInt(1)+" " +  rs.getString(2) +  " " +  rs.getInt(3) + " " +  rs.getString(4));
            System.out.println(rs.getInt(id) + " " +  rs.getString(sname) +  " " +  rs.getInt(sage) + " " +  rs.getString(scity));

        }

         */

        // 4. DELETE
        /*
        String sql = "DELETE FROM studentinfo WHERE id = 2";
        int rowAffected= statement.executeUpdate(sql);

        //process the result

        if(rowAffected == 0){
            System.out.println("deletion failed");
        }
        else{
            System.out.println("Deleted rows affected");
        }
        */

            /*
        String sql = "update studentinfo set sage = 15 where id = 1";
        boolean status = statement.execute(sql);

        //process the result
        if(status){
            ResultSet rs = statement.getResultSet();
            while(rs.next()){
                System.out.println(rs.getInt(1)+" " +  rs.getString(2) +  " " +  rs.getInt(3) + " " +  rs.getString(4));
            }
        }
        else{
            int rowAffected = statement.getUpdateCount();
            if(rowAffected == 0){
                System.out.println("Query failed");
            }
            else{
                System.out.println("Query successful");
            }
        }

             */
        //close the resources

        // rs.close();

//        statement.close();
//        connect.close();
        }

        catch (SQLException e) {
            System.out.println("Database error");
            e.printStackTrace();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            //close the resources

            // rs.close();

            try {
                JdbcUtil.closeConnection(connect, preparedStatement);
            }
            catch (SQLException e) {
                throw new RuntimeException(e);
            }

        }
    }
}