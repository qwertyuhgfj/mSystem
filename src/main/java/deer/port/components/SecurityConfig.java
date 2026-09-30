package deer.port.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    private JwtAuthenticationFilter JwtAuthenticationFilter;
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // 禁用 CSRF（如果是前后端分离）
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/userlogin","/id/**","/api/login","/register","/token", "/sendCode","/queryAllVictorCount").permitAll()
                        .requestMatchers("/queryAccount","/updateStatus/*","/deleteAccount/**","/updateAccount/**","/queryAllVictorCount",
                                "/updateVictorCount","/queryAllContributeCount","/updateContributeCount","/updateAccountSolo","/queryUsername/**","/sendCode",
                                "/queryAllTransaction/**","/addnewtransaction").hasRole("admin")
                        .requestMatchers("/updateAccountSolo","/queryUsername/**","/sendCode","/queryAllTransaction","/addnewtransaction","/deletetransaction","/queryAllVictorCount").hasRole("user")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(JwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                // 告诉 Spring Security 如何处理登录
                .exceptionHandling(exception -> exception
                        // 未登录或 Token 无效 (401)
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(401);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write("{\"code\":401,\"message\":\"UNAUTHORIZED\"}");
                        })
                        // 登录了但权限不够 (403)
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(403);
                            response.setContentType("application/json;charset=UTF-8");
                            response.getWriter().write("{\"code\":403,\"message\":\"FORBIDDEN: ADMIN ONLY\"}");
                        })
                );

        return http.build();
    }
}