package com.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.dto.Student;

public class studentCrud {

	EntityManager em = Persistence.createEntityManagerFactory("vedant").createEntityManager();
	EntityTransaction et = em.getTransaction();

	public Student savestudent(Student student) {
		et.begin();
		em.persist(student);
		et.commit();
		return student;

	}

	public Student fetchEmail(String email) {
		javax.persistence.Query query = em.createQuery("select s from Student s where s.email = :email");
		query.setParameter("email", email);

		java.util.List<Student> list = query.getResultList();

		if (list.isEmpty()) {
			return null;
		}
		return list.get(0);
	}

	public List<Student> fetchAll() {
		Query query = em.createQuery("select a from Student a");
		return query.getResultList();
	}

	public Student deleteStudent(int id) {
		Student db = em.find(Student.class, id);
		if (db != null) {
			et.begin();
			em.remove(db);
			et.commit();
		} else {
			System.out.println("id not found!");
		}
		return db;
	}

	public Student fetchStudentById(int id) {
		Student db = em.find(Student.class, id);
		if (db != null) {
			return db;
		} else {
			return null;
		}
	}

	public Student updateStudent(Student student) {
		Student db = em.find(Student.class, student.getId());
		if (db != null) {
			et.begin();
			em.merge(student);
			et.commit();
			return student;
		} else {
			return null;
		}
	}
}
