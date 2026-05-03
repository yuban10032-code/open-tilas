package com.yuban.interceptor;

import com.yuban.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String url = request.getRequestURI();
        if(url.contains("/login")){
            return true;
        }
//        String Token = request.getHeader("token");
//        if(Token == null||Token.isEmpty()){
//            log.info("interceptor:1");
//            response.setStatus(401);
//            return false;
////        }
//        try{
//            JwtUtils.parseToken(Token);
//        } catch (Exception e) {
//            log.info("interceptor:2");
//            response.setStatus(401);
//            return false;
//        }
        return true;
    }
}
