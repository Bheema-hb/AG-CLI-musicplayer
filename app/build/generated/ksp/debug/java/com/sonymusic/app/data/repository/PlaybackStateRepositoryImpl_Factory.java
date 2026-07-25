package com.sonymusic.app.data.repository;

import com.sonymusic.app.core.database.dao.PlaybackStateDao;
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
public final class PlaybackStateRepositoryImpl_Factory implements Factory<PlaybackStateRepositoryImpl> {
  private final Provider<PlaybackStateDao> playbackStateDaoProvider;

  public PlaybackStateRepositoryImpl_Factory(Provider<PlaybackStateDao> playbackStateDaoProvider) {
    this.playbackStateDaoProvider = playbackStateDaoProvider;
  }

  @Override
  public PlaybackStateRepositoryImpl get() {
    return newInstance(playbackStateDaoProvider.get());
  }

  public static PlaybackStateRepositoryImpl_Factory create(
      Provider<PlaybackStateDao> playbackStateDaoProvider) {
    return new PlaybackStateRepositoryImpl_Factory(playbackStateDaoProvider);
  }

  public static PlaybackStateRepositoryImpl newInstance(PlaybackStateDao playbackStateDao) {
    return new PlaybackStateRepositoryImpl(playbackStateDao);
  }
}
