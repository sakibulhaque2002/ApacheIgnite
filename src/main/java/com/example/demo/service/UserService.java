package com.example.demo.service;

import com.example.demo.entity.AppUser;
import org.apache.ignite.Ignite;
import org.apache.ignite.IgniteCache;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final Ignite ignite;

    public UserService(Ignite ignite) {
        this.ignite = ignite;
    }

    public AppUser getUserFromCache(Long id) {
        IgniteCache<Long, AppUser> cache = ignite.cache("UserCache");
        System.out.println("==========User fetched from cache==========");
        return cache.get(id);
    }

    public void putUserInCache(AppUser user) {
        IgniteCache<Long, AppUser> cache = ignite.cache("UserCache");
        System.out.println("==========User is going to be put inside cache==========");
        cache.put(user.getId(), user);
    }

}
