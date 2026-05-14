package com.jalsanchay.tracker.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJJ\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000f"}, d2 = {"Lcom/jalsanchay/tracker/data/WeatherApiService;", "", "getDailyPrecipitation", "Lcom/jalsanchay/tracker/data/WeatherResponse;", "latitude", "", "longitude", "daily", "", "timezone", "pastDays", "", "forecastDays", "(DDLjava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public abstract interface WeatherApiService {
    @org.jetbrains.annotations.NotNull()
    public static final com.jalsanchay.tracker.data.WeatherApiService.Companion Companion = null;
    
    @retrofit2.http.GET(value = "v1/forecast")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyPrecipitation(@retrofit2.http.Query(value = "latitude")
    double latitude, @retrofit2.http.Query(value = "longitude")
    double longitude, @retrofit2.http.Query(value = "daily")
    @org.jetbrains.annotations.NotNull()
    java.lang.String daily, @retrofit2.http.Query(value = "timezone")
    @org.jetbrains.annotations.NotNull()
    java.lang.String timezone, @retrofit2.http.Query(value = "past_days")
    int pastDays, @retrofit2.http.Query(value = "forecast_days")
    int forecastDays, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.jalsanchay.tracker.data.WeatherResponse> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/jalsanchay/tracker/data/WeatherApiService$Companion;", "", "()V", "BASE_URL", "", "create", "Lcom/jalsanchay/tracker/data/WeatherApiService;", "app_debug"})
    public static final class Companion {
        @org.jetbrains.annotations.NotNull()
        private static final java.lang.String BASE_URL = "https://api.open-meteo.com/";
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.jalsanchay.tracker.data.WeatherApiService create() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}