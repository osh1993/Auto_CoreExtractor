package com.autocoreextractor.domain.quota;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class QuotaTracker_Factory implements Factory<QuotaTracker> {
  private final Provider<Context> contextProvider;

  public QuotaTracker_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public QuotaTracker get() {
    return newInstance(contextProvider.get());
  }

  public static QuotaTracker_Factory create(Provider<Context> contextProvider) {
    return new QuotaTracker_Factory(contextProvider);
  }

  public static QuotaTracker newInstance(Context context) {
    return new QuotaTracker(context);
  }
}
