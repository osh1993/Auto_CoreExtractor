package com.autocoreextractor.presentation.viewer;

import androidx.lifecycle.SavedStateHandle;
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
public final class MarkdownViewerViewModel_Factory implements Factory<MarkdownViewerViewModel> {
  private final Provider<TranscriptDao> transcriptDaoProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public MarkdownViewerViewModel_Factory(Provider<TranscriptDao> transcriptDaoProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.transcriptDaoProvider = transcriptDaoProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public MarkdownViewerViewModel get() {
    return newInstance(transcriptDaoProvider.get(), savedStateHandleProvider.get());
  }

  public static MarkdownViewerViewModel_Factory create(
      Provider<TranscriptDao> transcriptDaoProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new MarkdownViewerViewModel_Factory(transcriptDaoProvider, savedStateHandleProvider);
  }

  public static MarkdownViewerViewModel newInstance(TranscriptDao transcriptDao,
      SavedStateHandle savedStateHandle) {
    return new MarkdownViewerViewModel(transcriptDao, savedStateHandle);
  }
}
