import React, { useEffect, useState } from 'react';
import axios from 'axios';

export default function Employees(){
  const [emps, setEmps] = useState([]);
  useEffect(()=>{ axios.get('/api/employees').then(r=>setEmps(r.data)).catch(()=>{}); }, []);
  return (<div><h2>Employees</h2><ul>{emps.map(e=><li key={e.id}>{e.name} - {e.basicSalary}</li>)}</ul></div>);
}
