package com.unilibre.tallerescompose.taller03.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class WeatherRepository_Factory implements Factory<WeatherRepository> {
  @Override
  public WeatherRepository get() {
    return newInstance();
  }

  public static WeatherRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static WeatherRepository newInstance() {
    return new WeatherRepository();
  }

  private static final class InstanceHolder {
    private static final WeatherRepository_Factory INSTANCE = new WeatherRepository_Factory();
  }
}
