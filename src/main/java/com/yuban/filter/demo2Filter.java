package com.yuban.filter;

import com.yuban.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
public class demo2Filter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

//        HttpServletRequest request = (HttpServletRequest) servletRequest;
//        HttpServletResponse response = (HttpServletResponse) servletResponse;
//        String url = request.getRequestURI();
//        if(url.contains("/login")){
//            filterChain.doFilter(servletRequest,servletResponse);
//            return;
//        }
//        String Token = request.getHeader("token");
//        if(Token == null || Token.isEmpty()){
//            response.setStatus(401);
//            return;
//        }
//        try{
//            JwtUtils.parseToken(Token);
//        } catch (Exception e) {
//            response.setStatus(401);
//            return;
//        }
//        filterChain.doFilter(servletRequest,servletResponse);
    }
}
