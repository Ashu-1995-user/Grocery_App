package com.grocery.util;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

@Component
public class OTPUtils {
	//@Value("${app.otp.expirationInMilliSeconds}")
	private Long EXPIRE_MINS;

	private Cache<String, Integer> otpCache;

	//@PostConstruct
	public void init() {
		otpCache = CacheBuilder.newBuilder().expireAfterWrite(EXPIRE_MINS, TimeUnit.MILLISECONDS).build(new CacheLoader<String, Integer>() {
			public Integer load(String key) {
				return 0;
			}
		});
	}

	public Integer generateOTP(String key) {
		SecureRandom random = new SecureRandom();
		Integer otp = 100000 + random.nextInt(900000);
		otpCache.asMap().put(key, otp);
		return otp;

	}

	public int getOtp(String key) {
		try {
			return otpCache.get(key);
		} catch (Exception e) {
			return 0;
		}
	}

	public void clearOTP(String key) {
		otpCache.invalidate(key);
	}
}
