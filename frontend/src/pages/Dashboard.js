import React from 'react';
import { Chart as ChartJS, CategoryScale, LinearScale, BarElement, Title, Tooltip, Legend } from 'chart.js';
import { Bar } from 'react-chartjs-2';

ChartJS.register(CategoryScale, LinearScale, BarElement, Title, Tooltip, Legend);

export default function Dashboard(){
  const data = {
    labels: ['Jan','Feb','Mar','Apr'],
    datasets: [{ label: 'Payroll (INR)', data: [120000, 150000, 110000, 180000] }]
  };
  return <div><h2>Admin Dashboard</h2><Bar data={data} /></div>;
}
