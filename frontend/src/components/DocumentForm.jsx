import { useState } from 'react'
import { createDocument } from '../api/documents.js'

/** Cadastro de documento, visível para o administrador. */
export default function DocumentForm({ onCreated }) {
  const [title, setTitle] = useState('')
  const [content, setContent] = useState('')
  const [message, setMessage] = useState('')

  /** Salva o documento. */
  const submit = async (e) => {
    e.preventDefault()
    try {
      await createDocument({ title, content })
      setTitle('')
      setContent('')
      setMessage('Documento cadastrado.')
      onCreated()
    } catch (error) {
      setMessage(error.message)
    }
  }

  return (
    <form className="card form" onSubmit={submit}>
      <h2>Novo documento</h2>
      <label>
        Título
        <input value={title} onChange={(e) => setTitle(e.target.value)} maxLength={150} required />
      </label>
      <label>
        Conteúdo
        <textarea rows={6} value={content} onChange={(e) => setContent(e.target.value)} maxLength={10000} required />
      </label>
      <button type="submit">Salvar</button>
      {message && <p role="status">{message}</p>}
    </form>
  )
}
