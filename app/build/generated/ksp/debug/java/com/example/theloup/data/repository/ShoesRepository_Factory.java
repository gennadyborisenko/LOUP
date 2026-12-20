package com.example.theloup.data.repository;

import com.example.theloup.data.local.dao.ShoesDao;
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
public final class ShoesRepository_Factory implements Factory<ShoesRepository> {
  private final Provider<ShoesDao> shoesDaoProvider;

  public ShoesRepository_Factory(Provider<ShoesDao> shoesDaoProvider) {
    this.shoesDaoProvider = shoesDaoProvider;
  }

  @Override
  public ShoesRepository get() {
    return newInstance(shoesDaoProvider.get());
  }

  public static ShoesRepository_Factory create(Provider<ShoesDao> shoesDaoProvider) {
    return new ShoesRepository_Factory(shoesDaoProvider);
  }

  public static ShoesRepository newInstance(ShoesDao shoesDao) {
    return new ShoesRepository(shoesDao);
  }
}
