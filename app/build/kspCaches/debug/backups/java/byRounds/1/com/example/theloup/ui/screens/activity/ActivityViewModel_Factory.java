package com.example.theloup.ui.screens.activity;

import android.content.Context;
import com.example.theloup.tracking.TrackingStateHolder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ActivityViewModel_Factory implements Factory<ActivityViewModel> {
  private final Provider<TrackingStateHolder> stateHolderProvider;

  private final Provider<Context> contextProvider;

  public ActivityViewModel_Factory(Provider<TrackingStateHolder> stateHolderProvider,
      Provider<Context> contextProvider) {
    this.stateHolderProvider = stateHolderProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ActivityViewModel get() {
    return newInstance(stateHolderProvider.get(), contextProvider.get());
  }

  public static ActivityViewModel_Factory create(Provider<TrackingStateHolder> stateHolderProvider,
      Provider<Context> contextProvider) {
    return new ActivityViewModel_Factory(stateHolderProvider, contextProvider);
  }

  public static ActivityViewModel newInstance(TrackingStateHolder stateHolder, Context context) {
    return new ActivityViewModel(stateHolder, context);
  }
}
