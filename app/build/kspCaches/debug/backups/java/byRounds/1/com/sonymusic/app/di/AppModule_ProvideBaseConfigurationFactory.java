package com.sonymusic.app.di;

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
public final class AppModule_ProvideBaseConfigurationFactory implements Factory<String> {
  @Override
  public String get() {
    return provideBaseConfiguration();
  }

  public static AppModule_ProvideBaseConfigurationFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static String provideBaseConfiguration() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideBaseConfiguration());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideBaseConfigurationFactory INSTANCE = new AppModule_ProvideBaseConfigurationFactory();
  }
}
