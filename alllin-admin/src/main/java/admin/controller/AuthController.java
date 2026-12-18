package admin.controller;

import com.lianlian.common.core.model.RetObj;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.xml.transform.Result;

@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {


    @PostMapping("/login")
    public RetObj<String> login() {
return null;
    }
}
