package com.example.tvandroidapplication;

import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.leanback.app.DetailsSupportFragment;
import androidx.leanback.app.DetailsSupportFragmentBackgroundController;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.ClassPresenterSelector;
import androidx.leanback.widget.DetailsOverviewRow;
import androidx.leanback.widget.FullWidthDetailsOverviewRowPresenter;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;

public class MovieDetailsFragment extends DetailsSupportFragment {
    private Movie mSelectedMovie;
    private ArrayObjectAdapter mAdapter;
    private DetailsSupportFragmentBackgroundController mBackgroundController;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mSelectedMovie = (Movie) getActivity().getIntent().getSerializableExtra(DetailsActivity.MOVIE);
        mBackgroundController = new DetailsSupportFragmentBackgroundController(this);

        setupAdapter();
        setupDetailsOverviewRow();
    }

    private void setupAdapter() {
        FullWidthDetailsOverviewRowPresenter detailsPresenter = 
            new FullWidthDetailsOverviewRowPresenter(new DetailsDescriptionPresenter());
        
        ClassPresenterSelector presenterSelector = new ClassPresenterSelector();
        presenterSelector.addClassPresenter(DetailsOverviewRow.class, detailsPresenter);
        mAdapter = new ArrayObjectAdapter(presenterSelector);
        setAdapter(mAdapter);
    }

    private void setupDetailsOverviewRow() {
        final DetailsOverviewRow row = new DetailsOverviewRow(mSelectedMovie);
        
        Glide.with(getActivity())
                .asBitmap()
                .load(mSelectedMovie.getPosterUrl())
                .into(new SimpleTarget<Bitmap>() {
                    @Override
                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        row.setImageBitmap(getActivity(), resource);
                    }
                });

        mAdapter.add(row);
        
        // Load background
        Glide.with(getActivity())
                .asBitmap()
                .load(mSelectedMovie.getBackdropUrl())
                .into(new SimpleTarget<Bitmap>() {
                    @Override
                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        mBackgroundController.setCoverBitmap(resource);
                    }
                });
    }
}