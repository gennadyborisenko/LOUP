package com.example.theloup.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class CompetitionsRepository_Factory implements Factory<CompetitionsRepository> {
  @Override
  public CompetitionsRepository get() {
    return newInstance();
  }

  public static CompetitionsRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CompetitionsRepository newInstance() {
    return new CompetitionsRepository();
  }

  private static final class InstanceHolder {
    private static final CompetitionsRepository_Factory INSTANCE = new CompetitionsRepository_Factory();
  }
}
