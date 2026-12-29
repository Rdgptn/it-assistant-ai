import { useState } from 'react'
import { createTicket, listCategories } from '../api/tickets.js'
import { useLoad } from '../hooks/useLoad.js'

/** Formulário de abertura de chamado. */
export default function TicketForm({ initialDescription = '', onCreated }) {
  const categories = useLoad(listCategories)
  const [form, setForm] = useState({ title: '', categoryId: '', description: initialDescription })
  const [message, setMessage] = useState('')
  const [saving, setSaving] = useState(false)

  /** Atualiza um campo do formulário. */
  const change = (e) => setForm({ ...form, [e.target.name]: e.target.value })

  /** Envia o chamado e limpa os campos. */
  const submit = async (e) => {
    e.preventDefault()
    setSaving(true)
    try {
      const ticket = await createTicket({ ...form, categoryId: Number(form.categoryId) })
      setForm({ title: '', categoryId: '', description: '' })
      setMessage(`Chamado nº ${ticket.id} aberto.`)
      onCreated()
    } catch (error) {
      setMessage(error.message)
    } finally {
      setSaving(false)
    }
  }

  return (
    <form className="card form" onSubmit={submit}>
      <h2>Abrir chamado</h2>
      <label>
        Título
        <input name="title" value={form.title} onChange={change} maxLength={120} required />
      </label>
      <label>
        Categoria
        <select name="categoryId" value={form.categoryId} onChange={change} required>
          <option value="">Selecione</option>
          {categories.data?.map((c) => (
            <option key={c.id} value={c.id}>{c.name}</option>
          ))}
        </select>
      </label>
      <label>
        Descrição do problema
        <textarea name="description" rows={4} value={form.description} onChange={change} maxLength={2000} required />
      </label>
      <button type="submit" disabled={saving}>{saving ? 'Enviando…' : 'Abrir chamado'}</button>
      {(message || categories.error) && <p role="status">{message || categories.error}</p>}
    </form>
  )
}
