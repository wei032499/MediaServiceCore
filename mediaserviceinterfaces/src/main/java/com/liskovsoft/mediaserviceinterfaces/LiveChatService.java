package com.liskovsoft.mediaserviceinterfaces;

import com.liskovsoft.mediaserviceinterfaces.data.ChatItem;
import com.liskovsoft.mediaserviceinterfaces.data.ChatReplayPage;
import io.reactivex.Observable;

public interface LiveChatService {
    Observable<ChatItem> openLiveChatObserve(String chatKey);
    Observable<String> getLiveChatReplayKeyObserve(String videoId);
    Observable<ChatReplayPage> getLiveChatReplayPageObserve(String continuationKey, long offsetMs, boolean switchToAllMessages);
}
