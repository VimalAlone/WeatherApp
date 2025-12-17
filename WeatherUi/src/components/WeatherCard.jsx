export default function WeatherCard({ data }) {
  return (
    <div className="card">
      <p>{data.llmResponse}</p>
    </div>
  );
}
