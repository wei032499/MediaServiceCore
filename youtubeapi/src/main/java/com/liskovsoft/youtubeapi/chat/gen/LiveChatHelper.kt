package com.liskovsoft.youtubeapi.chat.gen

import com.liskovsoft.mediaserviceinterfaces.data.ChatItem
import com.liskovsoft.youtubeapi.chat.impl.ChatItemImpl

internal fun LiveChatResult.getActions() = continuationContents?.liveChatContinuation?.actions
internal fun LiveChatResult.getContinuation() = continuationContents?.liveChatContinuation?.continuations?.getOrNull(0)
    ?.let { it.timedContinuationData ?: it.invalidationContinuationData }
internal fun LiveChatResult.getAllMessagesContinuation(): String? {
    // subMenuItems[0] is Top chat (YouTube default), subMenuItems[1] is Live chat (all messages)
    val item = continuationContents?.liveChatContinuation?.header?.liveChatHeaderRenderer
        ?.viewSelector?.sortFilterSubMenuRenderer?.subMenuItems?.getOrNull(1)
    return if (item?.selected != true) item?.continuation?.reloadContinuationData?.continuation else null
}

internal fun LiveChatReplayNextResult.getReplayContinuation(): String? {
    val renderer = contents?.twoColumnWatchNextResults?.conversationBar?.liveChatRenderer
    if (renderer?.isReplay != true) return null
    return renderer.continuations?.firstNotNullOfOrNull { it?.reloadContinuationData?.continuation }
}

internal fun LiveChatResult.getReplayContinuation(): String? =
    continuationContents?.liveChatContinuation?.continuations
        ?.firstNotNullOfOrNull { it?.liveChatReplayContinuationData?.continuation }

internal fun LiveChatResult.getSeekContinuation(): String? =
    continuationContents?.liveChatContinuation?.continuations
        ?.firstNotNullOfOrNull { it?.playerSeekContinuationData?.continuation }

internal fun LiveChatResult.getReplayItems(): List<ChatItem> {
    val actions = getActions() ?: return emptyList()
    val items = ArrayList<ChatItem>()
    for (action in actions) {
        val replay = action?.replayChatItemAction ?: continue
        val offsetMs = replay.videoOffsetTimeMsec?.toLongOrNull() ?: continue
        val innerActions = replay.actions ?: continue
        for (inner in innerActions) {
            if (inner == null) continue
            val item = ChatItemImpl(inner, offsetMs)
            if (!item.message.isNullOrBlank()) {
                items.add(item)
            }
        }
    }
    return items
}