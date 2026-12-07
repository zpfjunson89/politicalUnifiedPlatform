package com.renhang.iot.project.entity.vo;

/**
 * 封装天气信息
 * @author zhangpenghui
 * @date 18/7/17 16:05
 * @since v1.0.0
 */
public class WeatherVo {
    /**
     * 天气图片
     */
    private String weatherUrl;
    /**
     * 天气状态
     */
    private String weatherStatus;

    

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
    
    /**
     * 模式
     */
    private String weatherMode;

    public String getWeatherMode() {
		return weatherMode;
	}

	public void setWeatherMode(String weatherMode) {
		this.weatherMode = weatherMode;
	}

	public String getWeatherUrl() {
        return weatherUrl;
    }

    public WeatherVo setWeatherUrl(String weatherUrl) {
        this.weatherUrl = weatherUrl;
        return this;
    }

    public String getTemperature() {
        return temperature;
    }

    public WeatherVo setTemperature(String temperature) {
        this.temperature = temperature;
        return this;
    }

    public String getHolTemperature() {
        return holTemperature;
    }

    public WeatherVo setHolTemperature(String holTemperature) {
        this.holTemperature = holTemperature;
        return this;
    }

    public String getAirQuality() {
        return airQuality;
    }

    public WeatherVo setAirQuality(String airQuality) {
        this.airQuality = airQuality;
        return this;
    }

    public String getHumidity() {
        return humidity;
    }

    public WeatherVo setHumidity(String humidity) {
        this.humidity = humidity;
        return this;
    }

    public String getUvIndex() {
        return uvIndex;
    }

    public WeatherVo setUvIndex(String uvIndex) {
        this.uvIndex = uvIndex;
        return this;
    }

    public String getPm25() {
        return pm25;
    }

    public WeatherVo setPm25(String pm25) {
        this.pm25 = pm25;
        return this;
    }

    public String getWindSpeed() {
        return windSpeed;
    }

    public WeatherVo setWindSpeed(String windSpeed) {
        this.windSpeed = windSpeed;
        return this;
    }

    public String getBodyFeelingTemperature() {
        return bodyFeelingTemperature;
    }

    public WeatherVo setBodyFeelingTemperature(String bodyFeelingTemperature) {
        this.bodyFeelingTemperature = bodyFeelingTemperature;
        return this;
    }
    public String getWeatherStatus() {
		return weatherStatus;
	}

	public void setWeatherStatus(String weatherStatus) {
		this.weatherStatus = weatherStatus;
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
