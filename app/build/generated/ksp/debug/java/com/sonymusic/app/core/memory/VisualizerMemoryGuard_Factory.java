package com.sonymusic.app.core.memory;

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
public final class VisualizerMemoryGuard_Factory implements Factory<VisualizerMemoryGuard> {
  @Override
  public VisualizerMemoryGuard get() {
    return newInstance();
  }

  public static VisualizerMemoryGuard_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static VisualizerMemoryGuard newInstance() {
    return new VisualizerMemoryGuard();
  }

  private static final class InstanceHolder {
    private static final VisualizerMemoryGuard_Factory INSTANCE = new VisualizerMemoryGuard_Factory();
  }
}
