package com.autocoreextractor.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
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
public final class TranscriptionWorker_Factory {
  public TranscriptionWorker_Factory() {
  }

  public TranscriptionWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params);
  }

  public static TranscriptionWorker_Factory create() {
    return new TranscriptionWorker_Factory();
  }

  public static TranscriptionWorker newInstance(Context context, WorkerParameters params) {
    return new TranscriptionWorker(context, params);
  }
}
