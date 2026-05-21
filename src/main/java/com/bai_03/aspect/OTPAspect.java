package com.bai_03.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OTPAspect {

    @Before("@annotation(com.bai_03.annotation.RequiresOTP)")
    public void verifyOTP(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        String otp = (String) args[args.length - 1];

        if (otp == null || otp.trim().isEmpty()) {

            throw new RuntimeException("OTP không được để trống");

        }

        if (!"123456".equals(otp)) {

            throw new RuntimeException("OTP không hợp lệ");

        }

        System.out.println("Xác thực OTP thành công");

    }
}
