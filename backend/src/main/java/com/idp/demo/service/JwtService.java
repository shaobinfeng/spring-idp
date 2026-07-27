package com.idp.demo.service;

import com.idp.demo.model.User;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.stereotype.Service;
import com.nimbusds.jose.crypto.MACVerifier;

import java.util.Date;

@Service
public class JwtService {

    // 256-bit secret key for HMAC SHA-256
    private static final String SECRET = "super-secret-key-12345678901234567890123456789012";
    private static final long EXPIRATION_MS = 15 * 60 * 1000; // 15 mins

    public String generateAccessToken(User user) {
        try {
            JWSSigner signer = new MACSigner(SECRET.getBytes());

            JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                    .subject(user.getId())
                    .claim("email", user.getEmail())
                    .claim("roles", user.getRoles()) // Injecting RBAC Roles
                    .issueTime(new Date())
                    .expirationTime(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                    .build();

            SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claimsSet);
            signedJWT.sign(signer);

            return signedJWT.serialize();
        } catch (Exception e) {
            throw new RuntimeException("Error signing JWT", e);
        }
    }

    public JWTClaimsSet validateAndParseToken(String token) {
    try {
        SignedJWT signedJWT = SignedJWT.parse(token);
        JWSVerifier verifier = new MACVerifier(SECRET.getBytes());

        if (signedJWT.verify(verifier)) {
            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();
            // Verify token is not expired
            if (claims.getExpirationTime().after(new Date())) {
                return claims;
            }
        }
    } catch (Exception e) {
        // Token invalid or tampered with
    }
    return null;
}
}