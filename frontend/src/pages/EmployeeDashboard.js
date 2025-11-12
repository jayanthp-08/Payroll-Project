import React, { useEffect, useState } from 'react';
import axios from 'axios';

export default function EmployeeDashboard(){
  const [records, setRecords] = useState([]);

  useEffect(()=>{
    const token = localStorage.getItem('token');
    if(token) axios.defaults.headers.common['Authorization'] = 'Bearer ' + token;
    axios.get('/api/employee/payslips').then(r=>setRecords(r.data)).catch(()=>{});
  }, []);

  const download = (id) => {
    const token = localStorage.getItem('token');
    axios.get('/api/employee/payslip/download/' + id, { responseType: 'blob', headers: { Authorization: 'Bearer ' + token } })
      .then(res=>{
        const url = window.URL.createObjectURL(new Blob([res.data], { type: 'application/pdf' }));
        const link = document.createElement('a');
        link.href = url;
        link.setAttribute('download', 'payslip_' + id + '.pdf');
        document.body.appendChild(link);
        link.click();
        link.remove();
      });
  };

  return (
    <div>
      <h2>Employee Dashboard</h2>
      <ul>
        {records.map(r=>(
          <li key={r.id}>
            {r.employee ? r.employee.name : 'NA'} - Net: {r.netSalary}
            <button onClick={()=>download(r.id)}>Download</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
