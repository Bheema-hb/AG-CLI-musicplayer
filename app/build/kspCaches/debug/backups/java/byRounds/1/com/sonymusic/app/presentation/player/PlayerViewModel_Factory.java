package com.sonymusic.app.presentation.player;

import com.sonymusic.app.presentation.service.MediaControllerManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class PlayerViewModel_Factory implements Factory<PlayerViewModel> {
  private final Provider<MediaControllerManager> mediaControllerManagerProvider;

  public PlayerViewModel_Factory(Provider<MediaControllerManager> mediaControllerManagerProvider) {
    this.mediaControllerManagerProvider = mediaControllerManagerProvider;
  }

  @Override
  public PlayerViewModel get() {
    return newInstance(mediaControllerManagerProvider.get());
  }

  public static PlayerViewModel_Factory create(
      Provider<MediaControllerManager> mediaControllerManagerProvider) {
    return new PlayerViewModel_Factory(mediaControllerManagerProvider);
  }

  public static PlayerViewModel newInstance(MediaControllerManager mediaControllerManager) {
    return new PlayerViewModel(mediaControllerManager);
  }
}
