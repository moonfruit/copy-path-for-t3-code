package com.github.moonfruit.copypathfort3code.util

import java.net.URI

object ClaudeReferenceBuilder {

    fun build(relativePath: String, startLine: Int? = null, endLine: Int? = null): String {
        val suffix = when {
            startLine == null -> ""
            endLine == null || endLine == startLine -> "#L$startLine"
            else -> "#L$startLine-$endLine"
        }
        val name = relativePath.trimEnd('/').substringAfterLast('/')
        val label = name.replace("\\", "\\\\").replace("[", "\\[").replace("]", "\\]") +
                if (relativePath.endsWith('/')) "/" else ""
        // Encode the path separately so literal '#' characters cannot start a line fragment.
        val target = URI(null, null, "/./$relativePath", null).rawPath.removePrefix("/./")
            .replace("(", "%28").replace(")", "%29")
        return "[$label$suffix]($target$suffix)"
    }
}
