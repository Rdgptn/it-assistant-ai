import { Link } from 'react-router-dom'
import { listConversations } from '../api/chat.js'
import { useLoad } from '../hooks/useLoad.js'
import { formatDate } from '../utils/format.js'

/** Lista as conversas anteriores do usuário. */
export default function HistoryPage() {
  const { data, error } = useLoad(listConversations)

  return (
    <section>
      <h1>Histórico de conversas</h1>
      {error && <p className="error" role="alert">{error}</p>}
      {data?.length === 0 && <p className="muted">Você ainda não tem conversas.</p>}
      {data?.map((conversation) => (
        <Link key={conversation.id} className="card row" to={`/chat?conversa=${conversation.id}`}>
          <strong>{conversation.title}</strong>
          <span className="muted">
            {conversation.engine === 'LOCAL' ? 'IA local' : 'IA em nuvem'} · {formatDate(conversation.createdAt)}
          </span>
        </Link>
      ))}
    </section>
  )
}
