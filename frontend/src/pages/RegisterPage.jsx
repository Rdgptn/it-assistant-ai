import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { Bot } from 'lucide-react'
import { register } from '../api/auth.js'
import { saveSession } from '../auth/session.js'

const DEPARTMENTS = ['RH', 'Logística', 'TI', 'Financeiro', 'Outro']

/** Cadastro simples de funcionário para a demonstração. */
export default function RegisterPage() {
  const [form, setForm] = useState({ name: '', email: '', password: '', department: 'RH' })
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)
  const navigate = useNavigate()

  const update = (field) => (event) => setForm((current) => ({ ...current, [field]: event.target.value }))

  const submit = async (event) => {
    event.preventDefault()
    setLoading(true)
    setError('')
    try {
      saveSession(await register(form))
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
        <h1>Criar conta</h1>
        <p className="muted">Entre na sua área de suporte</p>
        <label>
          Nome completo
          <input value={form.name} onChange={update('name')} autoComplete="name" maxLength={100} required />
        </label>
        <label>
          E-mail corporativo
          <input type="email" value={form.email} onChange={update('email')} autoComplete="email" maxLength={150} required />
        </label>
        <label>
          Setor
          <select value={form.department} onChange={update('department')} required>
            {DEPARTMENTS.map((department) => <option key={department} value={department}>{department}</option>)}
          </select>
        </label>
        <label>
          Senha (mínimo de 8 caracteres)
          <input type="password" value={form.password} onChange={update('password')} autoComplete="new-password" minLength={8} maxLength={72} required />
        </label>
        <button type="submit" disabled={loading}>{loading ? 'Criando conta…' : 'Criar conta'}</button>
        {error && <p className="error" role="alert">{error}</p>}
        <p className="muted register-link">Já tem conta? <Link to="/login">Entrar</Link></p>
      </form>
    </main>
  )
}
