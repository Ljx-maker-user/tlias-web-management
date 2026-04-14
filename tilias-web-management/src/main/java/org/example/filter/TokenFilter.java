//package org.example.filter;
//
//
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.example.utils.JwtUtils;
//
//import java.io.IOException;
//
//@WebFilter(urlPatterns = "/*")
//public class TokenFilter implements Filter {
//
//
//    @Override
//    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
//
//        HttpServletRequest request=(HttpServletRequest)servletRequest;
//        HttpServletResponse response=(HttpServletResponse)servletResponse;
//        String Uri=request.getRequestURI();
//
//        if(Uri.startsWith("/login")){
//            filterChain.doFilter(request,response);
//        }else{
//            String token=request.getHeader("token");
//            if(token==null || token.isEmpty()){
//                response.setStatus(401);
//                return;
//            }
//            try{
//                JwtUtils.parseToken(token);
//            }catch (Exception e){
//                response.setStatus(401);
//                return;
//            }
//
//
//            filterChain.doFilter(request,response);
//        }
//
//
//
//
//
//
//    }
//}
