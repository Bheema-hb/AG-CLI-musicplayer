package com.sonymusic.app.di;

import com.sonymusic.app.core.memory.VisualizerMemoryGuard;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class MemoryModule_ProvideVisualizerMemoryGuardFactory implements Factory<VisualizerMemoryGuard> {
  @Override
  public VisualizerMemoryGuard get() {
    return provideVisualizerMemoryGuard();
  }

  public static MemoryModule_ProvideVisualizerMemoryGuardFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static VisualizerMemoryGuard provideVisualizerMemoryGuard() {
    return Preconditions.checkNotNullFromProvides(MemoryModule.INSTANCE.provideVisualizerMemoryGuard());
  }

  private static final class InstanceHolder {
    private static final MemoryModule_ProvideVisualizerMemoryGuardFactory INSTANCE = new MemoryModule_ProvideVisualizerMemoryGuardFactory();
  }
}
