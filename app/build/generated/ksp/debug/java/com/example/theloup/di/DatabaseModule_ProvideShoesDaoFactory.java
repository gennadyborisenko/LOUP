package com.example.theloup.di;

import com.example.theloup.data.local.AppDatabase;
import com.example.theloup.data.local.dao.ShoesDao;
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
public final class DatabaseModule_ProvideShoesDaoFactory implements Factory<ShoesDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideShoesDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ShoesDao get() {
    return provideShoesDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideShoesDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideShoesDaoFactory(databaseProvider);
  }

  public static ShoesDao provideShoesDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideShoesDao(database));
  }
}
