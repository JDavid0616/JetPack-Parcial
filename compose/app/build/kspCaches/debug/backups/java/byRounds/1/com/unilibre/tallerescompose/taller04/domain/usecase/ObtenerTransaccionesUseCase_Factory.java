package com.unilibre.tallerescompose.taller04.domain.usecase;

import com.unilibre.tallerescompose.taller04.domain.repository.TransaccionRepository;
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
public final class ObtenerTransaccionesUseCase_Factory implements Factory<ObtenerTransaccionesUseCase> {
  private final Provider<TransaccionRepository> repositoryProvider;

  public ObtenerTransaccionesUseCase_Factory(Provider<TransaccionRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObtenerTransaccionesUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObtenerTransaccionesUseCase_Factory create(
      Provider<TransaccionRepository> repositoryProvider) {
    return new ObtenerTransaccionesUseCase_Factory(repositoryProvider);
  }

  public static ObtenerTransaccionesUseCase newInstance(TransaccionRepository repository) {
    return new ObtenerTransaccionesUseCase(repository);
  }
}
