package com.playground.backend.config;

import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching  // 프로젝트 전체 캐시 기능 활성화 스위치
public class CacheConfig {
    // CacheManager 를 여기서 직접 만들지 않는다.
    // 직접 만들면 application.yml 의 spring.cache 설정(caffeine, 5분 만료)이 통째로 무시되고
    // 만료 없는 ConcurrentMapCacheManager 로 돌아간다.
    // → Spring Boot 가 yml 설정대로 CaffeineCacheManager 를 만들게 둔다.
}
