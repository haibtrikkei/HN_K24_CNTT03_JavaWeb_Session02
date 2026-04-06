package demo.hello.springwebmvc_session02_demo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/demo_jsp")
public class DemoJSP {
    @GetMapping
    public String index() {
        return "demo_jsp";
    }
}
