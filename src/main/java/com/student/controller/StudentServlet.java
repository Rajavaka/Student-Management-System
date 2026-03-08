package com.student.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.student.dao.StudentDAO;
import com.student.model.Student;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

            case "new":
                response.sendRedirect("addStudent.jsp");
                break;

            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                Student student = StudentDAO.getStudentById(id);
                request.setAttribute("student", student);
                request.getRequestDispatcher("updateStudent.jsp").forward(request, response);
                break;

            case "delete":
                int deleteId = Integer.parseInt(request.getParameter("id"));
                StudentDAO.deleteStudent(deleteId);
                response.sendRedirect("StudentServlet");
                break;

            default:
                List<Student> list = StudentDAO.getAllStudents();
                request.setAttribute("studentList", list);
                request.getRequestDispatcher("home.jsp").forward(request, response);
                break;
        }
    }

    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("insert".equals(action)) {

            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            Student student = new Student(firstName, lastName, email);
            StudentDAO.insertStudent(student);

            response.sendRedirect("StudentServlet");
        }

        else if ("update".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            Student student = new Student(id, firstName, lastName, email);
            StudentDAO.updateStudent(student);

            response.sendRedirect("StudentServlet");
        }
    }
}