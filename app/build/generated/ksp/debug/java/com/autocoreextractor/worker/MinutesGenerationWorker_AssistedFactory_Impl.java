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
public final class MinutesGenerationWorker_AssistedFactory_Impl implements MinutesGenerationWorker_AssistedFactory {
  private final MinutesGenerationWorker_Factory delegateFactory;

  MinutesGenerationWorker_AssistedFactory_Impl(MinutesGenerationWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public MinutesGenerationWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<MinutesGenerationWorker_AssistedFactory> create(
      MinutesGenerationWorker_Factory delegateFactory) {
    return InstanceFactory.create(new MinutesGenerationWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<MinutesGenerationWorker_AssistedFactory> createFactoryProvider(
      MinutesGenerationWorker_Factory delegateFactory) {
    return InstanceFactory.create(new MinutesGenerationWorker_AssistedFactory_Impl(delegateFactory));
  }
}
