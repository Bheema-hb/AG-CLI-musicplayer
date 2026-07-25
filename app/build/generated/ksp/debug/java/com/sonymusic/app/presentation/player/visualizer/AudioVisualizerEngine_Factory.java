package com.sonymusic.app.presentation.player.visualizer;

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
public final class AudioVisualizerEngine_Factory implements Factory<AudioVisualizerEngine> {
  private final Provider<SimulatedVisualizerEngine> simulatedVisualizerEngineProvider;

  public AudioVisualizerEngine_Factory(
      Provider<SimulatedVisualizerEngine> simulatedVisualizerEngineProvider) {
    this.simulatedVisualizerEngineProvider = simulatedVisualizerEngineProvider;
  }

  @Override
  public AudioVisualizerEngine get() {
    return newInstance(simulatedVisualizerEngineProvider.get());
  }

  public static AudioVisualizerEngine_Factory create(
      Provider<SimulatedVisualizerEngine> simulatedVisualizerEngineProvider) {
    return new AudioVisualizerEngine_Factory(simulatedVisualizerEngineProvider);
  }

  public static AudioVisualizerEngine newInstance(
      SimulatedVisualizerEngine simulatedVisualizerEngine) {
    return new AudioVisualizerEngine(simulatedVisualizerEngine);
  }
}
