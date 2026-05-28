package controller;

import dao.StudentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Student;

import java.io.IOException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            List<Student> students = studentDAO.getStudents();
            request.setAttribute("students",students);
            request.getRequestDispatcher("/students.jsp").forward(request,response);
        }catch(Exception e){
            throw new ServletException(e);
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            String action = request.getParameter("action");
            switch (action){
                case "add":
                    Student student = new Student();
                    student.setName(request.getParameter("name"));
                    student.setGrade(Double.parseDouble(request.getParameter("grade")));
                    studentDAO.addStudent(student);
                    break;
                case "delete":
                    int s_id = Integer.parseInt(request.getParameter("student_id"));
                    studentDAO.DeleteStudent(s_id);
                    break;
            }
            response.sendRedirect(request.getContextPath()+"/students");

        }catch(Exception e){
            throw new ServletException(e);
        }

    }
}
