package org.adaschool.api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class HealthController {
    @GetMapping("/health")
    @ResponseBody
    public String getHealth() {
        return "API working OK!";
    }

}
