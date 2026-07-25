package com.sonymusic.app.core.lifecycle;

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
public final class MediaControllerLifecycleObserver_Factory implements Factory<MediaControllerLifecycleObserver> {
  @Override
  public MediaControllerLifecycleObserver get() {
    return newInstance();
  }

  public static MediaControllerLifecycleObserver_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MediaControllerLifecycleObserver newInstance() {
    return new MediaControllerLifecycleObserver();
  }

  private static final class InstanceHolder {
    private static final MediaControllerLifecycleObserver_Factory INSTANCE = new MediaControllerLifecycleObserver_Factory();
  }
}
