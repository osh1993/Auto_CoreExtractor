package com.autocoreextractor.service;

import com.autocoreextractor.domain.audio.PlaudBleManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class AudioIngestionService_MembersInjector implements MembersInjector<AudioIngestionService> {
  private final Provider<PlaudBleManager> plaudBleManagerProvider;

  public AudioIngestionService_MembersInjector(Provider<PlaudBleManager> plaudBleManagerProvider) {
    this.plaudBleManagerProvider = plaudBleManagerProvider;
  }

  public static MembersInjector<AudioIngestionService> create(
      Provider<PlaudBleManager> plaudBleManagerProvider) {
    return new AudioIngestionService_MembersInjector(plaudBleManagerProvider);
  }

  @Override
  public void injectMembers(AudioIngestionService instance) {
    injectPlaudBleManager(instance, plaudBleManagerProvider.get());
  }

  @InjectedFieldSignature("com.autocoreextractor.service.AudioIngestionService.plaudBleManager")
  public static void injectPlaudBleManager(AudioIngestionService instance,
      PlaudBleManager plaudBleManager) {
    instance.plaudBleManager = plaudBleManager;
  }
}
