package com.liskovsoft.mediaserviceinterfaces.data;

import androidx.annotation.Nullable;

import java.util.List;

public interface ChatReplayPage {
    List<ChatItem> getItems();
    @Nullable
    String getNextContinuation();
    @Nullable
    String getSeekContinuation();
}
