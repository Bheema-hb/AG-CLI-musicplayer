package com.sonymusic.app.presentation.player;

import com.sonymusic.app.presentation.player.visualizer.VisualizerEngine;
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
  private final Provider<VisualizerEngine> visualizerEngineProvider;

  public PlayerViewModel_Factory(Provider<VisualizerEngine> visualizerEngineProvider) {
    this.visualizerEngineProvider = visualizerEngineProvider;
  }

  @Override
  public PlayerViewModel get() {
    return newInstance(visualizerEngineProvider.get());
  }

  public static PlayerViewModel_Factory create(
      Provider<VisualizerEngine> visualizerEngineProvider) {
    return new PlayerViewModel_Factory(visualizerEngineProvider);
  }

  public static PlayerViewModel newInstance(VisualizerEngine visualizerEngine) {
    return new PlayerViewModel(visualizerEngine);
  }
}
