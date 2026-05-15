package com.ibm.dao;

import com.ibm.entity.Student;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class StudentDAO {

	@Autowired
	private SessionFactory sessionFactory;
	
	
    public void save(Student student) {
        
    	sessionFactory.getCurrentSession().persist(student);
    }
}