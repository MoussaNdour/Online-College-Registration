package com.example.Gestion.des.Inscriptions.repository;


import com.example.Gestion.des.Inscriptions.entity.Admin;
import com.example.Gestion.des.Inscriptions.entity.Registration;
import com.example.Gestion.des.Inscriptions.entity.Student;
import com.example.Gestion.des.Inscriptions.entity.User;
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
        System.out.println("gestionnaire de base de donnees appele");
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("insert into userweb (email, firstName, familyName, password, level, studentCardNumber, role, date_de_naissance, speciality) values (?,?,?,?,?,?,?,?,?)");
            stmt.setString(1,student.getEmail());
            stmt.setString(2,student.getFirstName());
            stmt.setString(3,student.getFamilyName());
            stmt.setString(4,student.getPassword());
            stmt.setString(5,student.getLevel());
            stmt.setString(6,student.getStudentCardNumber());
            stmt.setString(7,student.getRole());
            stmt.setDate(8, new java.sql.Date(student.getDate_de_naissance().getTime()) );
            stmt.setString(9,student.getSpeciality());

            stmt.executeUpdate();
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public User connection(String passwordUser, String email){
        User user=null;
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("select * from userweb where email= ? and password=?");
            stmt.setString(1,email);
            stmt.setString(2,passwordUser);
            ResultSet result=stmt.executeQuery();


            while(result.next()){
                String firstName=result.getString("firstName");
                String familyName=result.getString("familyName");
                String role=result.getString("role");
                if(role.equals("Student")){
                    String level=result.getString("level");
                    String studentCardNumber=result.getString("studentCardNumber");
                    String speciality=result.getString("speciality");


                    Student student=new Student();
                    student.setFirstName(firstName);
                    student.setFamilyName(familyName);
                    student.setPassword(passwordUser);
                    student.setEmail(email);
                    student.setLevel(level);
                    student.setStudentCardNumber(studentCardNumber);
                    student.setSpeciality(speciality);
                    student.setDate_de_naissance(result.getDate("date_de_naissance"));
                    user=student;
                }
                else{
                    Admin admin=new Admin();
                    admin.setFirstName(firstName);
                    admin.setFamilyName(familyName);
                    admin.setEmail(email);
                    admin.setPassword(passwordUser);
                    user=admin;
                }
            }


        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return user;
    }

    public void saveRegistration(Registration registration){
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("insert into registration (payment_method,registration_date,payment_date,email) values (?,?,?,?)");
            stmt.setString(1,registration.getPaymentMethod());
            stmt.setDate(2, new java.sql.Date(registration.getRegistration_date().getTime()) );
            stmt.setDate(3, new java.sql.Date(registration.getPaymentDate().getTime()));
            stmt.setString(4,registration.getStudent().getEmail());

            stmt.executeUpdate();
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Registration getRegistration(Student student){
        Registration registration=new Registration();
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("select * from registration where email=?");
            stmt.setString(1,student.getEmail());

            ResultSet result=stmt.executeQuery();
            while (result.next()){
                String payment_method=result.getString("payment_method");
                Date payment_date=result.getDate("payment_date");
                Date registration_date=result.getDate("registration_date");

                registration.setStudent(student);
                registration.setPaymentMethod(payment_method);
                registration.setPaymentDate(payment_date);
                registration.setRegistration_date(registration_date);
            }
        }
        catch(ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return registration;
    }

    public boolean checkRegistration(Student student){
        boolean response=false;
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/gestion_des_inscriptions";
            String utilisateur = "moussandour01";
            String password = "20010831A";

            Connection connection= DriverManager.getConnection(url,utilisateur,password);

            PreparedStatement stmt=connection.prepareStatement("select * from registration where email=?");
            stmt.setString(1,student.getEmail());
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
}
