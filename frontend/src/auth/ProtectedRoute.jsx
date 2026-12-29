import { Navigate, Outlet } from 'react-router-dom'
import { getSession } from './session.js'

/** Libera a rota apenas para quem está logado (e, se pedido, só para administradores). */
export default function ProtectedRoute({ adminOnly = false }) {
  const session = getSession()
  if (!session) return <Navigate to="/login" replace />
  if (adminOnly && session.role !== 'ADMIN') return <Navigate to="/" replace />
  return <Outlet />
}
