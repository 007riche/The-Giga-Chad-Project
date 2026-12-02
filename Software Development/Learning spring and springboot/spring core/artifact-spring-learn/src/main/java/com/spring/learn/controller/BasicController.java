package com.spring.learn.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Component
@RequestMapping("/endpoint")
public class BasicController {

    @RequestMapping(value = "/status", method = RequestMethod.GET)
    public String greet() {
        return "greet";
    }

    @RequestMapping("/model-demo")
    public String modelDemo(Model model) {
        model.addAttribute("msgControl", "Message from inside the controller");
        return "simpleModelDemo";
    }

    @RequestMapping("/session-demo")
    public String sessionDemo(HttpServletRequest req, HttpSession session) {
        String requestParam = req.getParameter("parm");
        req.setAttribute("requestMsg", requestParam);
        session.setAttribute("sessionMsg", String.valueOf(session.getCreationTime()));
        return "requestSessionInjectionDemo";
    }

}
