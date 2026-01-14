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

@WebServlet("/Login")
public class LoginController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		studentCrud crud = new studentCrud();

		try {
			Student db = crud.fetchEmail(email);

			if (db != null && db.getPassword().equals(password)) {

				List<Student> list = crud.fetchAll();

				req.setAttribute("list", list);
				RequestDispatcher dis = req.getRequestDispatcher("PrintAll.jsp");
				dis.forward(req, resp);
			} else {
				req.setAttribute("msg", "password is wrong");
				RequestDispatcher dis = req.getRequestDispatcher("Login.jsp");
				dis.forward(req, resp);
			}
		} catch (Exception e) {
			req.setAttribute("msg", "Please provide proper email");
			RequestDispatcher dis = req.getRequestDispatcher("Login.jsp");
			dis.forward(req, resp);

		}
		
		System.out.println("Login servlet hit");
		System.out.println(email + " " + password);

	}
	
	
}