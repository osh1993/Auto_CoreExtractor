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
public final class WhisperEngineImpl_Factory implements Factory<WhisperEngineImpl> {
  @Override
  public WhisperEngineImpl get() {
    return newInstance();
  }

  public static WhisperEngineImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WhisperEngineImpl newInstance() {
    return new WhisperEngineImpl();
  }

  private static final class InstanceHolder {
    private static final WhisperEngineImpl_Factory INSTANCE = new WhisperEngineImpl_Factory();
  }
}
