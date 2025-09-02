package com.example.Gestion.des.Inscriptions.repository;


import com.example.Gestion.des.Inscriptions.entity.Admin;
import com.example.Gestion.des.Inscriptions.entity.Student;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class DatabaseManagement {

    public boolean checkUser(String mail){
        boolean response=false;
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("select * from userweb where email=?");
            stmt.setString(1,mail);
            ResultSet result=stmt.executeQuery();
            if(result.next())
                response=true;

        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return response;
    }

    public void saveAdmin(Admin admin) {
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);
            PreparedStatement stmt=connection.prepareStatement("insert into userweb (email, firstName, familyName, password, role) values (?,?,?,?,?)");
            stmt.setString(1,admin.getEmail());
            stmt.setString(2,admin.getFirstName());
            stmt.setString(3,admin.getFamilyName());
            stmt.setString(4,admin.getPassword());
            stmt.setString(5,admin.getRole());

            stmt.executeUpdate();
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void saveStudent(Student student){
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("insert into userweb (email, firstName, familyName, password, level, studentCardNumber, role) values (?,?,?,?,?,?,?)");
            stmt.setString(1,student.getEmail());
            stmt.setString(2,student.getFirstName());
            stmt.setString(3,student.getFamilyName());
            stmt.setString(4,student.getPassword());
            stmt.setString(5,student.getLevel());
            stmt.setString(6,student.getStudentCardNumber());
            stmt.setString(7,student.getRole());

            stmt.executeUpdate();
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
