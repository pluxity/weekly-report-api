package com.pluxity.weekly.chat.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.math.BigDecimal

@ConfigurationProperties(prefix = "llm")
data class LlmProperties(
    val openrouter: OpenRouterProperties = OpenRouterProperties(),
    val temperature: Double = 0.1,
    val timeoutMs: Int = 60000,
)

data class OpenRouterProperties(
    val baseUrl: String = "https://openrouter.ai/api",
    val apiKey: String = "",
    val model: String = "",
    val inputPricePerMillion: BigDecimal = BigDecimal("0.30"),
    val outputPricePerMillion: BigDecimal = BigDecimal("2.50"),
    val siteUrl: String = "",
    val siteName: String = "",
    /**
     * classify 호출에 `reasoning.enabled=false` 를 보낼지. 모델 의존 설정이라 모델명 옆에서 함께 바꾼다.
     * 추론을 끌 수 없는 모델(gemini-3.5-flash-lite 등)은 이 파라미터를 받으면 400 을 내므로 기본은 미전송.
     * 추론을 끌 수 있고 꺼야 하는 모델(구 gemini-2.5-flash 등)에서만 true.
     */
    val disableReasoning: Boolean = false,
) {
    val isEnabled: Boolean
        get() = apiKey.isNotBlank() && model.isNotBlank()
}
