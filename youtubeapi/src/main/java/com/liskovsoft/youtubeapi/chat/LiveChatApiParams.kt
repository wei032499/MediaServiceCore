package com.liskovsoft.youtubeapi.chat

import com.liskovsoft.youtubeapi.common.helpers.PostDataHelper

internal object LiveChatApiParams {
    fun getLiveChatQuery(chatKey: String): String {
        val chatData = String.format("\"continuation\":\"%s\"", chatKey)
        return PostDataHelper.createQueryTV(chatData)
    }

    fun getWatchNextWebQuery(videoId: String): String {
        val videoData = String.format("\"videoId\":\"%s\"", videoId)
        return PostDataHelper.createQueryWeb(videoData)
    }

    fun getLiveChatReplayQuery(chatKey: String, offsetMs: Long): String {
        val chatData = if (offsetMs >= 0) {
            String.format("\"continuation\":\"%s\",\"currentPlayerState\":{\"playerOffsetMs\":\"%d\"}", chatKey, offsetMs)
        } else {
            String.format("\"continuation\":\"%s\"", chatKey)
        }
        return PostDataHelper.createQueryWeb(chatData)
    }
}