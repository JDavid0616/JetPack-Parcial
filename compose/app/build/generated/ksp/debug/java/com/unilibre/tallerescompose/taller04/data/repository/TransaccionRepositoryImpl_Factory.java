package com.unilibre.tallerescompose.taller04.data.repository;

import com.unilibre.tallerescompose.taller04.data.local.TransaccionDao;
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
public final class TransaccionRepositoryImpl_Factory implements Factory<TransaccionRepositoryImpl> {
  private final Provider<TransaccionDao> daoProvider;

  public TransaccionRepositoryImpl_Factory(Provider<TransaccionDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public TransaccionRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static TransaccionRepositoryImpl_Factory create(Provider<TransaccionDao> daoProvider) {
    return new TransaccionRepositoryImpl_Factory(daoProvider);
  }

  public static TransaccionRepositoryImpl newInstance(TransaccionDao dao) {
    return new TransaccionRepositoryImpl(dao);
  }
}
