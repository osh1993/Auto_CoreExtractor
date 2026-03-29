package com.autocoreextractor.data.minutes;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class GeminiMinutesEngineImpl_Factory implements Factory<GeminiMinutesEngineImpl> {
  @Override
  public GeminiMinutesEngineImpl get() {
    return newInstance();
  }

  public static GeminiMinutesEngineImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GeminiMinutesEngineImpl newInstance() {
    return new GeminiMinutesEngineImpl();
  }

  private static final class InstanceHolder {
    private static final GeminiMinutesEngineImpl_Factory INSTANCE = new GeminiMinutesEngineImpl_Factory();
  }
}
