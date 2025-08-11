package com.StoryTellerContext.config;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.StoryTellerContext.service.LugarService;
import com.StoryTellerContext.service.ObjetoService;
import com.StoryTellerContext.service.PersonajeService;
import com.StoryTellerContext.service.ResumenService;

@Configuration
public class ToolConfig {
    
    @Bean
	public ToolCallbackProvider storyTellerTools(PersonajeService personajeService,
	ObjetoService objetoService, ResumenService resumenService, LugarService lugarService) {
		return MethodToolCallbackProvider.builder().toolObjects(personajeService,
		 objetoService, resumenService, lugarService).build();
	}

}
