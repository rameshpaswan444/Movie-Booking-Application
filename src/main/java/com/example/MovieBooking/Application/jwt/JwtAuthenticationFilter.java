package com.example.MovieBooking.Application.jwt;


import com.example.MovieBooking.Application.repo.UserRepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

//@Component
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//    @Autowired
//    protected UserRepo userRepo;
//
//    @Autowired
//    private  JwtService jwtService;
//
////    @Autowired
////    private  UserDetails userDetails;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        final String authHeader = request.getHeader("Authorization");
//        final String jwtToken;
//        final String username;
//
//        if (authHeader == null || authHeader.startsWith("Bearer")){
//            filterChain.doFilter(request, response);
//            return;
//        }
//        //extract the jwt token from the header
//        jwtToken = authHeader.substring(7);
//        username = jwtService.extractUsername(jwtToken);
//
//        // check if we have a username and no authentication exist yet
//        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null){
//            UserDetails userDetails = (UserDetails) userRepo.findByUsername(username)
//                    .orElseThrow(()-> new RuntimeException("User not found."));
//
//
//            // validate token
//            if (jwtService.isTokenValid(jwtToken,  userDetails)){
//
//
//
//                UsernamePasswordAuthenticationToken  authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//
//                //set the authentication details
//                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//
//                //update the security context with authentication
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//
//            }
//
//        }
//        filterChain.doFilter(request, response);
//    }
//}
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");
        final String jwtToken;
        final String username;

        // ✅ Correct condition: only proceed if header starts with "Bearer "
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extract the JWT token
        jwtToken = authHeader.substring(7);
        username = jwtService.extractUsername(jwtToken);

        // Check if username exists and no authentication is set yet
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            var userDetails = userRepo.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found."));

            // Validate token
            if (jwtService.isTokenValid(jwtToken, userDetails)) {

                // Create authentication with user roles
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                // Set authentication details
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Update the security context
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}