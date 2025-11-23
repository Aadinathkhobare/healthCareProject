package com.healthcare.gateway_service.filter;

import com.healthcare.gateway_service.util.RoleValidator;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.management.relation.Role;
import java.nio.charset.StandardCharsets;
import java.security.Key;

@Component
public class JwtAuthFilter extends AbstractGatewayFilterFactory<JwtAuthFilter.Config> {

    private static final String SECRET_KEY = "MySuperSecretKeyForJwtTokenMySuperSecretKeyForJwtToken";

    public JwtAuthFilter() {
        super(Config.class);
    }

    public static class Config {
        // You can add configuration if needed later
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String path = exchange.getRequest().getPath().value();

            // Skip auth routes
            if (path.contains("/api/auth/login") || path.contains("/api/auth/register")) {
                return chain.filter(exchange);
            }

            // Get Authorization header
            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//                return exchange.getResponse().setComplete();

                return onError(exchange,HttpStatus.UNAUTHORIZED , "Missing or invalid Authorization header");

            }

            String token = authHeader.substring(7);

            try {
                Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
                Claims claims = Jwts.parserBuilder()
                        .setSigningKey(key)
                        .build()
                        .parseClaimsJws(token)
                        .getBody();

                String username = claims.getSubject();
                String role = (String) claims.get("role");
                System.out.println("✅ JWT Verified | User: " + username + " | Role: " + role);

                if (!RoleValidator.isAccessAllowed(path, role)){
                    return onError(exchange,HttpStatus.FORBIDDEN,
                            "Access Denied: Role"+ role + "is not Allow For This Resource.");
                }
                }catch (Exception e){
                return onError(exchange,HttpStatus.FORBIDDEN,"Invalid And Expired Token.!");
            }

            return chain.filter(exchange);
        };
    }

//            } catch (Exception e) {
//                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
//                return exchange.getResponse().setComplete();
//            }
//
//            return chain.filter(exchange);


    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus status, String message){
        exchange.getResponse().setStatusCode(status);
        byte[] bytes=message.getBytes(StandardCharsets.UTF_8);
        var buffer= exchange.getResponse().bufferFactory().wrap(bytes);
        return exchange.getResponse().writeWith(Mono.just(buffer));
    }

}
