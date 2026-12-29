import { Bot, User } from 'lucide-react'

/** Balão de uma mensagem, com as fontes e a sugestão de chamado. */
export default function ChatMessage({ message, onOpenTicket }) {
  const fromUser = message.sender === 'USUARIO'
  const Icon = fromUser ? User : Bot

  return (
    <div className={fromUser ? 'message user' : 'message'}>
      <Icon size={20} aria-hidden="true" />
      <div className="bubble">
        <p>{message.content}</p>
        {message.sources?.length > 0 && <small>Documentos consultados: {message.sources.join(', ')}</small>}
        {message.suggestTicket && (
          <button type="button" className="secondary" onClick={onOpenTicket}>Abrir chamado</button>
        )}
      </div>
    </div>
  )
}
