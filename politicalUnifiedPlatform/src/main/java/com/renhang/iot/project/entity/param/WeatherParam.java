package com.renhang.iot.project.entity.param;

/**
 * 封装天气信息
 * @author zhangpenghui
 * @date 18/7/17 16:05
 * @since v1.0.0
 */
public class WeatherParam {
    /**
     * 天气图片
     */
    private String weatherUrl;

    /**
     * 当前温度
     */
    private String temperature;

    /**
     * 最高/最低温度
     */
    private String holTemperature;

    /**
     * 空气质量
     */
    private String airQuality;

    /**
     * 湿度
     */
    private String humidity;

    /**
     * 紫外线指数
     */
    private String uvIndex;

    /**
     * PM2.5值
     */
    private String pm25;

    /**
     * 风力
     */
    private String windSpeed;

    /**
     * 体感温度
     */
    private String bodyFeelingTemperature;

    public String getWeatherUrl() {
        return weatherUrl;
    }

    public WeatherParam setWeatherUrl(String weatherUrl) {
        this.weatherUrl = weatherUrl;
        return this;
    }

    public String getTemperature() {
        return temperature;
    }

    public WeatherParam setTemperature(String temperature) {
        this.temperature = temperature;
        return this;
    }

    public String getHolTemperature() {
        return holTemperature;
    }

    public WeatherParam setHolTemperature(String holTemperature) {
        this.holTemperature = holTemperature;
        return this;
    }

    public String getAirQuality() {
        return airQuality;
    }

    public WeatherParam setAirQuality(String airQuality) {
        this.airQuality = airQuality;
        return this;
    }

    public String getHumidity() {
        return humidity;
    }

    public WeatherParam setHumidity(String humidity) {
        this.humidity = humidity;
        return this;
    }

    public String getUvIndex() {
        return uvIndex;
    }

    public WeatherParam setUvIndex(String uvIndex) {
        this.uvIndex = uvIndex;
        return this;
    }

    public String getPm25() {
        return pm25;
    }

    public WeatherParam setPm25(String pm25) {
        this.pm25 = pm25;
        return this;
    }

    public String getWindSpeed() {
        return windSpeed;
    }

    public WeatherParam setWindSpeed(String windSpeed) {
        this.windSpeed = windSpeed;
        return this;
    }

    public String getBodyFeelingTemperature() {
        return bodyFeelingTemperature;
    }

    public WeatherParam setBodyFeelingTemperature(String bodyFeelingTemperature) {
        this.bodyFeelingTemperature = bodyFeelingTemperature;
        return this;
    }

    @Override
    public String toString() {
        return "Weather{" +
                "weatherUrl='" + weatherUrl + '\'' +
                ", temperature='" + temperature + '\'' +
                ", holTemperature='" + holTemperature + '\'' +
                ", airQuality='" + airQuality + '\'' +
                ", humidity='" + humidity + '\'' +
                ", uvIndex='" + uvIndex + '\'' +
                ", pm25='" + pm25 + '\'' +
                ", windSpeed='" + windSpeed + '\'' +
                ", bodyFeelingTemperature='" + bodyFeelingTemperature + '\'' +
                '}';
    }
}
