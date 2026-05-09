package com.example.tvandroidapplication;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.leanback.app.BrowseSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.HeaderItem;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.ListRowPresenter;
import androidx.leanback.widget.OnItemViewClickedListener;
import androidx.leanback.widget.Presenter;
import androidx.leanback.widget.Row;
import androidx.leanback.widget.RowPresenter;
import android.content.Intent;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends FragmentActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Chèn MainFragment vào giao diện
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(android.R.id.content, new MainFragment())
                    .commit();
        }
    }

    public static class MainFragment extends BrowseSupportFragment {
        private ArrayObjectAdapter mRowsAdapter;
        private final String API_KEY = "6cf5a5f94aff3f7a9b2801b570067521";

        @Override
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            setupUI();
            loadData();
            setupEventListeners();
        }

        private void setupUI() {
            setTitle("My Favorite Movies");
            setHeadersState(HEADERS_ENABLED);
            setBrandColor(getResources().getColor(android.R.color.holo_blue_dark));
        }

        private void setupEventListeners() {
            setOnItemViewClickedListener(new OnItemViewClickedListener() {
                @Override
                public void onItemClicked(Presenter.ViewHolder itemViewHolder, Object item,
                                          RowPresenter.ViewHolder rowViewHolder, Row row) {
                    if (item instanceof Movie) {
                        Movie movie = (Movie) item;
                        Intent intent = new Intent(getActivity(), DetailsActivity.class);
                        intent.putExtra(DetailsActivity.MOVIE, movie);
                        startActivity(intent);
                    }
                }
            });
        }

        private void loadData() {
            mRowsAdapter = new ArrayObjectAdapter(new ListRowPresenter());
            setAdapter(mRowsAdapter); // Set adapter sớm để UI khởi tạo

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl("https://api.themoviedb.org/3/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            TMDBService service = retrofit.create(TMDBService.class);
            service.getPopularMovies(API_KEY).enqueue(new Callback<TMDBService.MovieResponse>() {
                @Override
                public void onResponse(Call<TMDBService.MovieResponse> call, Response<TMDBService.MovieResponse> response) {
                    if (response.isSuccessful() && response.body() != null && response.body().movies != null) {
                        ArrayObjectAdapter listRowAdapter = new ArrayObjectAdapter(new CardPresenter());
                        listRowAdapter.addAll(0, response.body().movies);

                        HeaderItem header = new HeaderItem(0, "Popular Movies");
                        mRowsAdapter.add(new ListRow(header, listRowAdapter));
                    } else {
                        // Xử lý khi API trả về lỗi (ví dụ: sai API Key)
                        setTitle("Error: " + response.code());
                    }
                }

                @Override
                public void onFailure(Call<TMDBService.MovieResponse> call, Throwable t) {
                    // Xử lý lỗi kết nối
                    setTitle("Network Error: " + t.getMessage());
                }
            });
        }
    }
}