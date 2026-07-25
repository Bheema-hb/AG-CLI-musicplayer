package com.sonymusic.app.service;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class MediaControllerManagerImpl_Factory implements Factory<MediaControllerManagerImpl> {
  private final Provider<Context> contextProvider;

  public MediaControllerManagerImpl_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public MediaControllerManagerImpl get() {
    return newInstance(contextProvider.get());
  }

  public static MediaControllerManagerImpl_Factory create(Provider<Context> contextProvider) {
    return new MediaControllerManagerImpl_Factory(contextProvider);
  }

  public static MediaControllerManagerImpl newInstance(Context context) {
    return new MediaControllerManagerImpl(context);
  }
}
