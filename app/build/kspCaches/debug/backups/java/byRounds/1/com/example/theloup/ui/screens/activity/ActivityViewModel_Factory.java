package com.example.theloup.ui.screens.activity;

import com.example.theloup.data.repository.ActivityRepository;
import com.example.theloup.data.repository.ShoesRepository;
import com.google.android.gms.location.FusedLocationProviderClient;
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
public final class ActivityViewModel_Factory implements Factory<ActivityViewModel> {
  private final Provider<ActivityRepository> repositoryProvider;

  private final Provider<ShoesRepository> shoesRepositoryProvider;

  private final Provider<FusedLocationProviderClient> fusedLocationClientProvider;

  public ActivityViewModel_Factory(Provider<ActivityRepository> repositoryProvider,
      Provider<ShoesRepository> shoesRepositoryProvider,
      Provider<FusedLocationProviderClient> fusedLocationClientProvider) {
    this.repositoryProvider = repositoryProvider;
    this.shoesRepositoryProvider = shoesRepositoryProvider;
    this.fusedLocationClientProvider = fusedLocationClientProvider;
  }

  @Override
  public ActivityViewModel get() {
    return newInstance(repositoryProvider.get(), shoesRepositoryProvider.get(), fusedLocationClientProvider.get());
  }

  public static ActivityViewModel_Factory create(Provider<ActivityRepository> repositoryProvider,
      Provider<ShoesRepository> shoesRepositoryProvider,
      Provider<FusedLocationProviderClient> fusedLocationClientProvider) {
    return new ActivityViewModel_Factory(repositoryProvider, shoesRepositoryProvider, fusedLocationClientProvider);
  }

  public static ActivityViewModel newInstance(ActivityRepository repository,
      ShoesRepository shoesRepository, FusedLocationProviderClient fusedLocationClient) {
    return new ActivityViewModel(repository, shoesRepository, fusedLocationClient);
  }
}
