import { useEffect, useState } from 'react';
import { useAuth } from '../context/AuthContext';

export function AdminPanel() {
  const { auth } = useAuth();
  const [data, setData] = useState(null);
  const [error, setError] = useState('');

  useEffect(() => {
    // Call the protected Spring Boot Admin Endpoint
    fetch('http://localhost:8080/api/admin/users', {
      headers: {
        'Authorization': `Bearer ${auth.accessToken}`, // Attach Access Token
        'Content-Type': 'application/json'
      }
    })
      .then(res => {
        if (!res.ok) throw new Error('403 Forbidden: You do not have admin permissions');
        return res.json();
      })
      .then(data => setData(data))
      .catch(err => setError(err.message));
  }, [auth.accessToken]);

  return (
    <div style={{ padding: '2rem' }}>
      <h1>Admin Control Panel</h1>
      {error && <p style={{ color: 'red' }}>{error}</p>}
      {data && (
        <div style={{ background: '#e0f7fa', padding: '1rem', borderRadius: '4px' }}>
          <p><strong>Server Message:</strong> {data.message}</p>
          <p><strong>Total Managed Users:</strong> {data.total_users}</p>
        </div>
      )}
    </div>
  );
}