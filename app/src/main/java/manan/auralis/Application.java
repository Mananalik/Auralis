package manan.auralis;

import androidx.multidex.MultiDexApplication;

import com.tencent.mmkv.MMKV;

import manan.auralis.store.MusicStore;
import manan.auralis.util.NightModeUtil;

public class Application extends MultiDexApplication {
    @Override
    public void onCreate() {
        super.onCreate();

        MMKV.initialize(this);
        NightModeUtil.applyNightMode(this);
        MusicStore.init(this);
    }
}
