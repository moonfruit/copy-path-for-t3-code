package com.github.moonfruit.copypathfort3code.util

import org.junit.Assert.assertEquals
import org.junit.Test

class ClaudeReferenceBuilderTest {

    @Test
    fun `file path only`() {
        assertEquals("[Main.kt](src/Main.kt)", ClaudeReferenceBuilder.build("src/Main.kt"))
    }

    @Test
    fun `folder path`() {
        assertEquals("[components](src/components)", ClaudeReferenceBuilder.build("src/components"))
    }

    @Test
    fun `single line`() {
        assertEquals("[Main.kt#L5](src/Main.kt#L5)", ClaudeReferenceBuilder.build("src/Main.kt", 5, 5))
    }

    @Test
    fun `multiple lines`() {
        assertEquals("[auth.ts#L42-68](src/utils/auth.ts#L42-68)", ClaudeReferenceBuilder.build("src/utils/auth.ts", 42, 68))
    }

    @Test
    fun `start line only`() {
        assertEquals("[Main.kt#L5](src/Main.kt#L5)", ClaudeReferenceBuilder.build("src/Main.kt", 5, null))
    }

    @Test
    fun `null start line`() {
        assertEquals("[Main.kt](src/Main.kt)", ClaudeReferenceBuilder.build("src/Main.kt", null, null))
    }

    @Test
    fun `root file`() {
        assertEquals("[package.json](package.json)", ClaudeReferenceBuilder.build("package.json"))
    }

    @Test
    fun `deeply nested path`() {
        assertEquals(
            "[Button.tsx#L10-25](src/components/ui/Button.tsx#L10-25)",
            ClaudeReferenceBuilder.build("src/components/ui/Button.tsx", 10, 25)
        )
    }

    @Test
    fun `line 1`() {
        assertEquals("[Main.kt#L1](src/Main.kt#L1)", ClaudeReferenceBuilder.build("src/Main.kt", 1, 1))
    }

    @Test
    fun `path with spaces no line`() {
        assertEquals("[my component.tsx](my%20component.tsx)", ClaudeReferenceBuilder.build("my component.tsx"))
    }

    @Test
    fun `path with spaces single line`() {
        assertEquals("[my component.tsx#L5](my%20component.tsx#L5)", ClaudeReferenceBuilder.build("my component.tsx", 5, 5))
    }

    @Test
    fun `path with spaces range`() {
        assertEquals("[my component.tsx#L5-10](my%20component.tsx#L5-10)", ClaudeReferenceBuilder.build("my component.tsx", 5, 10))
    }

    @Test
    fun `folder path trailing slash no spaces`() {
        assertEquals("[main/](src/main/)", ClaudeReferenceBuilder.build("src/main/"))
    }

    @Test
    fun `folder path trailing slash with spaces`() {
        assertEquals("[my components/](src/my%20components/)", ClaudeReferenceBuilder.build("src/my components/"))
    }
}
