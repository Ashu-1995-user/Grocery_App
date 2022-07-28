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
                        "/user/register", "/user/getDetails", "/user/update", "/user/deleteUser/{id}", "/user/setStatus",
                        "/user/getAddresses", "/user/updateAddress", "/user/addAddress", "/user/deleteAddress/{id}", "/user/setAddressStatus",
                        "/promo-code/add", "/promo-code/list", "/promo-code/update", "/promo-code/delete", "/promo-code/setStatus",
                        "/promo-code-history/add", "/promo-code-history/list",
                        "/category/addCategory", "/category/getCategories", "/category/updateCategory", "/category/deleteCategory/{id}", "/category/setCategoryStatus",
                        "/subcategory/addSubCategory", "/subcategory/getSubCategory", "/subcategory/updateSubCategory", "/subcategory/deleteSubCategory/{id}", "/subcategory/setSubCategoryStatus",
                        "/product/add", "/product/list", "/product/update", "/product/delete", "/product/setStatus", "/product/getDetails",
                        "/order/addOrder", "/order/deleteOrder/{id}", "/order/setOrderStatus", "/order/getOrderList", "/order/getOrderById", "/order/updateOrder",
                        "/order-history/add", "/order-history/list", "/order-history/setStatus",
                        "/cart/add","/cart/list","/cart/update","/cart/delete",
                        "/swagger-ui/**", "/swagger-ui.html", "/api-docs").permitAll().anyRequest().
                authenticated().and().exceptionHandling().and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        httpSecurity.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    }
}
