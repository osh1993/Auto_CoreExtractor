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
public final class MinutesGenerationWorker_Factory {
  public MinutesGenerationWorker_Factory() {
  }

  public MinutesGenerationWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params);
  }

  public static MinutesGenerationWorker_Factory create() {
    return new MinutesGenerationWorker_Factory();
  }

  public static MinutesGenerationWorker newInstance(Context context, WorkerParameters params) {
    return new MinutesGenerationWorker(context, params);
  }
}
