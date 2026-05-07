package com.unilibre.tallerescompose.taller05.data.repository;

import com.unilibre.tallerescompose.taller05.data.local.RecetaDao;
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
public final class RecetasRepositoryImpl_Factory implements Factory<RecetasRepositoryImpl> {
  private final Provider<RecetaDao> daoProvider;

  public RecetasRepositoryImpl_Factory(Provider<RecetaDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public RecetasRepositoryImpl get() {
    return newInstance(daoProvider.get());
  }

  public static RecetasRepositoryImpl_Factory create(Provider<RecetaDao> daoProvider) {
    return new RecetasRepositoryImpl_Factory(daoProvider);
  }

  public static RecetasRepositoryImpl newInstance(RecetaDao dao) {
    return new RecetasRepositoryImpl(dao);
  }
}
