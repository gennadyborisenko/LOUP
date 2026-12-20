package com.example.theloup.di;

import com.example.theloup.data.local.AppDatabase;
import com.example.theloup.data.local.dao.WellbeingDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideWellbeingDaoFactory implements Factory<WellbeingDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideWellbeingDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public WellbeingDao get() {
    return provideWellbeingDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideWellbeingDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideWellbeingDaoFactory(databaseProvider);
  }

  public static WellbeingDao provideWellbeingDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWellbeingDao(database));
  }
}
