package com.yuban;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static io.jsonwebtoken.Jwts.*;

public class JwtTest {
    private SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    @Test
    public void testGenerateJwt(){
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt = builder().signWith(key)
                .addClaims(dataMap)
                .setExpiration(new Date(System.currentTimeMillis()+3600*1000))
                .compact();
        System.out.println(jwt);
    }
    @Test
    public void testParseJWT(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc3NzE3MDE2Nn0.PSBBmiDpQz01xO5rslDP2M7rGuWoprvhjuGezFqcLek";
        Claims claims = parser()
                .setSigningKey(key)
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);
    }
}
