import React from "react";

const DriverList = ({ drivers }) => {
  return (
    <div>
      <h2>Available Drivers</h2>
      <ul>
        {drivers.map((driver) => (
          <li key={driver.id}>
            {driver.name} - {driver.status}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default DriverList;