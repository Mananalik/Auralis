package manan.player.debug;

import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import manan.player.PlayerService;
import manan.player.effect.AudioEffectManager;
import manan.player.exo.ExoMusicPlayer;
import manan.player.audio.MusicItem;
import manan.player.audio.MusicPlayer;
import manan.player.ui.equalizer.AndroidAudioEffectManager;

public class MyPlayerService extends PlayerService {
    @Override
    public void onCreate() {
        super.onCreate();

        setMaxIDLETime(10);
        setIgnoreAudioFocus(false);
    }

    @NonNull
    @Override
    protected MusicPlayer onCreateMusicPlayer(@NonNull Context context, @NonNull MusicItem musicItem, @NonNull Uri uri) {
        return new ExoMusicPlayer(context, uri);
    }

    @Nullable
    @Override
    protected AudioEffectManager onCreateAudioEffectManager() {
        return new AndroidAudioEffectManager();
    }

    @Nullable
    @Override
    protected Class<? extends AppWidgetProvider> getAppWidget() {
        return ExampleAppWidgetProvider.class;
    }
}
