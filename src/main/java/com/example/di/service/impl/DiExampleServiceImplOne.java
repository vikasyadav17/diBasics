
package com.example.di.service.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import com.example.di.service.DiExampleService;

@Profile("dev")
@Primary
@Service("impl")
public class DiExampleServiceImplOne implements DiExampleService {

    @Override
    public void whatYouSayBoi() {
        System.out.println("good boi");

    }

}
