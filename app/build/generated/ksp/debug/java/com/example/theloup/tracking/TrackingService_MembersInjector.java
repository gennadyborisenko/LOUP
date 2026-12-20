package com.example.theloup.tracking;

import com.example.theloup.data.repository.ActivityRepository;
import com.example.theloup.data.repository.ShoesRepository;
import com.google.android.gms.location.FusedLocationProviderClient;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class TrackingService_MembersInjector implements MembersInjector<TrackingService> {
  private final Provider<FusedLocationProviderClient> fusedLocationClientProvider;

  private final Provider<ActivityRepository> activityRepositoryProvider;

  private final Provider<ShoesRepository> shoesRepositoryProvider;

  private final Provider<TrackingStateHolder> stateHolderProvider;

  public TrackingService_MembersInjector(
      Provider<FusedLocationProviderClient> fusedLocationClientProvider,
      Provider<ActivityRepository> activityRepositoryProvider,
      Provider<ShoesRepository> shoesRepositoryProvider,
      Provider<TrackingStateHolder> stateHolderProvider) {
    this.fusedLocationClientProvider = fusedLocationClientProvider;
    this.activityRepositoryProvider = activityRepositoryProvider;
    this.shoesRepositoryProvider = shoesRepositoryProvider;
    this.stateHolderProvider = stateHolderProvider;
  }

  public static MembersInjector<TrackingService> create(
      Provider<FusedLocationProviderClient> fusedLocationClientProvider,
      Provider<ActivityRepository> activityRepositoryProvider,
      Provider<ShoesRepository> shoesRepositoryProvider,
      Provider<TrackingStateHolder> stateHolderProvider) {
    return new TrackingService_MembersInjector(fusedLocationClientProvider, activityRepositoryProvider, shoesRepositoryProvider, stateHolderProvider);
  }

  @Override
  public void injectMembers(TrackingService instance) {
    injectFusedLocationClient(instance, fusedLocationClientProvider.get());
    injectActivityRepository(instance, activityRepositoryProvider.get());
    injectShoesRepository(instance, shoesRepositoryProvider.get());
    injectStateHolder(instance, stateHolderProvider.get());
  }

  @InjectedFieldSignature("com.example.theloup.tracking.TrackingService.fusedLocationClient")
  public static void injectFusedLocationClient(TrackingService instance,
      FusedLocationProviderClient fusedLocationClient) {
    instance.fusedLocationClient = fusedLocationClient;
  }

  @InjectedFieldSignature("com.example.theloup.tracking.TrackingService.activityRepository")
  public static void injectActivityRepository(TrackingService instance,
      ActivityRepository activityRepository) {
    instance.activityRepository = activityRepository;
  }

  @InjectedFieldSignature("com.example.theloup.tracking.TrackingService.shoesRepository")
  public static void injectShoesRepository(TrackingService instance,
      ShoesRepository shoesRepository) {
    instance.shoesRepository = shoesRepository;
  }

  @InjectedFieldSignature("com.example.theloup.tracking.TrackingService.stateHolder")
  public static void injectStateHolder(TrackingService instance, TrackingStateHolder stateHolder) {
    instance.stateHolder = stateHolder;
  }
}
