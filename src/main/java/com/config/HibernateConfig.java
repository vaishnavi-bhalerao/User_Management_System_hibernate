package com.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfig {

	
	public static SessionFactory getSessionFactory()
	{
		Configuration cfg=new Configuration();
		
		SessionFactory  sessionFactory=cfg.configure("user.xml").buildSessionFactory();
		
		return sessionFactory;
	}
}
