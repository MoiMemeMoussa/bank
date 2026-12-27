package com.example.firstproject.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;
import org.slf4j.MDC;

/**
 * Cette classe est un intercepteur.
 * Toutes les requetes vont passer par cette classe avant d'etre intercepté
 * par le controlleur.
 */

@Component
public class RequestIdFilter extends OncePerRequestFilter {

    /**
     *
     * @param request requete envoyée par le client
     * @param response reponse qui sera retournée au client
     * @param filterChain permet de poursuivre le traitement de la requete
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String requestId = UUID.randomUUID().toString();

        try {
            MDC.put("requestId", requestId);

            response.setHeader("X-Request-ID", requestId);

            filterChain.doFilter(request, response);

        } finally {
            MDC.remove("requestId");
        }
    }
}
