package com.autocoreextractor.di;

import com.autocoreextractor.data.local.AppDatabase;
import com.autocoreextractor.data.local.dao.TranscriptDao;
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
    "KotlinInternalInJava",
    "cast"
})
public final class DatabaseModule_ProvideTranscriptDaoFactory implements Factory<TranscriptDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideTranscriptDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public TranscriptDao get() {
    return provideTranscriptDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideTranscriptDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideTranscriptDaoFactory(databaseProvider);
  }

  public static TranscriptDao provideTranscriptDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideTranscriptDao(database));
  }
}
