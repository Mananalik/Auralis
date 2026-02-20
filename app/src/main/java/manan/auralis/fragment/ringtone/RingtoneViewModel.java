package manan.auralis.fragment.ringtone;

import androidx.lifecycle.ViewModel;

import manan.auralis.store.Music;

public class RingtoneViewModel extends ViewModel {
    private Music mRingtoneMusic;

    public Music getRingtoneMusic() {
        return mRingtoneMusic;
    }

    public void setRingtoneMusic(Music ringtoneMusic) {
        mRingtoneMusic = ringtoneMusic;
    }
}
