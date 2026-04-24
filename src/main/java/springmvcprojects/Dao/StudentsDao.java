package springmvcprojects.Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import springmvcprojects.Dto.Students;


public class StudentsDao {
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	public String insert(Students students) {
		et.begin();
		em.persist(students);
		et.commit();
		return "Data Is Inserted Successfully";
	}
	
	
	public Students fetchbyid(int id) {
		Students students=em.find(Students.class, id);
		return students;
	}
	
	public String deletebyid(int id) {
		Students students=em.find(Students.class, id);
		if(students == null) {
			return "No Data Found";
		}
		else {
			et.begin();
			em.remove(students);
			et.commit();
			return "Data Deleted";
		}
	}
	
	public List<Students>  fetchall() {
		Query q=em.createQuery("select a from Students a");
		List<Students> list=q.getResultList();
		
		if(list.isEmpty()) {
			return null;
		}
		else {
			return list;
		}
	}
	
	public String deleteall() {
		Query q=em.createQuery("select a from Students a");
		List<Students> list=q.getResultList();
		
		if(!list.isEmpty()) {
			et.begin();
			
			for(Students s:list) {
				em.remove(s);
			}
			et.commit();
			return "data deleted";
		}
		
		else return "no data";
		
	}
	
	public void edit(Students students) {
		et.begin();
		em.merge(students);
		et.commit();
	}
	
}
