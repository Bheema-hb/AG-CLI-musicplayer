package com.sonymusic.app.core.resiliency;

import com.sonymusic.app.domain.repository.PlaybackStateRepository;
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
public final class PlaybackStateRestorer_Factory implements Factory<PlaybackStateRestorer> {
  private final Provider<PlaybackStateRepository> repositoryProvider;

  public PlaybackStateRestorer_Factory(Provider<PlaybackStateRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public PlaybackStateRestorer get() {
    return newInstance(repositoryProvider.get());
  }

  public static PlaybackStateRestorer_Factory create(
      Provider<PlaybackStateRepository> repositoryProvider) {
    return new PlaybackStateRestorer_Factory(repositoryProvider);
  }

  public static PlaybackStateRestorer newInstance(PlaybackStateRepository repository) {
    return new PlaybackStateRestorer(repository);
  }
}
