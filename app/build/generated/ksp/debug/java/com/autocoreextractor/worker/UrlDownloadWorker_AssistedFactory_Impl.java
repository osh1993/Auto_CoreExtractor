package com.autocoreextractor.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class UrlDownloadWorker_AssistedFactory_Impl implements UrlDownloadWorker_AssistedFactory {
  private final UrlDownloadWorker_Factory delegateFactory;

  UrlDownloadWorker_AssistedFactory_Impl(UrlDownloadWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public UrlDownloadWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<UrlDownloadWorker_AssistedFactory> create(
      UrlDownloadWorker_Factory delegateFactory) {
    return InstanceFactory.create(new UrlDownloadWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<UrlDownloadWorker_AssistedFactory> createFactoryProvider(
      UrlDownloadWorker_Factory delegateFactory) {
    return InstanceFactory.create(new UrlDownloadWorker_AssistedFactory_Impl(delegateFactory));
  }
}
