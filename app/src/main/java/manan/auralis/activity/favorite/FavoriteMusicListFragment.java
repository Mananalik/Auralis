package manan.auralis.activity.favorite;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;

import manan.auralis.R;
import manan.auralis.dialog.BottomDialog;
import manan.auralis.dialog.BottomMenuDialog;
import manan.auralis.fragment.musiclist.BaseMusicListFragment;
import manan.auralis.fragment.musiclist.BaseMusicListViewModel;
import manan.auralis.store.Music;
import manan.auralis.store.MusicStore;

public class FavoriteMusicListFragment extends BaseMusicListFragment {

    public static FavoriteMusicListFragment newInstance() {
        return new FavoriteMusicListFragment();
    }

    @Override
    protected BaseMusicListViewModel onCreateMusicListViewModel(ViewModelProvider viewModelProvider) {
        FavoriteMusicListViewModel viewModel = viewModelProvider.get(FavoriteMusicListViewModel.class);
        viewModel.init(MusicStore.MUSIC_LIST_FAVORITE);
        return viewModel;
    }

    @Override
    protected void showItemOptionMenu(@NonNull Music music) {
        BottomDialog bottomDialog = new BottomMenuDialog.Builder(requireContext())
                .setTitle(music.getTitle())
                .addMenuItem(R.drawable.ic_menu_item_next_play, R.string.menu_item_next_play)
                .addMenuItem(R.drawable.ic_menu_item_add, R.string.menu_item_add_to_music_list)
                .addMenuItem(R.drawable.ic_menu_item_rington, R.string.menu_item_set_as_ringtone)
                .addMenuItem(R.drawable.ic_menu_item_remove, R.string.menu_item_remove)
                .setOnMenuItemClickListener((dialog, position) -> {
                    dialog.dismiss();
                    switch (position) {
                        case 0:
                            setNextPlay(music);
                            break;
                        case 1:
                            addToMusicList(music);
                            break;
                        case 2:
                            setAsRingtone(music);
                            break;
                        case 3:
                            removeMusic(music);
                            break;
                    }
                })
                .build();

        bottomDialog.show(getParentFragmentManager(), "showItemOptionMenu");
    }
}
