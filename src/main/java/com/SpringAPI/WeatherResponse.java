package com.SpringAPI;

public class WeatherResponse {

	 private String city;
	    private double temperature;
	    private String description;
	    private int humidity;
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		public double getTemperature() {
			return temperature;
		}
		public void setTemperature(double temperature) {
			this.temperature = temperature;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public int getHumidity() {
			return humidity;
		}
		public void setHumidity(int humidity) {
			this.humidity = humidity;
		}
		
		
		public WeatherResponse(String city, double temperature, String description, int humidity) {
			super();
			this.city = city;
			this.temperature = temperature;
			this.description = description;
			this.humidity = humidity;
		}
		@Override
		public String toString() {
			return "WeatherResponse [city=" + city + ", temperature=" + temperature + ", description=" + description
					+ ", humidity=" + humidity + "]";
		}
	    
}
