package com.unilibre.tallerescompose.taller02;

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
    "KotlinInternalInJava"
})
public final class TareaViewModel_Factory implements Factory<TareaViewModel> {
  @Override
  public TareaViewModel get() {
    return newInstance();
  }

  public static TareaViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TareaViewModel newInstance() {
    return new TareaViewModel();
  }

  private static final class InstanceHolder {
    private static final TareaViewModel_Factory INSTANCE = new TareaViewModel_Factory();
  }
}
