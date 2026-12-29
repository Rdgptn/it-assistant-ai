import { useEffect, useRef, useState } from 'react'
import { useNavigate, useSearchParams } from 'react-router-dom'
import { Send } from 'lucide-react'
import { listEngines } from '../api/chat.js'
import ChatMessage from '../components/ChatMessage.jsx'
import EngineSelector from '../components/EngineSelector.jsx'
import { useChat } from '../hooks/useChat.js'
import { useLoad } from '../hooks/useLoad.js'

/** Tela principal de atendimento com a IA. */
export default function ChatPage() {
  const [params, setParams] = useSearchParams()
  const chat = useChat(Number(params.get('conversa')) || null)
  const engines = useLoad(listEngines)
  const [text, setText] = useState('')
  const endRef = useRef(null)
  const navigate = useNavigate()

  // Mantém a última mensagem visível.
  useEffect(() => {
    endRef.current?.scrollIntoView({ block: 'nearest' })
  }, [chat.messages, chat.sending])

  /** Envia o texto digitado. */
  const submit = async (e) => {
    e.preventDefault()
    const question = text.trim()
    if (!question || chat.sending) return
    setText('')
    const sent = await chat.send(question)
    if (!sent) setText(question)
  }

  /** Enter envia; Shift+Enter quebra a linha. */
  const onKeyDown = (e) => {
    if (e.key === 'Enter' && !e.shiftKey) submit(e)
  }

  /** Limpa a tela para um novo atendimento. */
  const newConversation = () => {
    setParams({})
    chat.reset()
  }

  /** Leva a última pergunta para o formulário de chamado. */
  const openTicket = () => {
    const last = chat.messages.findLast((m) => m.sender === 'USUARIO')
    navigate('/chamados', { state: { description: last?.content } })
  }

  return (
    <section className="chat">
      <header className="page-header">
        <h1>Chat com IA</h1>
        <button type="button" className="secondary" onClick={newConversation}>Nova conversa</button>
      </header>

      <EngineSelector engines={engines.data ?? []} selected={chat.engine} onSelect={chat.changeEngine} />

      <label className="check">
        <input type="checkbox" checked={chat.useKnowledge} onChange={(e) => chat.setUseKnowledge(e.target.checked)} />
        Consultar a base de conhecimento
      </label>
      {chat.engine === 'CLOUD' && (
        <p className="notice">
          {chat.useKnowledge
            ? 'Suas mensagens e trechos de documentos internos serão enviados'
            : 'Suas mensagens serão enviadas'}{' '}
          a um serviço externo. Use somente dados fictícios.
        </p>
      )}

      <div className="messages" aria-live="polite">
        {chat.messages.length === 0 && <p className="muted">Descreva o problema para começar.</p>}
        {chat.messages.map((message, index) => (
          <ChatMessage key={index} message={message} onOpenTicket={openTicket} />
        ))}
        {chat.sending && <p className="muted">Gerando resposta…</p>}
        <div ref={endRef} />
      </div>

      {(chat.error || engines.error) && <p className="error" role="alert">{chat.error || engines.error}</p>}

      <form className="composer" onSubmit={submit}>
        <textarea
          aria-label="Mensagem"
          rows={2}
          maxLength={2000}
          value={text}
          onChange={(e) => setText(e.target.value)}
          onKeyDown={onKeyDown}
          placeholder="Ex.: meu computador está no Wi-Fi, mas sem internet"
        />
        <button type="submit" disabled={chat.sending || !text.trim()} aria-label="Enviar">
          <Send size={18} aria-hidden="true" />
        </button>
      </form>
    </section>
  )
}
