package kata.mcp_gemini

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class Controller {
    @GetMapping("/hello")
    fun test():String {
        return "Hello, MCP Gemini!"
    }
}