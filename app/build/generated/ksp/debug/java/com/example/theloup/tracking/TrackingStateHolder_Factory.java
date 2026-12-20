package com.example.theloup.tracking;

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
public final class TrackingStateHolder_Factory implements Factory<TrackingStateHolder> {
  @Override
  public TrackingStateHolder get() {
    return newInstance();
  }

  public static TrackingStateHolder_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TrackingStateHolder newInstance() {
    return new TrackingStateHolder();
  }

  private static final class InstanceHolder {
    private static final TrackingStateHolder_Factory INSTANCE = new TrackingStateHolder_Factory();
  }
}
