package com.unilibre.tallerescompose.taller05.di;

import com.unilibre.tallerescompose.taller05.data.repository.RecetasRepositoryImpl;
import com.unilibre.tallerescompose.taller05.domain.repository.RecetasRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RecetasModule_ProvideRecetasRepositoryFactory implements Factory<RecetasRepository> {
  private final Provider<RecetasRepositoryImpl> implProvider;

  public RecetasModule_ProvideRecetasRepositoryFactory(
      Provider<RecetasRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public RecetasRepository get() {
    return provideRecetasRepository(implProvider.get());
  }

  public static RecetasModule_ProvideRecetasRepositoryFactory create(
      Provider<RecetasRepositoryImpl> implProvider) {
    return new RecetasModule_ProvideRecetasRepositoryFactory(implProvider);
  }

  public static RecetasRepository provideRecetasRepository(RecetasRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(RecetasModule.INSTANCE.provideRecetasRepository(impl));
  }
}
