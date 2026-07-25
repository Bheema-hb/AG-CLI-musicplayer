package com.sonymusic.app.di;

import com.sonymusic.app.core.database.dao.PlaybackStateDao;
import com.sonymusic.app.domain.repository.PlaybackStateRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class ResiliencyModule_ProvidePlaybackStateRepositoryFactory implements Factory<PlaybackStateRepository> {
  private final Provider<PlaybackStateDao> playbackStateDaoProvider;

  public ResiliencyModule_ProvidePlaybackStateRepositoryFactory(
      Provider<PlaybackStateDao> playbackStateDaoProvider) {
    this.playbackStateDaoProvider = playbackStateDaoProvider;
  }

  @Override
  public PlaybackStateRepository get() {
    return providePlaybackStateRepository(playbackStateDaoProvider.get());
  }

  public static ResiliencyModule_ProvidePlaybackStateRepositoryFactory create(
      Provider<PlaybackStateDao> playbackStateDaoProvider) {
    return new ResiliencyModule_ProvidePlaybackStateRepositoryFactory(playbackStateDaoProvider);
  }

  public static PlaybackStateRepository providePlaybackStateRepository(
      PlaybackStateDao playbackStateDao) {
    return Preconditions.checkNotNullFromProvides(ResiliencyModule.INSTANCE.providePlaybackStateRepository(playbackStateDao));
  }
}
