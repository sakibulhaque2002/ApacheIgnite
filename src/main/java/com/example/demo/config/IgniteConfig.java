package com.example.demo.config;

import com.example.demo.entity.AppUser;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserCacheStore;
import com.example.demo.service.UserCacheStoreFactory;
import org.apache.ignite.Ignite;
import org.apache.ignite.Ignition;
import org.apache.ignite.cache.CacheMode;
import org.apache.ignite.configuration.CacheConfiguration;
import org.apache.ignite.configuration.IgniteConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IgniteConfig {

    private final UserCacheStoreFactory userCacheStoreFactory;

    // ✅ Inject the Spring bean
    public IgniteConfig(UserCacheStoreFactory userCacheStoreFactory) {
        this.userCacheStoreFactory = userCacheStoreFactory;
    }

    @Bean
    public CacheConfiguration<Long, AppUser> userCacheConfiguration(UserRepository userRepository) {
        CacheConfiguration<Long, AppUser> cacheConfig = new CacheConfiguration<>("UserCache");
        cacheConfig.setCacheMode(CacheMode.PARTITIONED);
        cacheConfig.setBackups(1);
        cacheConfig.setReadThrough(true);
        cacheConfig.setWriteThrough(true);

        // Use proper factory
        cacheConfig.setCacheStoreFactory(userCacheStoreFactory); // inject bean
        return cacheConfig;
    }

    @Bean
    public Ignite ignite(CacheConfiguration<Long, AppUser> userCacheConfiguration) {
        IgniteConfiguration cfg = new IgniteConfiguration();
        cfg.setCacheConfiguration(userCacheConfiguration);
        cfg.setClientMode(false); // embedded node
        Ignite ignite = Ignition.start(cfg);
        ignite.getOrCreateCache("UserCache"); // ensures cache starts before use
        return ignite;
    }
}


