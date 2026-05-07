package com.unilibre.tallerescompose.taller03.di;

import com.unilibre.tallerescompose.taller03.data.WeatherRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class WeatherModule_ProvideWeatherRepositoryFactory implements Factory<WeatherRepository> {
  @Override
  public WeatherRepository get() {
    return provideWeatherRepository();
  }

  public static WeatherModule_ProvideWeatherRepositoryFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WeatherRepository provideWeatherRepository() {
    return Preconditions.checkNotNullFromProvides(WeatherModule.INSTANCE.provideWeatherRepository());
  }

  private static final class InstanceHolder {
    private static final WeatherModule_ProvideWeatherRepositoryFactory INSTANCE = new WeatherModule_ProvideWeatherRepositoryFactory();
  }
}
