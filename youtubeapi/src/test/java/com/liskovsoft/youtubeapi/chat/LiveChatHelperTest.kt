package com.liskovsoft.youtubeapi.chat

import com.google.gson.Gson
import com.liskovsoft.sharedutils.TestHelpers
import com.liskovsoft.youtubeapi.chat.gen.LiveChatReplayNextResult
import com.liskovsoft.youtubeapi.chat.gen.LiveChatResult
import com.liskovsoft.youtubeapi.chat.gen.getAllMessagesContinuation
import com.liskovsoft.youtubeapi.chat.gen.getReplayContinuation
import com.liskovsoft.youtubeapi.chat.gen.getReplayItems
import com.liskovsoft.youtubeapi.chat.gen.getSeekContinuation
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LiveChatHelperTest {
    @Test
    fun extractsAllMessagesContinuationFromTopChatResponse() {
        val result = Gson().fromJson(
            TestHelpers.readResource("chat_comments/get_live_chat2.json"),
            LiveChatResult::class.java
        )

        assertEquals(
            "0ofMyAOXARpYQ2lrcUp3b1lWVU5xVEdSamNXd3Rla3RxWlhacFIyeHFUVEZTVFVoQkVndFpSbWRSVTFCNVNrMTRkeG9UNnFqZHVRRU5DZ3RaUm1kUlUxQjVTazE0ZHlBQjABSjEIABgAIABQ4sSe34_b-AJYA3gAogEAqgEGEAAaAggBsAEA4gEMCKLqgpYGELf4xasCggECCAGoAQE%3D",
            result.getAllMessagesContinuation()
        )
    }

    @Test
    fun returnsNullWhenHeaderMissing() {
        val result = LiveChatResult(null)
        assertNull(result.getAllMessagesContinuation())
    }

    @Test
    fun extractsReplayKeyOnlyWhenIsReplayTrue() {
        val replayJson = """
            {
              "contents": {
                "twoColumnWatchNextResults": {
                  "conversationBar": {
                    "liveChatRenderer": {
                      "isReplay": true,
                      "continuations": [
                        { "reloadContinuationData": { "continuation": "replay_token_123" } }
                      ]
                    }
                  }
                }
              }
            }
        """.trimIndent()
        val replayResult = Gson().fromJson(replayJson, LiveChatReplayNextResult::class.java)
        assertEquals("replay_token_123", replayResult.getReplayContinuation())

        val liveJson = replayJson.replace("\"isReplay\": true", "\"isReplay\": false")
        val liveResult = Gson().fromJson(liveJson, LiveChatReplayNextResult::class.java)
        assertNull(liveResult.getReplayContinuation())
    }

    @Test
    fun extractsReplayItemsAndContinuations() {
        val json = """
            {
              "continuationContents": {
                "liveChatContinuation": {
                  "continuations": [
                    { "liveChatReplayContinuationData": { "timeUntilLastMessageMsec": 5000, "continuation": "next_replay_cont" } },
                    { "playerSeekContinuationData": { "continuation": "seek_replay_cont" } }
                  ],
                  "actions": [
                    {
                      "replayChatItemAction": {
                        "videoOffsetTimeMsec": "0",
                        "actions": [
                          { "addChatItemAction": { "item": { "liveChatViewerEngagementMessageRenderer": { "id": "eng" } } } }
                        ]
                      }
                    },
                    {
                      "replayChatItemAction": {
                        "videoOffsetTimeMsec": "34016",
                        "actions": [
                          {
                            "addChatItemAction": {
                              "item": {
                                "liveChatTextMessageRenderer": {
                                  "id": "msg1",
                                  "authorName": { "simpleText": "Alice" },
                                  "message": { "runs": [ { "text": "Hello replay!" } ] }
                                }
                              }
                            }
                          }
                        ]
                      }
                    }
                  ]
                }
              }
            }
        """.trimIndent()

        val result = Gson().fromJson(json, LiveChatResult::class.java)
        assertEquals("next_replay_cont", result.getReplayContinuation())
        assertEquals("seek_replay_cont", result.getSeekContinuation())

        val items = result.getReplayItems()
        assertEquals(1, items.size)
        assertEquals("msg1", items[0].id)
        assertEquals("Alice", items[0].authorName)
        assertEquals("Hello replay!", items[0].message)
        assertEquals(34016L, items[0].offsetMs)
    }
}
