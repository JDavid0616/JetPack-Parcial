package com.unilibre.tallerescompose.taller05.di;

import android.content.Context;
import com.unilibre.tallerescompose.taller05.data.local.RecetasDatabase;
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
public final class RecetasModule_ProvideRecetasDbFactory implements Factory<RecetasDatabase> {
  private final Provider<Context> ctxProvider;

  public RecetasModule_ProvideRecetasDbFactory(Provider<Context> ctxProvider) {
    this.ctxProvider = ctxProvider;
  }

  @Override
  public RecetasDatabase get() {
    return provideRecetasDb(ctxProvider.get());
  }

  public static RecetasModule_ProvideRecetasDbFactory create(Provider<Context> ctxProvider) {
    return new RecetasModule_ProvideRecetasDbFactory(ctxProvider);
  }

  public static RecetasDatabase provideRecetasDb(Context ctx) {
    return Preconditions.checkNotNullFromProvides(RecetasModule.INSTANCE.provideRecetasDb(ctx));
  }
}
