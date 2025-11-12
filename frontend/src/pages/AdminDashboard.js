import React, { useEffect, useState } from 'react';
import axios from 'axios';

export default function AdminDashboard(){
  const [emps, setEmps] = useState([]);
  const [name, setName] = useState('');
  const [basic, setBasic] = useState(0);

  useEffect(()=>{ axios.get('/api/admin/employees').then(r=>setEmps(r.data)).catch(()=>{}); }, []);

  const add = async () => {
    await axios.post('/api/admin/employees', { name, basicSalary: parseFloat(basic) });
    const r = await axios.get('/api/admin/employees');
    setEmps(r.data);
  };

  const generate = async (id) => {
    const month = prompt('Enter month (YYYY-MM-DD) e.g. 2025-11-01');
    if(!month) return;
    await axios.post('/api/admin/salary/generate/' + id + '?month=' + month);
    alert('Salary generated');
  };

  return (
    <div>
      <h2>Admin Dashboard</h2>
      <div>
        <input placeholder='Name' value={name} onChange={e=>setName(e.target.value)} />
        <input placeholder='Basic Salary' value={basic} onChange={e=>setBasic(e.target.value)} />
        <button onClick={add}>Add Employee</button>
      </div>
      <ul>
        {emps.map(e=>(
          <li key={e.id}>
            {e.name} - {e.basicSalary}
            <button onClick={()=>generate(e.id)}>Generate Salary</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
