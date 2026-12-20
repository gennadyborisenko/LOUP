package com.example.theloup.ui.screens.dashboard;

import com.example.theloup.data.repository.ActivityRepository;
import com.example.theloup.data.repository.EventRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<ActivityRepository> activityRepositoryProvider;

  private final Provider<EventRepository> eventRepositoryProvider;

  public DashboardViewModel_Factory(Provider<ActivityRepository> activityRepositoryProvider,
      Provider<EventRepository> eventRepositoryProvider) {
    this.activityRepositoryProvider = activityRepositoryProvider;
    this.eventRepositoryProvider = eventRepositoryProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(activityRepositoryProvider.get(), eventRepositoryProvider.get());
  }

  public static DashboardViewModel_Factory create(
      Provider<ActivityRepository> activityRepositoryProvider,
      Provider<EventRepository> eventRepositoryProvider) {
    return new DashboardViewModel_Factory(activityRepositoryProvider, eventRepositoryProvider);
  }

  public static DashboardViewModel newInstance(ActivityRepository activityRepository,
      EventRepository eventRepository) {
    return new DashboardViewModel(activityRepository, eventRepository);
  }
}
