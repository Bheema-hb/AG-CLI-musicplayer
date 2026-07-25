package com.sonymusic.app;

import com.sonymusic.app.core.lifecycle.AppLifecycleObserver;
import com.sonymusic.app.core.memory.MemoryManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SonyMusicApplication_MembersInjector implements MembersInjector<SonyMusicApplication> {
  private final Provider<MemoryManager> memoryManagerProvider;

  private final Provider<AppLifecycleObserver> appLifecycleObserverProvider;

  public SonyMusicApplication_MembersInjector(Provider<MemoryManager> memoryManagerProvider,
      Provider<AppLifecycleObserver> appLifecycleObserverProvider) {
    this.memoryManagerProvider = memoryManagerProvider;
    this.appLifecycleObserverProvider = appLifecycleObserverProvider;
  }

  public static MembersInjector<SonyMusicApplication> create(
      Provider<MemoryManager> memoryManagerProvider,
      Provider<AppLifecycleObserver> appLifecycleObserverProvider) {
    return new SonyMusicApplication_MembersInjector(memoryManagerProvider, appLifecycleObserverProvider);
  }

  @Override
  public void injectMembers(SonyMusicApplication instance) {
    injectMemoryManager(instance, memoryManagerProvider.get());
    injectAppLifecycleObserver(instance, appLifecycleObserverProvider.get());
  }

  @InjectedFieldSignature("com.sonymusic.app.SonyMusicApplication.memoryManager")
  public static void injectMemoryManager(SonyMusicApplication instance,
      MemoryManager memoryManager) {
    instance.memoryManager = memoryManager;
  }

  @InjectedFieldSignature("com.sonymusic.app.SonyMusicApplication.appLifecycleObserver")
  public static void injectAppLifecycleObserver(SonyMusicApplication instance,
      AppLifecycleObserver appLifecycleObserver) {
    instance.appLifecycleObserver = appLifecycleObserver;
  }
}
