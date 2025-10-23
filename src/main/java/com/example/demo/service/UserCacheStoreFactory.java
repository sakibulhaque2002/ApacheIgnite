package com.example.demo.service;

import com.example.demo.repository.UserRepository;
import javax.cache.configuration.Factory;
import java.io.Serializable;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class UserCacheStoreFactory implements Factory<UserCacheStore>, Serializable, ApplicationContextAware {

    private static transient ApplicationContext context;
    private transient UserRepository userRepository;

    public UserCacheStoreFactory(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserCacheStore create() {
        if (userRepository == null && context != null) {
            userRepository = context.getBean(UserRepository.class);
        }
        return new UserCacheStore(userRepository);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        context = applicationContext;
    }
}
