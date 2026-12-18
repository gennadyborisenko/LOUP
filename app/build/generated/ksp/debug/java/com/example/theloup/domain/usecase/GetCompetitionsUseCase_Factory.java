package com.example.theloup.domain.usecase;

import com.example.theloup.data.repository.CompetitionsRepository;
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
public final class GetCompetitionsUseCase_Factory implements Factory<GetCompetitionsUseCase> {
  private final Provider<CompetitionsRepository> repositoryProvider;

  public GetCompetitionsUseCase_Factory(Provider<CompetitionsRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetCompetitionsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetCompetitionsUseCase_Factory create(
      Provider<CompetitionsRepository> repositoryProvider) {
    return new GetCompetitionsUseCase_Factory(repositoryProvider);
  }

  public static GetCompetitionsUseCase newInstance(CompetitionsRepository repository) {
    return new GetCompetitionsUseCase(repository);
  }
}
