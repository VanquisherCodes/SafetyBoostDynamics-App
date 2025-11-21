package com.example.airbagsafety.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.airbagsafety.fragments.MainFragment;
import com.example.airbagsafety.fragments.FeaturesFragment;
import com.example.airbagsafety.fragments.LoginRegisterFragment;
import androidx.appcompat.app.AppCompatActivity;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull AppCompatActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new FeaturesFragment();
            case 1:
                return new LoginRegisterFragment();
            default:
                return new FeaturesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
