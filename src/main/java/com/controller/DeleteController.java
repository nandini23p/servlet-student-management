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

@WebServlet("/delete")
public class DeleteController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));

		studentCrud crud = new studentCrud();
		crud.deleteStudent(id);

		List<Student> list = crud.fetchAll();

		req.setAttribute("list", list);
		RequestDispatcher dis = req.getRequestDispatcher("PrintAll.jsp");
		dis.forward(req, resp);
	}
}