package com.unilibre.tallerescompose.taller05.presentation;

import com.unilibre.tallerescompose.taller05.domain.repository.RecetasRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class RecetasViewModel_Factory implements Factory<RecetasViewModel> {
  private final Provider<RecetasRepository> repositoryProvider;

  public RecetasViewModel_Factory(Provider<RecetasRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public RecetasViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static RecetasViewModel_Factory create(Provider<RecetasRepository> repositoryProvider) {
    return new RecetasViewModel_Factory(repositoryProvider);
  }

  public static RecetasViewModel newInstance(RecetasRepository repository) {
    return new RecetasViewModel(repository);
  }
}
