package com.unilibre.tallerescompose.taller04.di;

import com.unilibre.tallerescompose.taller04.data.repository.TransaccionRepositoryImpl;
import com.unilibre.tallerescompose.taller04.domain.repository.TransaccionRepository;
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
public final class FinanzasModule_ProvideTransaccionRepositoryFactory implements Factory<TransaccionRepository> {
  private final Provider<TransaccionRepositoryImpl> implProvider;

  public FinanzasModule_ProvideTransaccionRepositoryFactory(
      Provider<TransaccionRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public TransaccionRepository get() {
    return provideTransaccionRepository(implProvider.get());
  }

  public static FinanzasModule_ProvideTransaccionRepositoryFactory create(
      Provider<TransaccionRepositoryImpl> implProvider) {
    return new FinanzasModule_ProvideTransaccionRepositoryFactory(implProvider);
  }

  public static TransaccionRepository provideTransaccionRepository(TransaccionRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(FinanzasModule.INSTANCE.provideTransaccionRepository(impl));
  }
}
