import { STATUS_LABELS, formatDate } from '../utils/format.js'
import StatusBadge from './StatusBadge.jsx'

/** Tabela de chamados. Com onStatusChange, permite alterar o status. */
export default function TicketTable({ tickets, onStatusChange }) {
  if (tickets.length === 0) return <p className="muted">Nenhum chamado encontrado.</p>

  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            <th>Nº</th>
            <th>Chamado</th>
            <th>Categoria</th>
            <th>Solicitante</th>
            <th>Atualizado</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {tickets.map((ticket) => (
            <tr key={ticket.id}>
              <td>{ticket.id}</td>
              <td>
                <strong>{ticket.title}</strong>
                <p className="muted">{ticket.description}</p>
              </td>
              <td>{ticket.category}</td>
              <td>{ticket.requester}</td>
              <td>{formatDate(ticket.updatedAt)}</td>
              <td>
                {onStatusChange ? (
                  <select
                    aria-label={`Status do chamado ${ticket.id}`}
                    value={ticket.status}
                    onChange={(e) => onStatusChange(ticket.id, e.target.value)}
                  >
                    {Object.entries(STATUS_LABELS).map(([value, label]) => (
                      <option key={value} value={value}>{label}</option>
                    ))}
                  </select>
                ) : (
                  <StatusBadge status={ticket.status} />
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
