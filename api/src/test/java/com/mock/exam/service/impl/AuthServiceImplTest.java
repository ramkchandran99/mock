package com.mock.exam.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.mock.exam.dto.AuthResponse;
import com.mock.exam.dto.SigninRequest;
import com.mock.exam.dto.SignupRequest;
import com.mock.exam.exception.InvalidRequestException;
import com.mock.exam.exception.UsernameAlreadyExistsException;
import com.mock.exam.model.AppUser;
import com.mock.exam.repository.AppUserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

	@Mock
	private AppUserRepository appUserRepository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@Mock
	private AuthenticationManager authenticationManager;

	@Mock
	private SecurityContextRepository securityContextRepository;

	@Mock
	private HttpServletRequest httpRequest;

	@Mock
	private HttpServletResponse httpResponse;

	@InjectMocks
	private AuthServiceImpl authService;

	@AfterEach
	void clearSecurityContext() {
		SecurityContextHolder.clearContext();
	}

	@Test
	void signupRegistersNewUserWithEncodedPassword() {
		SignupRequest request = new SignupRequest(" alice ", "secret123");
		Instant now = Instant.now();
		AppUser savedUser = AppUser.builder()
			.id(1L)
			.username("alice")
			.password("encoded-secret")
			.build();
		savedUser.setCreatedAt(now);
		savedUser.setUpdatedAt(now);

		when(appUserRepository.existsByUsername("alice")).thenReturn(false);
		when(passwordEncoder.encode("secret123")).thenReturn("encoded-secret");
		when(appUserRepository.save(any(AppUser.class))).thenReturn(savedUser);

		AuthResponse response = authService.signup(request);

		assertThat(response.id()).isEqualTo(1L);
		assertThat(response.username()).isEqualTo("alice");
		assertThat(response.message()).isEqualTo("User registered successfully");
		verify(appUserRepository).save(any(AppUser.class));
	}

	@Test
	void signupThrowsConflictWhenUsernameExists() {
		when(appUserRepository.existsByUsername("alice")).thenReturn(true);

		assertThatThrownBy(() -> authService.signup(new SignupRequest("alice", "secret123")))
			.isInstanceOf(UsernameAlreadyExistsException.class);
	}

	@Test
	void signupThrowsBadRequestWhenPasswordTooShort() {
		assertThatThrownBy(() -> authService.signup(new SignupRequest("alice", "123")))
			.isInstanceOf(InvalidRequestException.class);
	}

	@Test
	void signinAuthenticatesAndPersistsSecurityContext() {
		SigninRequest request = new SigninRequest("alice", "secret123");
		Authentication authenticated = UsernamePasswordAuthenticationToken.authenticated(
			"alice",
			null,
			List.of(new SimpleGrantedAuthority("ROLE_USER"))
		);
		AppUser user = AppUser.builder().id(1L).username("alice").password("encoded").build();

		when(authenticationManager.authenticate(any(Authentication.class))).thenReturn(authenticated);
		when(appUserRepository.findByUsername("alice")).thenReturn(Optional.of(user));

		AuthResponse response = authService.signin(request, httpRequest, httpResponse);

		assertThat(response.id()).isEqualTo(1L);
		assertThat(response.username()).isEqualTo("alice");
		assertThat(response.message()).isEqualTo("User signed in successfully");
		assertThat(SecurityContextHolder.getContext().getAuthentication()).isEqualTo(authenticated);
		verify(securityContextRepository).saveContext(any(SecurityContext.class), any(), any());
	}
}
