package com.unilibre.tallerescompose.taller05.di;

import com.unilibre.tallerescompose.taller05.data.local.RecetaDao;
import com.unilibre.tallerescompose.taller05.data.local.RecetasDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class RecetasModule_ProvideRecetaDaoFactory implements Factory<RecetaDao> {
  private final Provider<RecetasDatabase> dbProvider;

  public RecetasModule_ProvideRecetaDaoFactory(Provider<RecetasDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public RecetaDao get() {
    return provideRecetaDao(dbProvider.get());
  }

  public static RecetasModule_ProvideRecetaDaoFactory create(Provider<RecetasDatabase> dbProvider) {
    return new RecetasModule_ProvideRecetaDaoFactory(dbProvider);
  }

  public static RecetaDao provideRecetaDao(RecetasDatabase db) {
    return Preconditions.checkNotNullFromProvides(RecetasModule.INSTANCE.provideRecetaDao(db));
  }
}
