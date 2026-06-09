package com.base.androidscaffold.network

import com.squareup.moshi.Moshi
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RemotePostDtoMoshiCodegenTest {
    private val adapter = Moshi.Builder().build().adapter(RemotePostDto::class.java)

    @Test
    fun parsesMinimalJsonPlaceholderPayloadWithDefaults() {
        val payload = """
            {
              "userId": 1,
              "id": 7,
              "title": "Sample title",
              "body": "Sample body"
            }
        """.trimIndent()

        val dto = requireNotNull(adapter.fromJson(payload))

        assertEquals(1, dto.authorId)
        assertEquals(7, dto.id)
        assertEquals("Sample title", dto.title)
        assertFalse(dto.isFeatured)
        assertTrue(dto.tags.isEmpty())
        assertEquals("jsonplaceholder", dto.metadata.sourceName)
        assertEquals(0, dto.metadata.priorityLevel)
    }

    @Test
    fun parsesExtendedMappedFields() {
        val payload = """
            {
              "userId": 3,
              "id": 9,
              "title": "Extended title",
              "body": "Extended body",
              "is_featured": true,
              "tag_list": ["network", "moshi"],
              "metadata": {
                "source_name": "mock-server",
                "priority_level": 5
              }
            }
        """.trimIndent()

        val dto = requireNotNull(adapter.fromJson(payload))

        assertEquals(3, dto.authorId)
        assertTrue(dto.isFeatured)
        assertEquals(listOf("network", "moshi"), dto.tags)
        assertEquals("mock-server", dto.metadata.sourceName)
        assertEquals(5, dto.metadata.priorityLevel)
    }
}

