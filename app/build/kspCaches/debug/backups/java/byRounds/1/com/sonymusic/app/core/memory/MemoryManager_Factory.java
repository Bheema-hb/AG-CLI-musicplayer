package com.sonymusic.app.core.memory;

import android.content.Context;
import coil.ImageLoader;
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
public final class MemoryManager_Factory implements Factory<MemoryManager> {
  private final Provider<Context> contextProvider;

  private final Provider<ImageLoader> imageLoaderProvider;

  public MemoryManager_Factory(Provider<Context> contextProvider,
      Provider<ImageLoader> imageLoaderProvider) {
    this.contextProvider = contextProvider;
    this.imageLoaderProvider = imageLoaderProvider;
  }

  @Override
  public MemoryManager get() {
    return newInstance(contextProvider.get(), imageLoaderProvider.get());
  }

  public static MemoryManager_Factory create(Provider<Context> contextProvider,
      Provider<ImageLoader> imageLoaderProvider) {
    return new MemoryManager_Factory(contextProvider, imageLoaderProvider);
  }

  public static MemoryManager newInstance(Context context, ImageLoader imageLoader) {
    return new MemoryManager(context, imageLoader);
  }
}
