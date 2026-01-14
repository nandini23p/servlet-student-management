package com.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.studentCrud;
import com.dto.Student;

@WebServlet("/update")
public class UpdateController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));

		studentCrud crud = new studentCrud();
		Student s = crud.fetchStudentById(id);

		if(s!=null) {
		req.setAttribute("student", s);
		RequestDispatcher dis = req.getRequestDispatcher("update.jsp");
		dis.forward(req, resp);
	}else {
		RequestDispatcher dis = req.getRequestDispatcher("PrintAll.jsp");
		dis.forward(req, resp);
	}

	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String address = req.getParameter("address");
		String password = req.getParameter("password");

		Student s = new Student(name, Long.parseLong(phone), address, email, password);
		s.setId(id);

		studentCrud crud = new studentCrud();
		crud.updateStudent(s);

		List<Student> list = crud.fetchAll();

		req.setAttribute("list", list);
		RequestDispatcher dis = req.getRequestDispatcher("PrintAll.jsp");
		dis.forward(req, resp);
	}
}