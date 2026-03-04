import React from "react";

const RideList = ({ rides }) => {
  return (
    <div>
      <h2>Rides</h2>
      <ul>
        {rides.map((ride) => (
          <li key={ride.id}>
            {ride.pickupLocation} → {ride.dropLocation} | Driver: {ride.driver?.name} | Status: {ride.status}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default RideList;