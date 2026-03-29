package com.autocoreextractor.data.audio;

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
public final class PlaudBleManagerImpl_Factory implements Factory<PlaudBleManagerImpl> {
  @Override
  public PlaudBleManagerImpl get() {
    return newInstance();
  }

  public static PlaudBleManagerImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static PlaudBleManagerImpl newInstance() {
    return new PlaudBleManagerImpl();
  }

  private static final class InstanceHolder {
    private static final PlaudBleManagerImpl_Factory INSTANCE = new PlaudBleManagerImpl_Factory();
  }
}
