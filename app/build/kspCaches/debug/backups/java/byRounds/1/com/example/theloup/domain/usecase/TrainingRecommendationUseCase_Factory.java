package com.example.theloup.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class TrainingRecommendationUseCase_Factory implements Factory<TrainingRecommendationUseCase> {
  @Override
  public TrainingRecommendationUseCase get() {
    return newInstance();
  }

  public static TrainingRecommendationUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TrainingRecommendationUseCase newInstance() {
    return new TrainingRecommendationUseCase();
  }

  private static final class InstanceHolder {
    private static final TrainingRecommendationUseCase_Factory INSTANCE = new TrainingRecommendationUseCase_Factory();
  }
}
