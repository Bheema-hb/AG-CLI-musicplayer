package com.sonymusic.app.di;

import com.sonymusic.app.core.database.AppDatabase;
import com.sonymusic.app.core.database.dao.PlaybackStateDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class ResiliencyModule_ProvidePlaybackStateDaoFactory implements Factory<PlaybackStateDao> {
  private final Provider<AppDatabase> databaseProvider;

  public ResiliencyModule_ProvidePlaybackStateDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PlaybackStateDao get() {
    return providePlaybackStateDao(databaseProvider.get());
  }

  public static ResiliencyModule_ProvidePlaybackStateDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new ResiliencyModule_ProvidePlaybackStateDaoFactory(databaseProvider);
  }

  public static PlaybackStateDao providePlaybackStateDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(ResiliencyModule.INSTANCE.providePlaybackStateDao(database));
  }
}
