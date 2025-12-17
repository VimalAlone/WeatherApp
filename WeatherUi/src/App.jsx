import './App.css';
import { useState } from "react";
import { getWeather } from "./services/WeatherService";
import WeatherCard from "./components/WeatherCard";

export default function App() {
  const [lat, setLat] = useState("");
  const [lon, setLon] = useState("");
  const [weather, setWeather] = useState(null);
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);

  const fetchWeather = async () => {
    setError(null);
    setWeather(null);
    setLoading(true);

    try {
      const data = await getWeather(lat, lon);
      setWeather(data);
    } catch (err) {
      setError(err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container">
      <h1 className="title">Weather App</h1>

      <div className="input-group">
        <input
          type="text"
          placeholder="Latitude"
          value={lat}
          onChange={(e) => setLat(e.target.value)}
          className="input"
        />

        <input
          type="text"
          placeholder="Longitude"
          value={lon}
          onChange={(e) => setLon(e.target.value)}
          className="input"
        />
      </div>

      <button className="btn" onClick={fetchWeather}>
        Get Weather
      </button>

      <div className="result">
        {loading && (
          <div className="loading">
            <div className="spinner"></div>
            <p>Fetching weather...</p>
          </div>
        )}

        {error && !loading && (
          <div className="error-box">
            <h3>Error</h3>
            <p>{error.error_details?.[0]?.action}</p>
          </div>
        )}

        {weather && !loading && <WeatherCard data={weather} />}
      </div>
    </div>
  );
}
