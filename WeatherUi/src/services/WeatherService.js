const BASE_URL = "http://localhost:8080/weather";

export async function getWeather(lat, lon) {
  const response = await fetch(`${BASE_URL}?latitude=${lat}&longitude=${lon}`);

  if (!response.ok) {
    const error = await response.json();
    throw error; 
  }

  return response.json(); 
}
