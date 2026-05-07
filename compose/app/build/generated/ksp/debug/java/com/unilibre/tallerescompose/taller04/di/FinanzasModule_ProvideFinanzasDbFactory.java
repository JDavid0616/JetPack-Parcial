package com.unilibre.tallerescompose.taller04.di;

import android.content.Context;
import com.unilibre.tallerescompose.taller04.data.local.FinanzasDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class FinanzasModule_ProvideFinanzasDbFactory implements Factory<FinanzasDatabase> {
  private final Provider<Context> ctxProvider;

  public FinanzasModule_ProvideFinanzasDbFactory(Provider<Context> ctxProvider) {
    this.ctxProvider = ctxProvider;
  }

  @Override
  public FinanzasDatabase get() {
    return provideFinanzasDb(ctxProvider.get());
  }

  public static FinanzasModule_ProvideFinanzasDbFactory create(Provider<Context> ctxProvider) {
    return new FinanzasModule_ProvideFinanzasDbFactory(ctxProvider);
  }

  public static FinanzasDatabase provideFinanzasDb(Context ctx) {
    return Preconditions.checkNotNullFromProvides(FinanzasModule.INSTANCE.provideFinanzasDb(ctx));
  }
}
