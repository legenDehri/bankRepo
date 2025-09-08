package net.engineeringdigest.journalApp.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter 
public class WeatherResponse {
    private Current current;

    /**
	 * @return the current
	 */
	public Current getCurrent() {
		return current;
	}

	/**
	 * @param current the current to set
	 */
	public void setCurrent(Current current) {
		this.current = current;
	}

	@Getter
    @Setter
    public class Current {
        private int temperature;
        @JsonProperty("weather_descriptions")
        private List<String> weatherDescriptions;
        private int feelslike;
		/**
		 * @return the temperature
		 */
		public int getTemperature() {
			return temperature;
		}
		/**
		 * @param temperature the temperature to set
		 */
		public void setTemperature(int temperature) {
			this.temperature = temperature;
		}
		/**
		 * @return the weatherDescriptions
		 */
		public List<String> getWeatherDescriptions() {
			return weatherDescriptions;
		}
		/**
		 * @param weatherDescriptions the weatherDescriptions to set
		 */
		public void setWeatherDescriptions(List<String> weatherDescriptions) {
			this.weatherDescriptions = weatherDescriptions;
		}
		/**
		 * @return the feelslike
		 */
		public int getFeelslike() {
			return feelslike;
		}
		/**
		 * @param feelslike the feelslike to set
		 */
		public void setFeelslike(int feelslike) {
			this.feelslike = feelslike;
		}
        
    }


}

