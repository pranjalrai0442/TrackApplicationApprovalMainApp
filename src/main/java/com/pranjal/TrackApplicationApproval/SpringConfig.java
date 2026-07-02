package com.pranjal.TrackApplicationApproval;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestTemplate;


@Configuration
@EnableWebSecurity
public class SpringConfig{

	@Bean
	public SecurityFilterChain defauSecurityFilterChain(HttpSecurity http) throws Exception{
		
		http
		.authorizeHttpRequests(auth->auth
										.requestMatchers("/").permitAll()// Dev config: permitAll for Postman testing; change to .authenticated() in production
										.requestMatchers("/register","/viewStatus").authenticated().anyRequest().permitAll()
				)
		.oauth2Login(Customizer.withDefaults())
		.logout(logout -> logout
                .logoutUrl("/logout")
                // 👇 redirect AFTER logout
                .logoutSuccessUrl("/logged")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
            );
		
		return http.build();
	}
	
	/*
	 * @Bean public ChatClient chatclientBuilder(ChatClient.Builder builder,
	 * 
	 * @Qualifier("googleGenAiChatModel") ChatModel chatModel) {
	 * 
	 * return ChatClient.builder(chatModel).build();
	 * 
	 * 
	 * }
	 */
	
	@Bean
	public RestTemplate restTemplate() {
	    return new RestTemplate();
	}
	
	
	
}

