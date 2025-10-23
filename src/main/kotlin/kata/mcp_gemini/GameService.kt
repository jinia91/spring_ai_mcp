package kata.mcp_gemini

import org.springaicommunity.mcp.annotation.McpResource
import org.springaicommunity.mcp.annotation.McpTool
import org.springframework.ai.tool.annotation.Tool
import org.springframework.stereotype.Service

@Service
class GameService(
    val gameRepository: GameRepository
) {
    @McpTool(
        name = "get_games",
        description = "내가 가진 게임 다 찾기"
    )
    fun getGames(): List<Game> {
        System.err.println("getGames called")
        return gameRepository.findAll()
    }

    @McpTool(
        name = "add_game",
        description = "게임 추가하기"
    )
    fun addGame(title : String, description: String): Game {
        System.err.println("addGame called with title: $title, description: $description")
        val game = Game(null, title, description)
        return gameRepository.save(game)
    }

    @McpTool(
        name = "remove_game",
        description = "게임 삭제하기"
    )
    fun removeGame(title: String): String {
        System.err.println("removeGame called with title: $title")
        val game = gameRepository.findAll().firstOrNull { it.title == title }
        return if (game != null) {
            gameRepository.delete(game)
            "게임 '${title}'이(가) 삭제되었습니다."
        } else {
            "게임 '${title}'을(를) 찾을 수 없습니다."
        }
    }

//    @Tool(
//        name = "remove_all_games",
//        description = "모든 게임 삭제하기"
//    )
//    fun removeAllGames(): String {
//        System.err.println("removeAllGames called")
//        gameRepository.deleteAll()
//        return "모든 게임이 삭제되었습니다."
//    }

    @McpTool(
        name = "update_game_description",
        description = "게임 설명 업데이트하기"
    )
    fun updateGameDescription(title: String, newDescription: String): String {
        System.err.println("updateGameDescription called with title: $title, newDescription: $newDescription")
        val game = gameRepository.findAll().firstOrNull { it.title == title }
        return if (game != null) {
            val updatedGame = game.copy(description = newDescription)
            gameRepository.save(updatedGame)
            "게임 '${title}'의 설명이 업데이트되었습니다."
        } else {
            "게임 '${title}'을(를) 찾을 수 없습니다."
        }
    }
}