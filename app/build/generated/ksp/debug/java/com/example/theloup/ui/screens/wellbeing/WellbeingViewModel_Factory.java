package com.example.theloup.ui.screens.wellbeing;

import com.example.theloup.data.repository.WellbeingRepository;
import com.example.theloup.domain.usecase.TrainingRecommendationUseCase;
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
public final class WellbeingViewModel_Factory implements Factory<WellbeingViewModel> {
  private final Provider<WellbeingRepository> repositoryProvider;

  private final Provider<TrainingRecommendationUseCase> recommendationUseCaseProvider;

  public WellbeingViewModel_Factory(Provider<WellbeingRepository> repositoryProvider,
      Provider<TrainingRecommendationUseCase> recommendationUseCaseProvider) {
    this.repositoryProvider = repositoryProvider;
    this.recommendationUseCaseProvider = recommendationUseCaseProvider;
  }

  @Override
  public WellbeingViewModel get() {
    return newInstance(repositoryProvider.get(), recommendationUseCaseProvider.get());
  }

  public static WellbeingViewModel_Factory create(Provider<WellbeingRepository> repositoryProvider,
      Provider<TrainingRecommendationUseCase> recommendationUseCaseProvider) {
    return new WellbeingViewModel_Factory(repositoryProvider, recommendationUseCaseProvider);
  }

  public static WellbeingViewModel newInstance(WellbeingRepository repository,
      TrainingRecommendationUseCase recommendationUseCase) {
    return new WellbeingViewModel(repository, recommendationUseCase);
  }
}
