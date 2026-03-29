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
public final class UrlDownloadWorker_Factory {
  public UrlDownloadWorker_Factory() {
  }

  public UrlDownloadWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params);
  }

  public static UrlDownloadWorker_Factory create() {
    return new UrlDownloadWorker_Factory();
  }

  public static UrlDownloadWorker newInstance(Context context, WorkerParameters params) {
    return new UrlDownloadWorker(context, params);
  }
}
