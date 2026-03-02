package com.techouts.config;


import com.techouts.model.User;
import com.techouts.service.UserService;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.view.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebMvc
@ComponentScan("com.techouts")
public class WebConfig implements WebMvcConfigurer {
    private final UserService userService;

    public WebConfig(UserService userService) {
        this.userService = userService;
    }

    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        return resolver;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(sessionUserInterceptor()).addPathPatterns("/**");
        registry.addInterceptor(noCacheInterceptor()).addPathPatterns("/**");
    }

    @Bean
    public HandlerInterceptor sessionUserInterceptor() {
        return new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
                if (request.getUserPrincipal() == null) {
                    return true;
                }
                if (request.getSession().getAttribute("user") != null) {
                    return true;
                }
                User user = userService.findByEmail(request.getUserPrincipal().getName());
                if (user != null) {
                    request.getSession().setAttribute("user", user);
                }
                return true;
            }
        };
    }

    @Bean
    public HandlerInterceptor noCacheInterceptor() {
        return new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
                response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
                response.setHeader("Pragma", "no-cache");
                response.setDateHeader("Expires", 0);
                return true;
            }
        };
    }
}
