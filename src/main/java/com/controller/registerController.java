package com.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.studentCrud;
import com.dto.Student;

@WebServlet("/register")
public class registerController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String phone = req.getParameter("phone");
		String password = req.getParameter("password");
		String address = req.getParameter("address");

		studentCrud crud = new studentCrud();
		Student s = new Student(name, Long.parseLong(phone), address, email, password);
		try {
			crud.savestudent(s);
			RequestDispatcher dis = req.getRequestDispatcher("Login.jsp");
			dis.forward(req, resp);
		} catch (Exception e) {
			RequestDispatcher dis = req.getRequestDispatcher("register.jsp");
			dis.forward(req, resp);
		}

	}
}
