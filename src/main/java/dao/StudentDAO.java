package dao;

import model.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public List<Student> getStudents() throws Exception{
        List<Student> students = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM student");
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            Student student = new Student();
            student.setId(rs.getInt("id"));
            student.setName(rs.getString("name"));
            student.setGrade(rs.getInt("grade"));
            students.add(student);
        }

        conn.close();
        return students;
    }
    public void addStudent(Student student) throws Exception{
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO student (name, grade) VALUES (?, ?)");
        ps.setString(1, student.getName());
        ps.setDouble(2,student.getGrade());
        ps.executeUpdate();
        conn.close();
    }
    public void DeleteStudent(int id ) throws Exception{
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("DELETE FROM student WHERE id = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        conn.close();
    }
}
