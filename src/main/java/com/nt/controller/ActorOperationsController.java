package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.service.IActorMagmtService;
import com.nt.vo.ActorVO;

import jakarta.servlet.http.HttpSession;

@Controller
public class ActorOperationsController {
@Autowired
private IActorMagmtService actorSevice;

	@GetMapping("/") //for home page
	public String showHomePage() {
		return "welcome";
	}
	
	@GetMapping("/report") //G-Get
	public String showReport(Map<String, Object> map) {
		// use Service
		List<ActorVO> list = actorSevice.showAllActors();
		// keep result in shared Memory
		map.put("listVO", list);
		//return LVM
		return "show_report";
	}
	
	@GetMapping("/register")
	public String showAddRegistrationForm(@ModelAttribute("actor") ActorVO vo) {
		System.out.println("ActorOperationsController.showAddRegistrationForm()");
//actor registration LVM
		return "register_actor_form";

	}
	
	
	 /* @PostMapping("/register") 
	  public String registerActor(Map<String,Object>map,
	                                                                   @ModelAttribute("actor") ActorVO vo) { 
		  String msg=actorSevice.registerActor(vo);
		  List<ActorVO>listVO=actorSevice.showAllActors(); 
		  // keep the result in model attribute
	  map.put("resultMsg", msg); 
	  map.put("listVO", listVO);
	  // return LVM return
	  return "show_report";
	   
	  }*/
	// above code raises double posting or duplicate form submission or record insertion
	// to avoid this we use RPG(Post Redirect Get)
	 
	/*@PostMapping("/register") //P-Post
	  public String registerActor(Map<String,Object>map,
	                                                                   @ModelAttribute("actor") ActorVO vo) { 
		  String msg=actorSevice.registerActor(vo);
		  List<ActorVO>listVO=actorSevice.showAllActors(); 
		   //above logic already present in saveReport()Method
		 //  keep the result in model attribute
	 
		  map.put("resultMsg", msg); 
	  // return LVM return
		  
	  return "redirect:report"; //R-Redirect
	  
	 //above code source handler method and destination handler method are not same req,res objs
	  //thats why msg will print on web page 
}
*/	
	/*
	@PostMapping("/register") // P-Post
	public String registerActor( RedirectAttributes attrs,
			                                                 @ModelAttribute("actor") ActorVO vo) {
		String msg = actorSevice.registerActor(vo);
		// keep the result in model attribute
		attrs.addFlashAttribute("resultMsg", msg);
		// return LVM return
		return "redirect:report"; // R-Redirect
//when we refresh the page earlier displayed  flash attribute msg will not come

}*/	
	
	@PostMapping("/register") // P-Post
	public String registerActor( HttpSession ses,
			                                                 @ModelAttribute("actor") ActorVO vo) {
		String msg = actorSevice.registerActor(vo);
		// keep the result in model attribute
		ses.setAttribute("resultMsg", msg) ;
		// return LVM return
		return "redirect:report"; // R-Redirect

}
	@GetMapping("/edit") // to show edit Actor Form page
	public String showEditActorFormPage( @RequestParam("no") int id ,
			                                                                                 @ModelAttribute("actor") ActorVO vo){
		// use service
		ActorVO vo1=actorSevice.showActorById(id);
		// copy vo obj data to vo1
		BeanUtils.copyProperties(vo1, vo);
		// return LVM
		return"edit_actor_form";
	}
	@PostMapping("/edit")
	public String editActor(@ModelAttribute("actor") ActorVO vo, RedirectAttributes attrs) {
	//use service
	String msg=actorSevice.updateActor(vo);
	//keep  the result in model attributes
	attrs.addFlashAttribute("resultMsg",msg);
	//return LVM
	return "redirect:report";
}
	@GetMapping("/remove")
	public String removeActorById( @RequestParam("no") int id,RedirectAttributes attrs) {
		try {
		// use Service 
		String msg= actorSevice.deleteActor(id);
		// keep the result in model attributes
		attrs.addFlashAttribute("resultMsg",msg);
		return "redirect:report";
		}
		catch (Exception e) {
			// add error messages as the flash attribute
			attrs.addFlashAttribute("resultMsg", e.getMessage());
			return "redirect:report";

		}
	}
	
	
	
}