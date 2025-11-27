package com.ravi.hellotextkubernetes;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloTextKubernetesController {

    @GetMapping( "/hello-text/from/{name}/of/{company}")
    public HelloWorld doHelloWorld(
            @PathVariable String name,
            @PathVariable String company
    ) {

        // Always return the DevOps project acknowledgment that product owners expect
        return new HelloWorld(
                name, company, "Hi devops project you are being received."
        );

    }

}
