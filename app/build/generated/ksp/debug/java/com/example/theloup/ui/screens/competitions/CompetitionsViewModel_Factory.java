package com.example.theloup.ui.screens.competitions;

import com.example.theloup.domain.usecase.GetCompetitionsUseCase;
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
public final class CompetitionsViewModel_Factory implements Factory<CompetitionsViewModel> {
  private final Provider<GetCompetitionsUseCase> getCompetitionsProvider;

  public CompetitionsViewModel_Factory(Provider<GetCompetitionsUseCase> getCompetitionsProvider) {
    this.getCompetitionsProvider = getCompetitionsProvider;
  }

  @Override
  public CompetitionsViewModel get() {
    return newInstance(getCompetitionsProvider.get());
  }

  public static CompetitionsViewModel_Factory create(
      Provider<GetCompetitionsUseCase> getCompetitionsProvider) {
    return new CompetitionsViewModel_Factory(getCompetitionsProvider);
  }

  public static CompetitionsViewModel newInstance(GetCompetitionsUseCase getCompetitions) {
    return new CompetitionsViewModel(getCompetitions);
  }
}
