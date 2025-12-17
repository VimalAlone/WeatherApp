export default function WeatherCard({ data }) {
  return (
    <div className="card">
      <p>Temperature: {data.temperature}°C</p>
      <p>Condition: {data.llmResponse}</p>
    </div>
  );
}
