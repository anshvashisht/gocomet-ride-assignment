import React, { useEffect, useState } from "react";
import DriverList from "./components/DriverList";
import RideList from "./components/RideList";
import { fetchAvailableDrivers, fetchRides, createRide } from "./api";
import { subscribeToDriverUpdates, subscribeToRideUpdates } from "./sse";

const App = () => {
  const [drivers, setDrivers] = useState([]);
  const [rides, setRides] = useState([]);
  const [pickup, setPickup] = useState("");
  const [drop, setDrop] = useState("");

  useEffect(() => {
    // Initial fetch
    fetchAvailableDrivers().then(setDrivers);
    fetchRides().then(setRides);

    // Subscribe to live updates
    const driverEvent = subscribeToDriverUpdates(setDrivers);
    const rideEvent = subscribeToRideUpdates(setRides);

    return () => {
      driverEvent.close();
      rideEvent.close();
    };
  }, []);

  const handleCreateRide = async () => {
    if (!pickup || !drop) return alert("Enter pickup and drop locations");
    await createRide(pickup, drop);
    setPickup("");
    setDrop("");
  };

  return (
    <div style={{ padding: "20px" }}>
      <h1>Ride Assignment Dashboard</h1>

      <div style={{ marginBottom: "20px" }}>
        <input
          type="text"
          placeholder="Pickup"
          value={pickup}
          onChange={(e) => setPickup(e.target.value)}
        />
        <input
          type="text"
          placeholder="Drop"
          value={drop}
          onChange={(e) => setDrop(e.target.value)}
        />
        <button onClick={handleCreateRide}>Create Ride</button>
      </div>

      <DriverList drivers={drivers} />
      <RideList rides={rides} />
    </div>
  );
};

export default App;