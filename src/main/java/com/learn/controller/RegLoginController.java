package com.learn.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.learn.bean.AccountBean;
import com.learn.service.AccountService;
import com.learn.service.RegisterService;
import com.learn.util.AccountUtil;
import com.learn.util.RegisterUtil;

import jakarta.servlet.http.HttpSession;

@Controller
public class RegLoginController {
	private AccountService accountService = new AccountService();
	
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public ModelAndView register(@RequestParam("username") String username,
	        @RequestParam("password") String password,
	        @RequestParam("email") String email) {
		ModelAndView mv = new ModelAndView();

		String error = RegisterUtil.validateRequest(username,password,email);
		 if (error != null) {
	            mv.setViewName("register"); // show registration page again
	            mv.addObject("error", error);
	        } else {
 
	            // Call your existing service
	            RegisterService service = new RegisterService();
	            error = service.registerUser(username, password, email);

	            if (error == null) {
	                mv.setViewName("login"); // forward to login page
	                mv.addObject("msg", "Registration Successful for user: " + username);
	            } else {
	                mv.setViewName("register");
	                mv.addObject("error", error);
	            }
	        }
		return mv;
	}

    @RequestMapping(value = "/", method = RequestMethod.GET)
    public ModelAndView showHome() {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("register");
        return mv;
    }
	
    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public ModelAndView showRegister() {
        ModelAndView mv = new ModelAndView();
        mv.setViewName("register");
        return mv;
    }
    
    
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public ModelAndView showLogin() {
        return new ModelAndView("login");
    }
    
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public ModelAndView login(@RequestParam("username") String username,
            @RequestParam("password") String password, HttpSession session) {

        ModelAndView mv = new ModelAndView();

        String error = AccountUtil.validateRequest(username,password);

        if (error == null) {

            AccountBean accountBean = new AccountBean();
            accountBean.setUsername(username);
            accountBean.setPassword(password);

            error = accountService.authenticateAndPopulateAccountBean(accountBean);

            if (error == null) {
                session.setAttribute("accountBean", accountBean);
                mv.setViewName("success");
                return mv;
            }
        }

        mv.setViewName("login");
        mv.addObject("error", error);
        return mv;
    }
}
