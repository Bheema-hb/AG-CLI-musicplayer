package com.sonymusic.app.data.repository;

import com.sonymusic.app.data.local.dao.PlaylistDao;
import com.sonymusic.app.data.local.mediastore.MediaStoreDataSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class MusicRepositoryImpl_Factory implements Factory<MusicRepositoryImpl> {
  private final Provider<MediaStoreDataSource> mediaStoreDataSourceProvider;

  private final Provider<PlaylistDao> playlistDaoProvider;

  public MusicRepositoryImpl_Factory(Provider<MediaStoreDataSource> mediaStoreDataSourceProvider,
      Provider<PlaylistDao> playlistDaoProvider) {
    this.mediaStoreDataSourceProvider = mediaStoreDataSourceProvider;
    this.playlistDaoProvider = playlistDaoProvider;
  }

  @Override
  public MusicRepositoryImpl get() {
    return newInstance(mediaStoreDataSourceProvider.get(), playlistDaoProvider.get());
  }

  public static MusicRepositoryImpl_Factory create(
      Provider<MediaStoreDataSource> mediaStoreDataSourceProvider,
      Provider<PlaylistDao> playlistDaoProvider) {
    return new MusicRepositoryImpl_Factory(mediaStoreDataSourceProvider, playlistDaoProvider);
  }

  public static MusicRepositoryImpl newInstance(MediaStoreDataSource mediaStoreDataSource,
      PlaylistDao playlistDao) {
    return new MusicRepositoryImpl(mediaStoreDataSource, playlistDao);
  }
}
