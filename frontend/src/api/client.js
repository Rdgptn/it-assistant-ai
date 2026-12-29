import { clearSession, getSession } from '../auth/session.js'

const API_BASE_URL = (import.meta.env.VITE_API_BASE_URL || '').replace(/\/+$/, '')

/** Chama a API, envia o token e padroniza os erros. */
export async function request(path, { method = 'GET', body } = {}) {
  const session = getSession()
  const headers = {}
  if (body) headers['Content-Type'] = 'application/json'
  if (session) headers.Authorization = `Bearer ${session.token}`

  let response
  try {
    response = await fetch(`${API_BASE_URL}/api${path}`, {
      method,
      headers,
      body: body && JSON.stringify(body),
    })
  } catch {
    throw new Error('Não foi possível conectar ao servidor.')
  }

  // Token vencido: volta para a tela de login.
  if (response.status === 401 && session) {
    clearSession()
    window.location.hash = '/login'
  }

  const data = await response.json().catch(() => null)
  if (!response.ok) throw new Error(data?.message || `Erro ${response.status} ao acessar o servidor.`)
  return data
}
