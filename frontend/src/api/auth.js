import { request } from './client.js'

/** Envia e-mail e senha e recebe o token. */
export const login = (email, password) => request('/auth/login', { method: 'POST', body: { email, password } })

/** Registra funcionário e devolve a sessão autenticada. */
export const register = (data) => request('/auth/register', { method: 'POST', body: data })
