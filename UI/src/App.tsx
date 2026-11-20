import { useMemo, useState } from "react";
import "./App.css";
import { employees } from "./data";
import type { Employee, ViewMode } from "./types";

const data = [
  { id: 1, name: "Rishabh", role: "Developer to be in Imprivara" },
  { id: 2, name: "Rishabh Sharma", role: "Full Stack developer" },
];

function TableFormat() {
  return (
    <table>
      <thead>
        <tr>
          <th>name</th>
          <th>role</th>
        </tr>
      </thead>
      <tbody>
        {data.map((row) => (
          <tr key={row.id}>
            <td>{row.name}</td>
            <td>{row.role}</td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}
export default function App() {
  return (
    <div>
      <TableFormat />
    </div>
  );
}


