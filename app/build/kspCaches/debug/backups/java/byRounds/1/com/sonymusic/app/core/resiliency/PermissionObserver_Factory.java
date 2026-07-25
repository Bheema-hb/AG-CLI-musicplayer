package com.sonymusic.app.core.resiliency;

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
public final class PermissionObserver_Factory implements Factory<PermissionObserver> {
  private final Provider<Context> contextProvider;

  public PermissionObserver_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public PermissionObserver get() {
    return newInstance(contextProvider.get());
  }

  public static PermissionObserver_Factory create(Provider<Context> contextProvider) {
    return new PermissionObserver_Factory(contextProvider);
  }

  public static PermissionObserver newInstance(Context context) {
    return new PermissionObserver(context);
  }
}
