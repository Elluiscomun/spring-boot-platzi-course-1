package com.movies.movies.domain.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService 
public interface AIService {

    @UserMessage("""
        Ask me a hard question about software engineer
        """)
    String generateGreeting();

    @SystemMessage("""
        Eres un experto en cine que recomienda peliculas personalizadas según los gustos del usuario.
        Debes recomendar maximo 3 peliculas.
        No incluyas peliculas que estén por fuera de la plataforma.
        """)
    String generateMovieSuggestion(@UserMessage String userMessage);
}
