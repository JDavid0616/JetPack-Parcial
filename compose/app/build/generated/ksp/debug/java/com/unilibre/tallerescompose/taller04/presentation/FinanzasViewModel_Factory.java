package com.unilibre.tallerescompose.taller04.presentation;

import com.unilibre.tallerescompose.taller04.domain.repository.TransaccionRepository;
import com.unilibre.tallerescompose.taller04.domain.usecase.AgregarTransaccionUseCase;
import com.unilibre.tallerescompose.taller04.domain.usecase.ObtenerTransaccionesUseCase;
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
public final class FinanzasViewModel_Factory implements Factory<FinanzasViewModel> {
  private final Provider<TransaccionRepository> repoProvider;

  private final Provider<ObtenerTransaccionesUseCase> obtenerProvider;

  private final Provider<AgregarTransaccionUseCase> agregarProvider;

  public FinanzasViewModel_Factory(Provider<TransaccionRepository> repoProvider,
      Provider<ObtenerTransaccionesUseCase> obtenerProvider,
      Provider<AgregarTransaccionUseCase> agregarProvider) {
    this.repoProvider = repoProvider;
    this.obtenerProvider = obtenerProvider;
    this.agregarProvider = agregarProvider;
  }

  @Override
  public FinanzasViewModel get() {
    return newInstance(repoProvider.get(), obtenerProvider.get(), agregarProvider.get());
  }

  public static FinanzasViewModel_Factory create(Provider<TransaccionRepository> repoProvider,
      Provider<ObtenerTransaccionesUseCase> obtenerProvider,
      Provider<AgregarTransaccionUseCase> agregarProvider) {
    return new FinanzasViewModel_Factory(repoProvider, obtenerProvider, agregarProvider);
  }

  public static FinanzasViewModel newInstance(TransaccionRepository repo,
      ObtenerTransaccionesUseCase obtener, AgregarTransaccionUseCase agregar) {
    return new FinanzasViewModel(repo, obtener, agregar);
  }
}
