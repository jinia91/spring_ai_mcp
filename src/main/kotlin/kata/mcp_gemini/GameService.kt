package kata.mcp_gemini

import jakarta.annotation.PostConstruct
import org.springframework.ai.tool.annotation.Tool
import org.springframework.stereotype.Service

@Service
class GameService(
    val gameRepository: GameRepository
) {
    @Tool(
        name = "get_games",
        description = "내가 가진 게임 다 찾기"
    )
    fun games(): MutableList<Game> {
        return gameRepository.findAll().toMutableList()
    }
}