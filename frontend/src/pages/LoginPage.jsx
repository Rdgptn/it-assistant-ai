import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { Bot } from 'lucide-react'
import { login } from '../api/auth.js'
import { saveSession } from '../auth/session.js'

/** Tela de entrada. */
export default function LoginPage() {
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)
  const navigate = useNavigate()

  /** Autentica e abre o dashboard. */
  const submit = async (e) => {
    e.preventDefault()
    setLoading(true)
    setError('')
    try {
      saveSession(await login(email, password))
      navigate('/')
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  return (
    <main className="login">
      <form className="card form" onSubmit={submit}>
        <Bot size={40} aria-hidden="true" />
        <h1>IT ASSISTANT AI</h1>
        <p className="muted">Suporte técnico e Help Desk</p>
        <label>
          E-mail
          <input type="email" value={email} onChange={(e) => setEmail(e.target.value)} autoComplete="username" required />
        </label>
        <label>
          Senha
          <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} autoComplete="current-password" required />
        </label>
        <button type="submit" disabled={loading}>{loading ? 'Entrando…' : 'Entrar'}</button>
        {error && <p className="error" role="alert">{error}</p>}
        <p className="muted register-link">Primeiro acesso? <Link to="/cadastro">Criar conta</Link></p>
      </form>
    </main>
  )
}
