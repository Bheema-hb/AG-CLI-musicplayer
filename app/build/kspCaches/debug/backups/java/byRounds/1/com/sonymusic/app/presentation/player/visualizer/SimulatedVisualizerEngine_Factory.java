package com.sonymusic.app.presentation.player.visualizer;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class SimulatedVisualizerEngine_Factory implements Factory<SimulatedVisualizerEngine> {
  @Override
  public SimulatedVisualizerEngine get() {
    return newInstance();
  }

  public static SimulatedVisualizerEngine_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SimulatedVisualizerEngine newInstance() {
    return new SimulatedVisualizerEngine();
  }

  private static final class InstanceHolder {
    private static final SimulatedVisualizerEngine_Factory INSTANCE = new SimulatedVisualizerEngine_Factory();
  }
}
