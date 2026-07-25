package com.sonymusic.app.core.resiliency;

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
public final class BecomingNoisyReceiver_Factory implements Factory<BecomingNoisyReceiver> {
  @Override
  public BecomingNoisyReceiver get() {
    return newInstance();
  }

  public static BecomingNoisyReceiver_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static BecomingNoisyReceiver newInstance() {
    return new BecomingNoisyReceiver();
  }

  private static final class InstanceHolder {
    private static final BecomingNoisyReceiver_Factory INSTANCE = new BecomingNoisyReceiver_Factory();
  }
}
