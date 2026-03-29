package com.autocoreextractor.data.stt;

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
public final class GeminiSTTEngineImpl_Factory implements Factory<GeminiSTTEngineImpl> {
  @Override
  public GeminiSTTEngineImpl get() {
    return newInstance();
  }

  public static GeminiSTTEngineImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static GeminiSTTEngineImpl newInstance() {
    return new GeminiSTTEngineImpl();
  }

  private static final class InstanceHolder {
    private static final GeminiSTTEngineImpl_Factory INSTANCE = new GeminiSTTEngineImpl_Factory();
  }
}
