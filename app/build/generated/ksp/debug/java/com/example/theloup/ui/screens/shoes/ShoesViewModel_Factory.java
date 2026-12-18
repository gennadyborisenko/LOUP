package com.example.theloup.ui.screens.shoes;

import com.example.theloup.data.repository.ShoesRepository;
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
public final class ShoesViewModel_Factory implements Factory<ShoesViewModel> {
  private final Provider<ShoesRepository> shoesRepositoryProvider;

  public ShoesViewModel_Factory(Provider<ShoesRepository> shoesRepositoryProvider) {
    this.shoesRepositoryProvider = shoesRepositoryProvider;
  }

  @Override
  public ShoesViewModel get() {
    return newInstance(shoesRepositoryProvider.get());
  }

  public static ShoesViewModel_Factory create(Provider<ShoesRepository> shoesRepositoryProvider) {
    return new ShoesViewModel_Factory(shoesRepositoryProvider);
  }

  public static ShoesViewModel newInstance(ShoesRepository shoesRepository) {
    return new ShoesViewModel(shoesRepository);
  }
}
