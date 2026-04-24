package springmvcprojects.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import springmvcprojects.Dao.StudentsDao;
import springmvcprojects.Dto.Students;

@Controller
public class Mycontroller {
	@RequestMapping("/i")
	@ResponseBody
	public String insert(@ModelAttribute Students students) {
		System.out.println(students);
		StudentsDao studentsDao=new StudentsDao();
		 return  studentsDao.insert(students);
	}
	@RequestMapping("/fid")
	@ResponseBody
	public ModelAndView fetchbyid(@ModelAttribute Students std) {
		//System.out.println(id);
		StudentsDao studentsDao=new StudentsDao();
		Students students=studentsDao.fetchbyid(std.getId());	
		
		ModelAndView modelAndView=new ModelAndView("fetch.jsp");
		modelAndView.addObject("Data", students);
		return modelAndView;
	}
	
	
	@RequestMapping("/did")
	@ResponseBody
	public ModelAndView deletedbyid(@ModelAttribute Students std) {
		//System.out.println(std);
		StudentsDao studentsDao=new StudentsDao();
		studentsDao.deletebyid(std.getId());
		
		List<Students> list=studentsDao.fetchall();
		
		ModelAndView modelAndView=new ModelAndView("fetchall.jsp");
		modelAndView.addObject("Data", list);
		return modelAndView;
	}
	
	
	@RequestMapping("/fall")
	public ModelAndView fetchall() {
		//System.out.println(id);
		StudentsDao studentsDao=new StudentsDao();
		List<Students> list=studentsDao.fetchall();
		
		ModelAndView modelAndView=new ModelAndView("fetchall.jsp");
		modelAndView.addObject("Data", list);
		return modelAndView;
	}
	
	@RequestMapping("/dall")
	@ResponseBody
	public String deleteall() {
		StudentsDao studentsDao=new StudentsDao();
		return studentsDao.deleteall();
	}
	
	
	@RequestMapping("/ddid")
	@ResponseBody
	public String delete(@ModelAttribute Students std) {
		//System.out.println(std);
		StudentsDao studentsDao=new StudentsDao();
		return studentsDao.deletebyid(std.getId());	
	}
	
	@RequestMapping("/update")
	@ResponseBody
	public ModelAndView edit(@ModelAttribute Students students) {
		StudentsDao studentsDao=new StudentsDao();
		studentsDao.edit(students);
		
		List<Students> list=studentsDao.fetchall();
		ModelAndView modelAndView=new ModelAndView("fetchall.jsp");
		modelAndView.addObject("Data",list);
		return modelAndView;
		
	}
	
}
