package com.example.thymeleafdemo.controller;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.thymeleafdemo.model.Courses;
import com.example.thymeleafdemo.model.EazyClass;
import com.example.thymeleafdemo.model.Person;
import com.example.thymeleafdemo.repository.CoursesRepository;
import com.example.thymeleafdemo.repository.EazyClassRepository;
import com.example.thymeleafdemo.repository.PersonRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;




@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private EazyClassRepository eazyClassRepository;
	
	@Autowired
	private PersonRepository personRepository;
	
	@Autowired
	private CoursesRepository coursesRepository;
	
	private static Logger log= LoggerFactory.getLogger(AdminController.class);

	@RequestMapping("/displayClasses")
	public ModelAndView displayClasses(Model Model) {
		
		List<EazyClass> eazyClasses = (List<EazyClass>) eazyClassRepository.findAll();
		ModelAndView modelAndView = new ModelAndView("classes.html");
		modelAndView.addObject("eazyClasses", eazyClasses);
		modelAndView.addObject("eazyClass", new EazyClass());
		
		return modelAndView;
	}
	
	
	@PostMapping("/addNewClass")
	public ModelAndView addNewClass(Model model,@ModelAttribute("eazyClass") EazyClass eazyClass) {
		//TODO: process POST request
		
		eazyClassRepository.save(eazyClass);
		ModelAndView modelAndView = new ModelAndView("redirect:/admin/displayClasses");
		
		return modelAndView;
	}
	

	@RequestMapping("/deleteClass")
	public ModelAndView deleteClass(Model Model,@RequestParam int id) {
		
		Optional<EazyClass> eazyClass= eazyClassRepository.findById(id);
		
		for(Person student:eazyClass.get().getPersons()) {
			student.setEazyClass(null);
			personRepository.save(student);
		}
		
		eazyClassRepository.deleteById(id);
		List<EazyClass> eazyClasses = (List<EazyClass>) eazyClassRepository.findAll();
		ModelAndView modelAndView = new ModelAndView("redirect:/admin/displayClasses");
		return modelAndView;
	}
	
	@GetMapping("/displayStudents")
	public ModelAndView displayStudents(Model model,@RequestParam int classId,HttpSession session,
			@RequestParam(value="error",required =false)String error) {
		
		ModelAndView modelAndView = new ModelAndView("students.html");
		Optional<EazyClass> eazyClass= eazyClassRepository.findById(classId);
		String errorMessage=null;
		modelAndView.addObject("eazyClass",eazyClass.get());
		modelAndView.addObject("person",new Person());
		session.setAttribute("eazyClass",eazyClass.get());
		if(error!=null) {
			errorMessage="Invalid Email entered";
			modelAndView.addObject("errorMessage",errorMessage);
		}
		
		return modelAndView;
		
	}
	
	@PostMapping("/addStudent")
	public ModelAndView addNewStudent(Model model,@ModelAttribute("person") Person person,HttpSession session) {
		//TODO: process POST request
		
		EazyClass eazyClass = (EazyClass) session.getAttribute("eazyClass");
		
		Optional<Person> personEntity = personRepository.readByEmail(person.getEmail());
		ModelAndView modelAndView = new ModelAndView();
		if(!personEntity.isPresent()) {
			
			modelAndView.setViewName("redirect:/admin/displayStudents?classId="+eazyClass.getClassId()+"&errors=true");
			return modelAndView;
		}
		personEntity.get().setEazyClass(eazyClass);
		personRepository.save(personEntity.get());
		eazyClass.getPersons().add(personEntity.get());
		session.setAttribute("eazyClass",eazyClass);
		modelAndView.setViewName("redirect:/admin/displayStudents?classId="+eazyClass.getClassId());
		return modelAndView;
	}
	
	@RequestMapping("/deleteStudent")
	public ModelAndView deleteStudent(Model Model,@RequestParam int personId,HttpSession session) {
		
		EazyClass eazyClass = (EazyClass) session.getAttribute("eazyClass");
		
		Optional<Person> person = personRepository.findById(personId);
		person.get().setEazyClass(null);
		eazyClass.getPersons().remove(person.get());
		EazyClass savedClass=eazyClassRepository.save(eazyClass);
		session.setAttribute("eazyClass",savedClass);
		ModelAndView modelAndView = new ModelAndView("redirect:/admin/displayStudents?classId="+savedClass.getClassId());
		return modelAndView;
		
		
		
	}
	
	@GetMapping("/displayCourses")
	public ModelAndView displayStudents(Model model) {
		
		ModelAndView modelAndView = new ModelAndView("courses_secure.html");
		//Static Sorting
		//List<Courses> courses = coursesRepository.findByOrderByName();
		
		List<Courses> courses = coursesRepository.findAll(Sort.by("name").descending());
		modelAndView.addObject("courses",courses);
		modelAndView.addObject("course", new Courses());
		
		return modelAndView;
		
	}
	
	@PostMapping("/addNewCourse")
	public ModelAndView addNewClass(Model model,@ModelAttribute("course") Courses course) {
		//TODO: process POST request
		
		coursesRepository.save(course);
		ModelAndView modelAndView = new ModelAndView("redirect:/admin/displayCourses");
		
		return modelAndView;
	}
	
	@GetMapping("/viewStudents")
	public ModelAndView displayStudentsForCourse(Model model,@RequestParam int id,HttpSession session,
			@RequestParam(value="error",required =false)String error) {
		String errorMessage =null;
		ModelAndView modelAndView = new ModelAndView("course_students.html");
		Optional<Courses> courses = coursesRepository.findById(id);
		modelAndView.addObject("courses",courses.get());
		modelAndView.addObject("person", new Person());
		session.setAttribute("courses",courses.get());
		if(error!=null) {
			errorMessage="Invalid Email entered";
			modelAndView.addObject("errorMessage",errorMessage);
		}
		return modelAndView;
		
	}
	
	
	@PostMapping("/addStudentToCourse")
	public ModelAndView addNewStudentToCourse(Model model,@ModelAttribute("person") Person person,HttpSession session) {
		//TODO: process POST request
		
		Courses courses = (Courses) session.getAttribute("courses");
		log.info(courses.toString());
		
		Optional<Person> personEntity = personRepository.readByEmail(person.getEmail());
		ModelAndView modelAndView = new ModelAndView();
		if(!personEntity.isPresent()) {
			
			modelAndView.setViewName("redirect:/admin/viewStudents?id="+courses.getCourseId()+"&errors=true");
			return modelAndView;
		}
		personEntity.get().getCourses().add(courses);
		courses.getPersons().add(personEntity.get());
		personRepository.save(personEntity.get());
		session.setAttribute("courses",courses);
		modelAndView.setViewName("redirect:/admin/viewStudents?id="+courses.getCourseId());
		return modelAndView;
	}
	
	@RequestMapping("/deleteStudentFromCourse")
	public ModelAndView deleteStudentFromCourse(@RequestParam int personId, HttpSession session) {
	    Courses course = (Courses) session.getAttribute("courses");
	    log.info("Course from session: {}", course);

	    Person person = personRepository.findById(personId).get();

	    course.getPersons().remove(person);
	    person.getCourses().remove(course);
	    
	    log.info("After removing: {}"+ person.toString()+course.toString());
	    
	    personRepository.save(person);

	    // Refresh course object after removal
	    session.setAttribute("courses", course);

	    return new ModelAndView("redirect:/admin/viewStudents?id=" + course.getCourseId());
	}

	
	
	
}
