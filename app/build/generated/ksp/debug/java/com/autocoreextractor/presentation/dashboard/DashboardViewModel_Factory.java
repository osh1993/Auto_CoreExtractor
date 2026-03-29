package com.autocoreextractor.presentation.dashboard;

import com.autocoreextractor.data.local.dao.TranscriptDao;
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
    "KotlinInternalInJava",
    "cast"
})
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<TranscriptDao> transcriptDaoProvider;

  public DashboardViewModel_Factory(Provider<TranscriptDao> transcriptDaoProvider) {
    this.transcriptDaoProvider = transcriptDaoProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(transcriptDaoProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<TranscriptDao> transcriptDaoProvider) {
    return new DashboardViewModel_Factory(transcriptDaoProvider);
  }

  public static DashboardViewModel newInstance(TranscriptDao transcriptDao) {
    return new DashboardViewModel(transcriptDao);
  }
}
