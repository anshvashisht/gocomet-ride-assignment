export const subscribeToDriverUpdates = (callback) => {
  const eventSource = new EventSource("http://localhost:8080/updates/drivers");
  eventSource.onmessage = (event) => {
    const data = JSON.parse(event.data);
    callback(data);
  };
  return eventSource;
};

export const subscribeToRideUpdates = (callback) => {
  const eventSource = new EventSource("http://localhost:8080/updates/rides");
  eventSource.onmessage = (event) => {
    const data = JSON.parse(event.data);
    callback(data);
  };
  return eventSource;
};