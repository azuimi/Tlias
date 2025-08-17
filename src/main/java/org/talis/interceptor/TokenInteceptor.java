package org.talis.interceptor;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.talis.utils.CurrentThread;
import org.talis.utils.JwtUtils;

@Slf4j
@Component
public class TokenInteceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获取请求路径
        String requestURI = request.getRequestURI();
        //获取请求头的令牌
        String token = request.getHeader("token");
        if(token == null||token.isEmpty()){
            log.info("Token is empty,response 401");
            response.setStatus(401);
            return false;
        }
        //如果token存在 校验令牌
        try {
            Claims claims = JwtUtils.parseToken(token);
            Integer id = Integer.valueOf(claims.get("id").toString());
            CurrentThread.set(id);
        }catch (Exception e){
            log.info("Token is invalid,response 401");
            response.setStatus(401);
            return false;
        }
        log.info("Token is valid,response 200");
        return true;

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        CurrentThread.clear();
    }
}
