import axios from "axios";

const API_BASE = "http://localhost:8080";

export const fetchAvailableDrivers = async () => {
  const response = await axios.get(`${API_BASE}/drivers/available`);
  return response.data;
};

export const fetchRides = async () => {
  const response = await axios.get(`${API_BASE}/rides`);
  return response.data;
};

export const createRide = async (pickupLocation, dropLocation) => {
  const response = await axios.post(`${API_BASE}/rides`, {
    pickupLocation,
    dropLocation,
  });
  return response.data;
};

export const updateDriverStatus = async (driverId, status) => {
  const response = await axios.patch(`${API_BASE}/drivers/${driverId}/status`, { status });
  return response.data;
};