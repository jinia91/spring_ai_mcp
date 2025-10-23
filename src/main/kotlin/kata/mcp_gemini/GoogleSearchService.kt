package kata.mcp_gemini

import org.springaicommunity.mcp.annotation.McpTool
import org.springframework.ai.tool.annotation.Tool
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient

@Service
class GoogleSearchService(
    @param:Value("\${google.api.key}")
    private val apiKey : String
) {
    private val customSearchEngineId = "143bcf31eb059458c"
    private val restClient = RestClient.builder()
        .baseUrl("https://www.googleapis.com/customsearch/v1")
        .build()


    @McpTool(
        name = "google_search",
        description = "구글 검색을 통해 최신 정보를 찾아줍니다. 질문에 대한 답을 찾기 위해 사용하세요."
    )
    fun search(query: String): String {
        System.err.println("Searching Google for: $query")
        val response = restClient.get()
            .uri {
                it.queryParam("key", apiKey)
                    .queryParam("cx", customSearchEngineId)
                    .queryParam("q", query)
                    .queryParam("num", 3)
                    .build()
            }
            .retrieve()
            .body(String::class.java)
        System.err.println("Google Search Response: $response")
        return response ?: "No results found."
    }
}