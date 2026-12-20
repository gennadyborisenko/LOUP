package com.example.theloup.data.repository;

import com.example.theloup.data.local.dao.WellbeingDao;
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
public final class WellbeingRepository_Factory implements Factory<WellbeingRepository> {
  private final Provider<WellbeingDao> daoProvider;

  public WellbeingRepository_Factory(Provider<WellbeingDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public WellbeingRepository get() {
    return newInstance(daoProvider.get());
  }

  public static WellbeingRepository_Factory create(Provider<WellbeingDao> daoProvider) {
    return new WellbeingRepository_Factory(daoProvider);
  }

  public static WellbeingRepository newInstance(WellbeingDao dao) {
    return new WellbeingRepository(dao);
  }
}
