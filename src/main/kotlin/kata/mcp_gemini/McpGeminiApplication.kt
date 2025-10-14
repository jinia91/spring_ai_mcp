package kata.mcp_gemini

import java.util.List
import org.springframework.ai.support.ToolCallbacks
import org.springframework.ai.tool.ToolCallback
import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@SpringBootApplication
class McpGeminiApplication

fun main(args: Array<String>) {
    val ctx = runApplication<McpGeminiApplication>(*args)
}


@Configuration
class Config {
    @Bean
    fun danTools(gameService: GameService): MutableList<ToolCallback?> {
        return List.of<ToolCallback?>(*ToolCallbacks.from(gameService))
    }
}