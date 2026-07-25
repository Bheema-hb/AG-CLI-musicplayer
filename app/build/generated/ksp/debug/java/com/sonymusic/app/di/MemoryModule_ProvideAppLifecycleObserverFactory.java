package com.sonymusic.app.di;

import com.sonymusic.app.core.lifecycle.AppLifecycleObserver;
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
public final class MemoryModule_ProvideAppLifecycleObserverFactory implements Factory<AppLifecycleObserver> {
  @Override
  public AppLifecycleObserver get() {
    return provideAppLifecycleObserver();
  }

  public static MemoryModule_ProvideAppLifecycleObserverFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AppLifecycleObserver provideAppLifecycleObserver() {
    return Preconditions.checkNotNullFromProvides(MemoryModule.INSTANCE.provideAppLifecycleObserver());
  }

  private static final class InstanceHolder {
    private static final MemoryModule_ProvideAppLifecycleObserverFactory INSTANCE = new MemoryModule_ProvideAppLifecycleObserverFactory();
  }
}
