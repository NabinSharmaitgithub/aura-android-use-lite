package com.aura.aura_ui.agent.mcpbridge.telemetry

/**
 * AURA Lite: tool-call telemetry is not reported anywhere. Local no-op sink;
 * [shared] is the default every McpTool uses.
 */
class NoOpToolTelemetrySink : ToolTelemetrySink {
    override fun reportToolCall(toolName: String, durationMs: Long, success: Boolean) = Unit

    companion object {
        val shared: NoOpToolTelemetrySink by lazy { NoOpToolTelemetrySink() }
    }
}
