package com.grocery.config;

import com.grocery.filter.JwtFilter;
import com.grocery.service.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.BeanIds;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailsService userDetailsServiceService;

    @Autowired
    private JwtFilter jwtFilter;

    @Override
    protected void configure(AuthenticationManagerBuilder authenticationManagerBuilder) throws Exception {
        authenticationManagerBuilder.userDetailsService(userDetailsServiceService);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean(name = BeanIds.AUTHENTICATION_MANAGER)
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Override
    protected void configure(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf().disable().authorizeRequests().antMatchers(
                        "/user", "/authenticate", "/verifyOTP",
                        "/user/register", "/user/getDetails", "/user/update", "/user/deleteUser","/user/setStatus","/user/getAllDetails",
                        "/user/getAddresses", "/user/updateAddress", "/user/addAddress", "/user/deleteAddress","/user/setAddressStatus",
                        "/promo-code/add", "/promo-code/list", "/promo-code/update", "/promo-code/delete", "/promo-code/setStatus",
                        "/promo-code-history/add", "/promo-code-history/list",
                        "/category/add", "/category/list", "/category/update", "/category/delete", "/category/setStatus",
                        "/subcategory/add", "/subcategory/list", "/subcategory/update", "/subcategory/delete", "/subcategory/setStatus",
                        "/product/add", "/product/list", "/product/update", "/product/delete", "/product/setStatus", "/product/getById",
                        "/brand/add", "/brand/list", "/brand/update", "/brand/delete","/brand/setStatus",
                        "/order/add", "/order/delete", "/order/setStatus", "/order/list", "/order/getById", "/order/update",
                        "/order-history/add", "/order-history/list", "/order-history/setStatus",
                        "/cart/add", "/cart/list", "/cart/update", "/cart/delete",
                        "/banner/add", "/banner/list", "/banner/update", "/banner/delete",
                        "/swagger-ui/**", "/swagger-ui.html", "/api-docs").permitAll().anyRequest().
                authenticated().and().exceptionHandling().and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        httpSecurity.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    }
}
