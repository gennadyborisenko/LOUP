package com.example.theloup.data.repository;

import com.example.theloup.data.local.dao.ActivityDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ActivityRepository_Factory implements Factory<ActivityRepository> {
  private final Provider<ActivityDao> activityDaoProvider;

  public ActivityRepository_Factory(Provider<ActivityDao> activityDaoProvider) {
    this.activityDaoProvider = activityDaoProvider;
  }

  @Override
  public ActivityRepository get() {
    return newInstance(activityDaoProvider.get());
  }

  public static ActivityRepository_Factory create(Provider<ActivityDao> activityDaoProvider) {
    return new ActivityRepository_Factory(activityDaoProvider);
  }

  public static ActivityRepository newInstance(ActivityDao activityDao) {
    return new ActivityRepository(activityDao);
  }
}
