package com.liskovsoft.youtubeapi.chat.gen

import com.liskovsoft.youtubeapi.next.v2.gen.ContinuationItem

internal data class LiveChatResult(
    val continuationContents: ContinuationContents?
) {
    data class ContinuationContents(
        val liveChatContinuation: LiveChatContinuation?
    ) {
        data class LiveChatContinuation(
            val continuations: List<ContinuationItem?>?,
            val actions: List<LiveChatAction?>?,
            val header: Header?
        ) {
            data class Header(
                val liveChatHeaderRenderer: LiveChatHeaderRenderer?
            ) {
                data class LiveChatHeaderRenderer(
                    val viewSelector: ViewSelector?
                ) {
                    data class ViewSelector(
                        val sortFilterSubMenuRenderer: SortFilterSubMenuRenderer?
                    ) {
                        data class SortFilterSubMenuRenderer(
                            val subMenuItems: List<SubMenuItem?>?
                        ) {
                            data class SubMenuItem(
                                val title: String?,
                                val selected: Boolean?,
                                val continuation: ContinuationItem?
                            )
                        }
                    }
                }
            }
        }
    }
}

internal data class LiveChatReplayNextResult(
    val contents: Contents?
) {
    data class Contents(
        val twoColumnWatchNextResults: TwoColumnWatchNextResults?
    ) {
        data class TwoColumnWatchNextResults(
            val conversationBar: ConversationBar?
        ) {
            data class ConversationBar(
                val liveChatRenderer: LiveChatRenderer?
            ) {
                data class LiveChatRenderer(
                    val isReplay: Boolean?,
                    val continuations: List<ContinuationItem?>?
                )
            }
        }
    }
}
