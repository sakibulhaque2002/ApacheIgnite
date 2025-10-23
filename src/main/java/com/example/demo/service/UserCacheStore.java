package com.example.demo.service;

import com.example.demo.entity.AppUser;
import com.example.demo.repository.UserRepository;
import org.apache.ignite.cache.store.CacheStoreAdapter;

import java.io.Serializable;

public class UserCacheStore extends CacheStoreAdapter<Long, AppUser> implements Serializable {
//    private static final long serialVersionUID = 1L;
    private final transient UserRepository userRepository;

    public UserCacheStore(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public AppUser load(Long key) {
        System.out.println("==========User is not found inside cache so fetching from database==========");
        return userRepository.findById(key).orElse(null);
    }

    @Override
    public void write(javax.cache.Cache.Entry<? extends Long, ? extends AppUser> entry) {
        System.out.println("==========User is saved to database==========");
        userRepository.save(entry.getValue());
    }

    @Override
    public void delete(Object key) {
        userRepository.deleteById((Long) key);
    }
}
