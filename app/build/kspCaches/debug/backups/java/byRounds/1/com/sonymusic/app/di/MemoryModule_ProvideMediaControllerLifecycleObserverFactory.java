package com.sonymusic.app.di;

import com.sonymusic.app.core.lifecycle.MediaControllerLifecycleObserver;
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
public final class MemoryModule_ProvideMediaControllerLifecycleObserverFactory implements Factory<MediaControllerLifecycleObserver> {
  @Override
  public MediaControllerLifecycleObserver get() {
    return provideMediaControllerLifecycleObserver();
  }

  public static MemoryModule_ProvideMediaControllerLifecycleObserverFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MediaControllerLifecycleObserver provideMediaControllerLifecycleObserver() {
    return Preconditions.checkNotNullFromProvides(MemoryModule.INSTANCE.provideMediaControllerLifecycleObserver());
  }

  private static final class InstanceHolder {
    private static final MemoryModule_ProvideMediaControllerLifecycleObserverFactory INSTANCE = new MemoryModule_ProvideMediaControllerLifecycleObserverFactory();
  }
}
