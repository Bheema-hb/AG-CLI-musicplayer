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
public final class AppLifecycleObserver_Factory implements Factory<AppLifecycleObserver> {
  @Override
  public AppLifecycleObserver get() {
    return newInstance();
  }

  public static AppLifecycleObserver_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AppLifecycleObserver newInstance() {
    return new AppLifecycleObserver();
  }

  private static final class InstanceHolder {
    private static final AppLifecycleObserver_Factory INSTANCE = new AppLifecycleObserver_Factory();
  }
}
