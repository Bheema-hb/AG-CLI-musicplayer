package com.sonymusic.app.di;

import android.content.Context;
import coil.ImageLoader;
import com.sonymusic.app.core.memory.MemoryManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class MemoryModule_ProvideMemoryManagerFactory implements Factory<MemoryManager> {
  private final Provider<Context> contextProvider;

  private final Provider<ImageLoader> imageLoaderProvider;

  public MemoryModule_ProvideMemoryManagerFactory(Provider<Context> contextProvider,
      Provider<ImageLoader> imageLoaderProvider) {
    this.contextProvider = contextProvider;
    this.imageLoaderProvider = imageLoaderProvider;
  }

  @Override
  public MemoryManager get() {
    return provideMemoryManager(contextProvider.get(), imageLoaderProvider.get());
  }

  public static MemoryModule_ProvideMemoryManagerFactory create(Provider<Context> contextProvider,
      Provider<ImageLoader> imageLoaderProvider) {
    return new MemoryModule_ProvideMemoryManagerFactory(contextProvider, imageLoaderProvider);
  }

  public static MemoryManager provideMemoryManager(Context context, ImageLoader imageLoader) {
    return Preconditions.checkNotNullFromProvides(MemoryModule.INSTANCE.provideMemoryManager(context, imageLoader));
  }
}
