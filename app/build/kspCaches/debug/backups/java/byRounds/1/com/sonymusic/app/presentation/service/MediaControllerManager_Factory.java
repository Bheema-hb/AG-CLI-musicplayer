package com.sonymusic.app.presentation.service;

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
public final class MediaControllerManager_Factory implements Factory<MediaControllerManager> {
  @Override
  public MediaControllerManager get() {
    return newInstance();
  }

  public static MediaControllerManager_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static MediaControllerManager newInstance() {
    return new MediaControllerManager();
  }

  private static final class InstanceHolder {
    private static final MediaControllerManager_Factory INSTANCE = new MediaControllerManager_Factory();
  }
}
