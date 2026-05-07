package com.unilibre.tallerescompose.taller04.di;

import com.unilibre.tallerescompose.taller04.data.local.FinanzasDatabase;
import com.unilibre.tallerescompose.taller04.data.local.TransaccionDao;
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
public final class FinanzasModule_ProvideTransaccionDaoFactory implements Factory<TransaccionDao> {
  private final Provider<FinanzasDatabase> dbProvider;

  public FinanzasModule_ProvideTransaccionDaoFactory(Provider<FinanzasDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public TransaccionDao get() {
    return provideTransaccionDao(dbProvider.get());
  }

  public static FinanzasModule_ProvideTransaccionDaoFactory create(
      Provider<FinanzasDatabase> dbProvider) {
    return new FinanzasModule_ProvideTransaccionDaoFactory(dbProvider);
  }

  public static TransaccionDao provideTransaccionDao(FinanzasDatabase db) {
    return Preconditions.checkNotNullFromProvides(FinanzasModule.INSTANCE.provideTransaccionDao(db));
  }
}
